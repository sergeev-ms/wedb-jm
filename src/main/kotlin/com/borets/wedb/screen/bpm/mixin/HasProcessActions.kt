package com.borets.wedb.screen.bpm.mixin

import com.borets.wedb.screen.bpm.ProcessActionsFragment
import io.jmix.ui.component.Component
import io.jmix.ui.component.ComponentContainer
import io.jmix.ui.screen.Screen
import io.jmix.ui.screen.StandardEditor
import io.jmix.ui.screen.Subscribe
import io.jmix.ui.screen.UiControllerUtils
import java.util.function.Consumer
import java.util.function.Supplier


interface HasProcessActions<T : Any> {
//    @Suppress("InvalidEventHandler")
    @Subscribe
    fun initProcessAction(event: Screen.InitEvent) {
        @Suppress("UNCHECKED_CAST")
        val editor: StandardEditor<T> = event.source as StandardEditor<T>

        val container: Component = editor.window.getComponentNN(getActionsContainerId())
        if (container is ComponentContainer){
            val fragments = UiControllerUtils.getScreenContext(editor).fragments
            val viewerFragment = fragments.create(editor, ProcessActionsFragment::class.java)

            viewerFragment.fragment.apply {
                setWidthFull()
            }.also {
                container.add(it)
            }
        }
    }

    fun getActionsContainerId(): String = "editActions"

    fun getProcessVariableEntityName(): String = "entity"

    fun getAfterCloseScreenAction(): Boolean = true

    fun getProcessDefinitionKey(): String

    fun getBusinessKeySupplier(): Supplier<String>

    fun getBeforeProcessStartHandler(): Consumer<StandardEditor<T>>? = null
}