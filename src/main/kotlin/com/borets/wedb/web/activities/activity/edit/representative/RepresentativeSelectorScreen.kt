package com.borets.wedb.web.activities.activity.edit.representative

import com.borets.wedb.entity.activities.Activity
import com.borets.wedb.entity.activities.representative.ClientRepresentative
import com.haulmont.cuba.gui.components.*
import javax.inject.Inject
import io.jmix.core.LoadContext
import io.jmix.ui.UiComponents
import io.jmix.ui.component.Table
import io.jmix.ui.component.Component
import io.jmix.ui.component.TextField
import io.jmix.ui.action.BaseAction
import io.jmix.ui.component.data.value.ContainerValueSource
import io.jmix.ui.icon.JmixIcon
import io.jmix.ui.model.CollectionPropertyContainer
import io.jmix.ui.model.DataContext
import io.jmix.ui.model.InstanceContainer
import io.jmix.ui.model.InstanceLoader
import io.jmix.ui.screen.UiController
import io.jmix.ui.screen.UiDescriptor
import io.jmix.ui.screen.EditedEntityContainer
import io.jmix.ui.screen.StandardEditor
import io.jmix.ui.screen.Subscribe
import io.jmix.ui.screen.MapScreenOptions
import io.jmix.ui.screen.Install
import io.jmix.ui.screen.Target
import io.jmix.ui.screen.Target

@UiController("wedb_RepresentativeSelectorScreen")
@UiDescriptor("representative-selector-screen.xml")
@EditedEntityContainer("activityDc")
class RepresentativeSelectorScreen : StandardEditor<Activity>() {
    @Inject
    private lateinit var uiComponents: UiComponents

    @Inject
    private lateinit var dataContext: DataContext

    @Inject
    private lateinit var activityDc: InstanceContainer<Activity>

    @Inject
    private lateinit var activityDl: InstanceLoader<Activity>

    @Inject
    private lateinit var clientRepresentativesDc: CollectionPropertyContainer<ClientRepresentative>

    @Inject
    private lateinit var clientRepresentativesTable: Table<ClientRepresentative>

    private lateinit var editedActivity: Activity

    @Subscribe
    private fun onInit(event: InitEvent) {
        (event.options as MapScreenOptions).params["activity"].let {
            editedActivity = it as Activity
        }
    }

    @Install(to = "activityDl", target = Target.DATA_LOADER)
    private fun activityDlLoadDelegate(loadContext: LoadContext<Activity>?): Activity {
        return editedActivity
    }

    @Subscribe
    private fun onAfterInit(event: AfterInitEvent) {
        activityDl.load()
        isCrossFieldValidate = false //avoid cross-filed validation
    }

    @Subscribe("clientRepresentativesTable.create")
    private fun onClientRepresentativesDgCreate(event: Action.ActionPerformedEvent) {
        val clientRepresentative = dataContext.create(ClientRepresentative::class.java).apply {
            this.activity = activityDc.item
        }
        clientRepresentativesDc.mutableItems.add(clientRepresentative)
        clientRepresentativesTable.requestFocus(clientRepresentative, "name")
    }

    @Subscribe("clientRepresentativesTable.remove")
    private fun onClientRepresentativesDgRemove(event: Action.ActionPerformedEvent) {
        dataContext.remove(clientRepresentativesTable.singleSelected!!)
        clientRepresentativesDc.mutableItems.remove(clientRepresentativesTable.singleSelected!!)
    }

    @Install(to = "clientRepresentativesTable.removeRow", subject = "columnGenerator")
    private fun clientRepresentativesDgRemoveRowColumnGenerator(clientRepresentative: ClientRepresentative): Component {
        return uiComponents.create(LinkButton::class.java).apply {
            this.icon = CubaIcon.TRASH.source()
            this.action = BaseAction("removeRow").withHandler {
                dataContext.remove(clientRepresentative)
                clientRepresentativesDc.mutableItems.remove(clientRepresentative)
            }
        }
    }

    @Install(to = "clientRepresentativesTable.phone", subject = "columnGenerator")
    private fun clientRepresentativesDgPhoneColumnGenerator(clientRepresentative: ClientRepresentative): Component {
        @Suppress("UnstableApiUsage")
        val textField = uiComponents.create(TextField.TYPE_STRING).apply {
            this.setWidthFull()
            this.valueSource =
                ContainerValueSource(clientRepresentativesTable.getInstanceContainer(clientRepresentative), "phone")
        }
        return textField
    }

    @Install(to = "clientRepresentativesTable.name", subject = "columnGenerator")
    private fun clientRepresentativesDgNameColumnGenerator(clientRepresentative: ClientRepresentative): Component {
        @Suppress("UnstableApiUsage")
        return uiComponents.create(TextField.TYPE_STRING).apply {
            this.setWidthFull()
            this.isRequired = true
            this.valueSource =
                ContainerValueSource(clientRepresentativesTable.getInstanceContainer(clientRepresentative), "name")
        }
    }
}