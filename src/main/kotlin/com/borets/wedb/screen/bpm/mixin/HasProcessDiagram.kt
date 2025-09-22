package com.borets.wedb.screen.bpm.mixin

import io.jmix.bpm.entity.ProcessInstanceData
import io.jmix.bpm.util.FlowableEntitiesConverter
import io.jmix.bpmui.screen.processinstance.diagramfragment.BpmnDiagramViewerFragment
import io.jmix.core.Messages
import io.jmix.ui.UiComponents
import io.jmix.ui.component.TabSheet
import io.jmix.ui.component.VBoxLayout
import io.jmix.ui.icon.JmixIcon
import io.jmix.ui.screen.*
import org.flowable.engine.RuntimeService
import org.springframework.context.ApplicationContext


interface HasProcessDiagram<T : Any> : HasTabSheet {
    @Subscribe
    fun beforeShowProcessDiagram(event: Screen.BeforeShowEvent) {
        @Suppress("UNCHECKED_CAST")
        val editor: StandardEditor<T> = event.source as StandardEditor<T>
        val applicationContext = Extensions.getApplicationContext(editor)
        getActiveProcessInstanceData(getProcessDefinitionKey(), editor.editedEntity, applicationContext)
            ?.let { activeProcInstanceData ->
                val tabSheet = editor.window.getComponentNN(tabSheetId)
                if (tabSheet is TabSheet) {
                    val fragments = UiControllerUtils.getScreenContext(editor).fragments
                    val viewerFragment = fragments.create(editor, BpmnDiagramViewerFragment::class.java).apply {
                        setProcessInstanceData(activeProcInstanceData)
                    }

                    val component = viewerFragment.fragment.apply {
                        setWidthFull()
                        setHeight("700px")
                    }

                    val uiComponents: UiComponents = applicationContext.getBean(UiComponents::class.java)
                    val tabContent: VBoxLayout = uiComponents.create(VBoxLayout::class.java).apply {
                        spacing = true
                        setMargin(true, false, false, false)
                        add(component)
                    }

                    tabSheet.addTab("processTab", tabContent).apply {
                        val messages: Messages = applicationContext.getBean(Messages::class.java)
                        caption = messages.getMessage("com.borets.wedb.screen.bpm.mixin", "processTab.caption")
                        icon = JmixIcon.TREE.source()
                    }
                }
            }
    }

    fun getProcessDefinitionKey(): String

    fun getActiveProcessInstanceData(processDefinitionKey: String, entity: T, applicationContext: ApplicationContext)
            : ProcessInstanceData? {
        val runtimeService = applicationContext.getBean(RuntimeService::class.java)
        val entitiesConverter = applicationContext.getBean(FlowableEntitiesConverter::class.java)
        return runtimeService.createProcessInstanceQuery()
            .processDefinitionKey(processDefinitionKey)
            .variableValueEquals(entity)
            .active()
            .orderByStartTime()
            .desc()
            .singleResult()
            .run {
                entitiesConverter.createProcessInstanceData(this)
            }
    }
}