package com.borets.wedb.screen.bpm

import com.borets.wedb.screen.bpm.mixin.HasProcessActions
import com.google.gson.reflect.TypeToken
import io.jmix.bpm.data.form.FormData
import io.jmix.bpm.data.form.FormOutcome
import io.jmix.bpm.processform.ProcessFormDataExtractor
import io.jmix.bpmui.event.TaskCompletedUiEvent
import io.jmix.bpmui.processform.TaskCompletion
import io.jmix.core.EntitySerialization
import io.jmix.core.security.CurrentAuthentication
import io.jmix.core.usersubstitution.CurrentUserSubstitution
import io.jmix.ui.Dialogs
import io.jmix.ui.Notifications
import io.jmix.ui.UiComponents
import io.jmix.ui.UiEventPublisher
import io.jmix.ui.action.Action
import io.jmix.ui.action.BaseAction
import io.jmix.ui.action.DialogAction
import io.jmix.ui.component.Button
import io.jmix.ui.component.ComponentContainer
import io.jmix.ui.component.VBoxLayout
import io.jmix.ui.icon.JmixIcon
import io.jmix.ui.screen.*
import io.jmix.ui.screen.Target.PARENT_CONTROLLER
import io.jmix.ui.util.OperationResult
import org.flowable.engine.RuntimeService
import org.flowable.engine.TaskService
import org.flowable.engine.runtime.ProcessInstance
import org.flowable.task.api.Task
import org.springframework.beans.factory.annotation.Autowired
import java.util.function.Consumer
import java.util.function.Supplier
import javax.inject.Inject

@UiController("npd_ProcessActionsFragment")
//@UiDescriptor("process-actions-fragment.xml")
open class ProcessActionsFragment<T : Any> : ScreenFragment() {
    @Autowired
    private lateinit var taskService: TaskService

    @Autowired
    private lateinit var currentUserSubstitution: CurrentUserSubstitution
    @Inject
    private lateinit var uiComponents: UiComponents
    @Autowired
    private lateinit var runtimeService: RuntimeService
    @Autowired
    private lateinit var notifications: Notifications
    @Autowired
    private lateinit var dialogs: Dialogs
    @Autowired
    private lateinit var entitySerialization: EntitySerialization
    @Autowired
    private lateinit var messageBundle: MessageBundle
    @Autowired
    protected lateinit var processFormDataExtractor: ProcessFormDataExtractor
    @Autowired
    private lateinit var taskCompletion: TaskCompletion
    @Autowired
    private lateinit var uiEventPublisher: UiEventPublisher

    private var beforeProcessStartHandler : Consumer<StandardEditor<T>>? = null
    private var afterCloseScreenAction : Boolean = false
    private var businessKeySupplier: Supplier<String> = Supplier { "" }
    private var processDefinitionKey: String? = null
    private lateinit var processVariableEntityName: String

    private lateinit var buttonsContainer: ComponentContainer
    private lateinit var processButtonsLayout: VBoxLayout
    private lateinit var taskButtonsLayout: VBoxLayout
    private lateinit var standardEditor : StandardEditor<T>
    private var activeProcInstance: ProcessInstance? = null
    private var isOpenedFromTask: Boolean = false
    private var task: Task? = null


    @Subscribe(target = PARENT_CONTROLLER)
    private fun onAfterInitParent(event: Screen.AfterInitEvent) {
        @Suppress("UNCHECKED_CAST")
        standardEditor = hostScreen as StandardEditor<T>

        @Suppress("UNCHECKED_CAST")
        (standardEditor as HasProcessActions<T>).let {
            buttonsContainer = standardEditor.window.getComponentNN(it.getActionsContainerId()) as ComponentContainer

            beforeProcessStartHandler = it.getBeforeProcessStartHandler()
            afterCloseScreenAction = it.getAfterCloseScreenAction()
            businessKeySupplier = it.getBusinessKeySupplier()
            processDefinitionKey = it.getProcessDefinitionKey()
            processVariableEntityName = it.getProcessVariableEntityName()

            //Screen was opened from Task entity
            if (event.options is MapScreenOptions && (event.options as MapScreenOptions).params.containsKey("task")) {
                isOpenedFromTask = true
                task = (event.options as MapScreenOptions).params["task"] as Task

                activeProcInstance = runtimeService.createProcessInstanceQuery()
                    .processInstanceId(task!!.processInstanceId)
                    .singleResult()
            }

        }
    }

