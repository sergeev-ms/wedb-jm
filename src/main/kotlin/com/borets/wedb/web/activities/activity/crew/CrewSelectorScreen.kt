package com.borets.wedb.web.activities.activity.crew

import com.borets.wedb.entity.activities.Activity
import com.haulmont.cuba.gui.screen.*
import javax.inject.Inject
import io.jmix.ui.component.Button
import io.jmix.ui.model.InstanceContainer
import io.jmix.ui.screen.UiController
import io.jmix.ui.screen.UiDescriptor
import io.jmix.ui.screen.Screen
import io.jmix.ui.screen.Subscribe
import io.jmix.ui.screen.MapScreenOptions
import io.jmix.ui.screen.StandardOutcome

@UiController("wedb_CrewSelectorScreen")
@UiDescriptor("crew-selector-screen.xml")
@LoadDataBeforeShow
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
    private fun onOkBtnClick(event: Button.ClickEvent) {
        close(StandardOutcome.COMMIT)
    }
}