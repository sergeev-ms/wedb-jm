package com.borets.wedb.screen.screens.prolift.proliftproject

import com.borets.wedb.entity.prolift.ProliftCase
import com.borets.wedb.entity.prolift.ProliftEquipment
import com.borets.wedb.entity.prolift.ProliftProject
import com.borets.wedb.service.ProliftIntegrationService
import com.haulmont.cuba.gui.screen.*
import io.jmix.core.LoadContext
import io.jmix.ui.action.Action
import io.jmix.ui.model.CollectionContainer
import io.jmix.ui.model.CollectionLoader
import io.jmix.ui.model.InstanceContainer
import io.jmix.ui.screen.*
import io.jmix.ui.screen.Target
import javax.inject.Inject

@UiController("wedb_ProliftProject.browse")
@UiDescriptor("prolift-project-browse.xml")
@LookupComponent("projectTable")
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
    private fun proliftProjectsDlLoadDelegate(@Suppress("UNUSED_PARAMETER") loadContext:
                                                  LoadContext<ProliftProject>?): MutableList<ProliftProject> {
        return proliftIntegrationService.getProjects().toMutableList()
    }

    @Install(to = "proliftCasesDl", target = Target.DATA_LOADER)
    private fun proliftCasesDlLoadDelegate(@Suppress("UNUSED_PARAMETER") loadContext:
                                               LoadContext<ProliftCase>?): MutableList<ProliftCase> {
        val item = proliftProjectsDc.itemOrNull

        return if (item != null) proliftIntegrationService.getCases(item.id).toMutableList()
        else mutableListOf()
    }


    @Install(to = "equipmentDl", target = Target.DATA_LOADER)
    private fun equipmentDlLoadDelegate(@Suppress("UNUSED_PARAMETER") loadContext:
                                            LoadContext<ProliftEquipment>?): MutableList<ProliftEquipment> {
        val item = proliftCasesDc.itemOrNull
        return if (item != null) proliftIntegrationService.getEquipment(item.id).toMutableList()
        else mutableListOf()
    }

    @Subscribe(id = "proliftProjectsDc", target = Target.DATA_CONTAINER)
    private fun onProliftProjectsDcItemChange(@Suppress("UNUSED_PARAMETER") event:
                                                  InstanceContainer.ItemChangeEvent<ProliftProject>) {
        proliftCasesDl.load()
    }

    @Subscribe(id = "proliftCasesDc", target = Target.DATA_CONTAINER)
    private fun onProliftCasesDcItemChange(@Suppress("UNUSED_PARAMETER") event:
                                               InstanceContainer.ItemChangeEvent<ProliftCase>) {
        equipmentDl.load()
    }


    @Subscribe("caseTable.showEquipment")
    private fun onCaseTableShowEquipment(@Suppress("UNUSED_PARAMETER") event: Action.ActionPerformedEvent) {

    }


}