    @Subscribe(target = PARENT_CONTROLLER)
    private fun onAfterShowParent(@Suppress("UNUSED_PARAMETER") event: Screen.AfterShowEvent) {
        if (!isOpenedFromTask) {
            //Screen was opened from browse-screen. Try to find active process and task for current user
            activeProcInstance = runtimeService.createProcessInstanceQuery()
                .processDefinitionKey(processDefinitionKey)
                .variableValueEquals(processVariableEntityName, standardEditor.editedEntity)
                .orderByStartTime()
                .desc()
                .singleResult()

            if (activeProcInstance != null) {
                task = taskService.createTaskQuery()
                    .processInstanceId(activeProcInstance!!.id)
                    .taskCandidateOrAssigned(currentUserSubstitution.effectiveUser.username)
                    .active()
                    .singleResult()
            }
        }
        createProcessButtons()
        createTaskButtons()

        refreshButtonsState()
    }

    private fun createProcessButtons() {
        processButtonsLayout = uiComponents.create(VBoxLayout::class.java).apply {
            spacing = true
            setMargin(true, false, false, false)
        }.also {
            it.add(startButton, suspendBtn, activateBtn, cancelBtn)
        }
        buttonsContainer.add(processButtonsLayout)
    }

    private fun createTaskButtons() {
        if (task != null) {
            //Current task. If screen was opened from task, take it from options
            //otherwise query by processInstanceId
            taskButtonsLayout = uiComponents.create(VBoxLayout::class.java).apply {
                spacing = true
                setMargin(true, false, false, false)
            }

            val taskFormData = processFormDataExtractor.getTaskFormData(task!!.id)
            val outcomes = taskFormData?.outcomes!!

            if (outcomes.isNotEmpty()) {
                outcomes.forEach {
                    uiComponents.create(Button::class.java).apply {
                        setWidthFull()
                        icon = it.icon
                        caption = messageBundle.getMessage(it.caption)
                        id = it.id
                        action = createTaskAction(task!!, taskFormData, it)
                    }.let { taskButtonsLayout.add(it) }
                }
            } else if (task!!.assignee.isNullOrEmpty()) {
                //io.jmix.bpmui.screen.defaulttaskform.DefaultTaskProcessForm.onBeforeShow
                uiComponents.create(Button::class.java).apply {
                    setWidthFull()
                    icon = JmixIcon.HAND_GRAB_O.source()
                    caption = "Claim"
                    id = "claimTaskBtn"
                    action = createClaimTaskAction(task!!)
                }.let { taskButtonsLayout.add(it) }
            }
            else {
                uiComponents.create(Button::class.java).apply {
                    setWidthFull()
                    icon = JmixIcon.STEP_FORWARD.source()
                    caption = "Complete"
                    id = "completeTaskBtn"
                    action = createCompleteTaskAction(task!!)
                }.let { taskButtonsLayout.add(it) }
            }

            buttonsContainer.add(taskButtonsLayout)
        }
    }



    private fun createClaimTaskAction(task: Task): Action {
        return BaseAction("claimTaskAction")
            .withHandler {
                standardEditor.closeWithCommit().then {
                    taskService.claim(task.id, currentUserSubstitution.effectiveUser.username)
                }
            }
    }

    private fun createCompleteTaskAction(task: Task): Action {
        return BaseAction("completeTaskAction")
            .withHandler {
                standardEditor.closeWithCommit().then {
                    completeTaskWithNoOutcome(task)
                }
            }
    }

    private fun completeTaskWithNoOutcome(task: Task) {
        taskService.complete(task.id)
        uiEventPublisher.publishEvent(TaskCompletedUiEvent(this, task))
        showTaskCompletionNotification("process.notification.taskCompleted")
        removeButtons()
//        if (annotationProcFormContext.closeEditorAfterAction)
//            this.close(StandardOutcome.COMMIT)
    }

