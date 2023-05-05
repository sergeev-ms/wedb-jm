package com.borets.wedb.web.screens.prolift.proliftproject

import com.borets.wedb.entity.prolift.ProliftCase
import com.borets.wedb.entity.prolift.ProliftEquipment
import com.borets.wedb.entity.prolift.ProliftProject
import com.borets.wedb.service.ProliftIntegrationService
import com.haulmont.cuba.gui.components.Action
import com.haulmont.cuba.gui.screen.*
import javax.inject.Inject
import io.jmix.core.LoadContext
import io.jmix.ui.model.CollectionContainer
import io.jmix.ui.model.CollectionLoader
import io.jmix.ui.model.InstanceContainer
import io.jmix.ui.screen.UiController
import io.jmix.ui.screen.UiDescriptor
import io.jmix.ui.screen.LookupComponent
import io.jmix.ui.screen.StandardLookup
import io.jmix.ui.screen.Install
import io.jmix.ui.screen.Target
import io.jmix.ui.screen.Subscribe
import io.jmix.ui.screen.Target

@UiController("wedb_ProliftProject.browse")
@UiDescriptor("prolift-project-browse.xml")
@LookupComponent("projectTable")
@LoadDataBeforeShow
class ProliftProjectBrowse : StandardLookup<ProliftProject>() {

    @Inject
    private lateinit var proliftIntegrationService: ProliftIntegrationService

    @Inject
    private lateinit var proliftCasesDc: CollectionContainer<ProliftCase>

    @Inject
    private lateinit var proliftProjectsDc: CollectionContainer<ProliftProject>

    @Inject
    private lateinit var proliftCasesDl: CollectionLoader<ProliftCase>

    @Inject
    private lateinit var equipmentDl: CollectionLoader<ProliftEquipment>

    @Install(to = "proliftProjectsDl", target = Target.DATA_LOADER)
    private fun proliftProjectsDlLoadDelegate(loadContext: LoadContext<ProliftProject>?): MutableList<ProliftProject> {
        return proliftIntegrationService.getProjects().toMutableList()
    }

    @Install(to = "proliftCasesDl", target = Target.DATA_LOADER)
    private fun proliftCasesDlLoadDelegate(loadContext: LoadContext<ProliftCase>?): MutableList<ProliftCase> {
        val item = proliftProjectsDc.itemOrNull

        return if (item != null) proliftIntegrationService.getCases(item.id).toMutableList()
        else mutableListOf()
    }


    @Install(to = "equipmentDl", target = Target.DATA_LOADER)
    private fun equipmentDlLoadDelegate(loadContext: LoadContext<ProliftEquipment>?): MutableList<ProliftEquipment> {
        val item = proliftCasesDc.itemOrNull
        return if (item != null) proliftIntegrationService.getEquipment(item.id).toMutableList()
        else mutableListOf()
    }

    @Subscribe(id = "proliftProjectsDc", target = Target.DATA_CONTAINER)
    private fun onProliftProjectsDcItemChange(event: InstanceContainer.ItemChangeEvent<ProliftProject>) {
        proliftCasesDl.load()
    }

    @Subscribe(id = "proliftCasesDc", target = Target.DATA_CONTAINER)
    private fun onProliftCasesDcItemChange(event: InstanceContainer.ItemChangeEvent<ProliftCase>) {
        equipmentDl.load()
    }


    @Subscribe("caseTable.showEquipment")
    private fun onCaseTableShowEquipment(event: Action.ActionPerformedEvent) {

    }


}