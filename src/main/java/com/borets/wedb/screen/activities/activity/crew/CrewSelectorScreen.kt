package com.borets.wedb.screen.activities.activity.crew

import com.borets.wedb.entity.activities.Activity
import com.haulmont.cuba.gui.screen.*
import io.jmix.ui.component.Button
import io.jmix.ui.model.InstanceContainer
import io.jmix.ui.screen.*
import javax.inject.Inject

@UiController("wedb_CrewSelectorScreen")
@UiDescriptor("crew-selector-screen.xml")
class CrewSelectorScreen : Screen() {
    @Inject
    private lateinit var activityDc: InstanceContainer<Activity>

    @Subscribe
    private fun onInit(event: InitEvent) {
        (event.options as MapScreenOptions).params["activity"].let {
            activityDc.setItem(it as Activity)
        }
    }

    @Subscribe("okBtn")
    private fun onOkBtnClick(@Suppress("UNUSED_PARAMETER") event: Button.ClickEvent) {
        close(StandardOutcome.COMMIT)
    }
}