    private val startButton: Button
        get() {
            return uiComponents.create(Button::class.java).apply {
                id = "startProcessBtn"
                caption = messageBundle.getMessage("process.startProcessBtn")
                icon = JmixIcon.STEP_FORWARD.source()
                setWidthFull()
                action = BaseAction("startProcess")
                    .withHandler {
                        if (beforeProcessStartHandler != null)
                            beforeProcessStartHandler!!.accept(standardEditor)
                        val operationResult: OperationResult =
                            standardEditor.closeWithCommit()
//                            if (closeEditorAfterAction) standardEditor.closeWithCommit()
                        //else commitChanges()
                        if (OperationResult.Status.SUCCESS == operationResult.status) {
                            val processVariables: Map<String, Any> = prepareProcessVariables()
                            activeProcInstance =
                                runtimeService.startProcessInstanceByKey(processDefinitionKey, businessKeySupplier.get() , processVariables)

                            notifications.create(Notifications.NotificationType.TRAY)
                                .withCaption(messageBundle.getMessage("process.notification.started"))
                                .show()
                            refreshButtonsState()
                        }
                    }.apply {
                        addEnabledRule { isStartActionEnabled }
                    }
            }
        }

    private val suspendBtn: Button
        get() {
            return uiComponents.create(Button::class.java).apply {
                id = "suspendProcessBtn"
                caption = messageBundle.getMessage("process.suspendProcessBtn")
                icon = JmixIcon.PAUSE.source()
                setWidthFull()
                action = BaseAction("suspendProcess")
                    .withHandler {
                        dialogs.createOptionDialog() //Dialogs.MessageType.CONFIRMATION
                            .withCaption(messageBundle.getMessage("suspendProcessBtn.confirmationDialog.caption"))
                            .withMessage(messageBundle.getMessage("suspendProcessBtn.confirmationDialog.message"))
                            .withActions(
                                DialogAction(DialogAction.Type.OK)
                                    .withHandler {
                                        if (activeProcInstance != null) {
                                            val operationResult: OperationResult = standardEditor.closeWithCommit()
//                                                if (annotationProcFormContext.closeEditorAfterAction) closeWithCommit()
//                                                else commitChanges()
                                            if (OperationResult.Status.SUCCESS == operationResult.status) {
                                                runtimeService.suspendProcessInstanceById(activeProcInstance!!.id)
                                                notifications.create(Notifications.NotificationType.TRAY)
                                                    .withCaption(messageBundle.getMessage("process.notification.suspended"))
                                                    .show()

                                                refreshButtonsState()
                                            }
                                        }
                                    },
                                DialogAction(DialogAction.Type.CANCEL)
                            )
                            .show()
                    }.apply { addEnabledRule { isSuspendActionEnabled } }
            }
        }

    //Dialogs.MessageType.CONFIRMATION
    private val activateBtn: Button
        get() {
            return uiComponents.create(Button::class.java).apply {
                id = "activateProcessBtn"
                caption = messageBundle.getMessage("process.activateProcessBtn")
                icon = JmixIcon.PLAY.source()
                setWidthFull()
                action = BaseAction("activateProcess")
                    .withHandler {
                        if (activeProcInstance != null) {
                            val operationResult: OperationResult = standardEditor.closeWithCommit()
//                                if (annotationProcFormContext.closeEditorAfterAction) closeWithCommit()
//                                else commitChanges()
                            if (OperationResult.Status.SUCCESS == operationResult.status) {
                                runtimeService.activateProcessInstanceById(activeProcInstance!!.id)
                                notifications.create(Notifications.NotificationType.TRAY)
                                    .withCaption(messageBundle.getMessage("process.notification.activated"))
                                    .show()

                                refreshButtonsState()
                            }
                        }
                    }
                    .apply { addEnabledRule { isActivateActionEnabled } }
            }
        }

    private val cancelBtn: Button
        get() {
            return uiComponents.create(Button::class.java).apply {
                id = "cancelProcessBtn"
                caption = messageBundle.getMessage("process.cancelProcessBtn")
                icon = JmixIcon.STOP.source()
                setWidthFull()
                action = BaseAction("cancelProcess")
                    .withHandler {
                        dialogs.createOptionDialog() //Dialogs.MessageType.WARNING
                            .withCaption(messageBundle.getMessage("cancelProcessBtn.confirmationDialog.caption"))
                            .withMessage(messageBundle.getMessage("cancelProcessBtn.confirmationDialog.message"))
                            .withActions(
                                DialogAction(DialogAction.Type.OK)
                                    .withHandler {
                                        val operationResult: OperationResult = standardEditor.closeWithCommit()
//                                            if (annotationProcFormContext.closeEditorAfterAction)
//                                                closeWithCommit()
//                                            else commitChanges()
                                        if (OperationResult.Status.SUCCESS == operationResult.status) {
                                            if (activeProcInstance != null) {
                                                runtimeService.deleteProcessInstance(activeProcInstance!!.id, null)
                                                notifications.create(Notifications.NotificationType.TRAY)
                                                    .withCaption(messageBundle.getMessage("process.notification.canceled"))
                                                    .show()
                                                activeProcInstance = null
                                                refreshButtonsState()
                                            }
                                        }
                                    },
                                DialogAction(DialogAction.Type.CANCEL)
                            )
                            .show()
                    }
                    .apply { addEnabledRule { !isStartActionEnabled } }
            }
        }


