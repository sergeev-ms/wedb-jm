package com.borets.wedb.screen.bpm.formcreator

import io.jmix.bpmui.processform.screencreator.ProcessFormScreenCreator
import io.jmix.bpmui.processform.screencreator.ProcessFormScreenCreator.CreationContext
import io.jmix.core.Entity
import io.jmix.ui.ScreenBuilders
import io.jmix.ui.screen.MapScreenOptions
import io.jmix.ui.screen.OpenMode
import io.jmix.ui.screen.Screen
import org.flowable.engine.RuntimeService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.core.Ordered
import org.springframework.core.annotation.Order
import org.springframework.stereotype.Component
import javax.inject.Inject

@Component("wedb_BoretsBpmProcessFormScreenCreator")
@Order(Ordered.LOWEST_PRECEDENCE - 10)
class BoretsBpmProcessFormScreenCreator : ProcessFormScreenCreator {
    @Inject
    private lateinit var screenBuilders: ScreenBuilders
    @Autowired
    private lateinit var runtimeService: RuntimeService

    override fun isApplicableFor(): String {
        return "custom"
    }

    override fun createStartProcessScreen(creationContext: CreationContext): Screen {
        return screenBuilders.screen(creationContext.frameOwner)
            .withScreenId(creationContext.formData!!.screenId)
            .withOpenMode(OpenMode.DIALOG)
            .build()
    }

    override fun createUserTaskScreen(creationContext: CreationContext): Screen {
        return createScreen<Entity>(creationContext)
    }

    private inline fun <reified T : Entity> createScreen(creationContext: CreationContext): Screen {
        val entityVariableName =
            runtimeService.getVariableInstance(creationContext.task.executionId, "processVariableEntityName")
                .value as String

        val entity =
            runtimeService.getVariableInstance(creationContext.task.executionId, entityVariableName).value as T
        return screenBuilders.editor(T::class.java, creationContext.frameOwner)
            .editEntity(entity)
            .withOptions(MapScreenOptions(mutableMapOf("task" to creationContext.task as Any)))
            .withOpenMode(OpenMode.NEW_TAB)
            .build()
    }
}