    private fun createTaskAction(task: Task, formData: FormData, outcome: FormOutcome): BaseAction {
        return BaseAction(outcome.id)
            .withHandler {
                standardEditor.closeWithCommit().then {
                    val dynamicFormFieldConfigs: List<DynamicFormFieldConfig> = mutableListOf()

                    formData.formParams
                        .filter { "dynamic_fields_config" == it.name }
                        .flatMap { getDialogFields(it.value) }
                        .filterNotNull()
                        .filter { outcome.id == it.outcomeId } to dynamicFormFieldConfigs

                    if (dynamicFormFieldConfigs.isNotEmpty()) {
                        showInputDialog(task, outcome, dynamicFormFieldConfigs)
                    } else {
                        completeTask(task, outcome, mutableMapOf())
                    }
                }
            }
    }


    protected open fun refreshButtonsState() {
        processButtonsLayout.ownComponents
            .filterIsInstance<Button>()
            .mapNotNull { it.action }
            .forEach { it.refreshState() }
    }

    protected open fun getDialogFields(formParamName: String): List<DynamicFormFieldConfig> {
        return entitySerialization.objectFromJson( formParamName,
            TypeToken.getParameterized(MutableList::class.java, DynamicFormFieldConfig::class.java).type
        )
    }

    private fun completeTask(task: Task, outcome: FormOutcome, processVariables: MutableMap<String, Any>) {
        //try to use TaskService
        taskCompletion.withTask(task)
            .withOutcome(outcome.id)
            .withProcessVariables(processVariables)
            .complete()

        showTaskCompletionNotification("process.notification.taskCompleted")
        removeButtons()
//        if (annotationProcFormContext.closeEditorAfterAction)
        standardEditor.closeWithCommit()
        uiEventPublisher.publishEvent(TaskCompletedUiEvent(this, task))
    }

    private fun showTaskCompletionNotification(messageKey: String) {
        notifications.create(Notifications.NotificationType.TRAY)
            .withCaption(messageBundle.getMessage(messageKey))
            .show()
    }

    protected open fun removeButtons() {
        taskButtonsLayout.removeAll()
    }

    private fun showInputDialog(task: Task, formOutcome: FormOutcome, formFieldConfigs: List<DynamicFormFieldConfig>) {
//        val inputParameters = formFieldConfigs.map {
//            (procFormHelper.createComponent(it) as Field<*>).apply {
//                this.setWidthFull()
//                this.caption = messageBundle.getMessage(it.caption!!)
//            }.run {
//                InputParameter(it.variableName!!).withField { this }
//            }
//        }.toTypedArray()
//
//
//        dialogs.createInputDialog(this)
//            .withCaption(procFormHelper.getLocTaskName(task.taskDefinitionKey, processDefinitionKey))
//            .withActions(DialogActions.OK_CANCEL)
//            .withParameters(*inputParameters)
//            .withCloseListener {
//                if (it.closedWith(DialogOutcome.OK)) {
//                    completeTask(task, formOutcome,it.values)
//                }
//            }
//            .show()
    }


    private val isStartActionEnabled: Boolean
        get() = activeProcInstance == null
    private val isSuspendActionEnabled: Boolean
        get() = activeProcInstance != null && !activeProcInstance!!.isSuspended
    private val isActivateActionEnabled: Boolean
        get() = activeProcInstance != null && activeProcInstance!!.isSuspended

    private fun prepareProcessVariables(): MutableMap<String, Any> {
        val variables: MutableMap<String, Any> = mutableMapOf()
        val entityVariableName = (standardEditor as HasProcessActions<*>).getProcessVariableEntityName()
        variables[entityVariableName] = standardEditor.editedEntity
        variables["processVariableEntityName"] = entityVariableName
        return variables
    }
}