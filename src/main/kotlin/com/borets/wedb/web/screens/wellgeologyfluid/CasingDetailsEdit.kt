package com.borets.wedb.web.screens.wellgeologyfluid

import com.borets.addon.mu.datatypes.Length
import com.borets.wedb.entity.WellCasingDetail
import com.borets.wedb.entity.WellGeologyFluid
import com.borets.wedb.entity.WellTubingDetail
import com.borets.wedb.entity.enums.WellCasingSize
import com.borets.wedb.entity.enums.WellCasingWeight
import com.borets.wedb.entity.enums.WellTubeSize
import com.haulmont.chile.core.datatypes.Datatype
import com.haulmont.chile.core.datatypes.DatatypeRegistry
import com.haulmont.cuba.gui.components.*
import java.math.BigDecimal
import javax.inject.Inject
import io.jmix.ui.component.ComboBox
import io.jmix.core.LoadContext
import io.jmix.ui.UiComponents
import io.jmix.ui.component.Table
import io.jmix.ui.component.Component
import io.jmix.ui.component.Label
import io.jmix.ui.component.TextField
import io.jmix.ui.action.BaseAction
import io.jmix.ui.component.data.value.ContainerValueSource
import io.jmix.ui.icon.JmixIcon
import io.jmix.ui.model.DataContext
import io.jmix.ui.model.CollectionPropertyContainer
import io.jmix.ui.model.InstanceLoader
import io.jmix.ui.model.CollectionContainer
import io.jmix.ui.model.CollectionChangeType
import io.jmix.ui.screen.UiController
import io.jmix.ui.screen.UiDescriptor
import io.jmix.ui.screen.EditedEntityContainer
import io.jmix.ui.screen.StandardEditor
import io.jmix.ui.screen.Subscribe
import io.jmix.ui.screen.MapScreenOptions
import io.jmix.ui.screen.Install
import io.jmix.ui.screen.Target
import io.jmix.ui.screen.Target

@UiController("wedb_CasingDetailsEdit")
@UiDescriptor("casing-details-edit.xml")
@EditedEntityContainer("wellGeologyFluidDc")
class CasingDetailsEdit : StandardEditor<WellGeologyFluid>() {

    @Inject
    private lateinit var dataContext: DataContext

    @Inject
    private lateinit var uiComponents: UiComponents

    @Inject
    private lateinit var datatypeRegistry: DatatypeRegistry

    @Inject
    private lateinit var casingDetailsDc: CollectionPropertyContainer<WellCasingDetail>

    @Inject
    private lateinit var wellGeologyFluidDl: InstanceLoader<WellGeologyFluid>

    @Inject
    private lateinit var tubingDetailsDc: CollectionPropertyContainer<WellTubingDetail>

    @Inject
    private lateinit var casingDetailTable: Table<WellCasingDetail>

    @Inject
    private lateinit var tubingDetailTable: Table<WellTubingDetail>

    private lateinit var geologyFluid: WellGeologyFluid

    @Subscribe
    private fun onInit(event: InitEvent) {
        (event.options as MapScreenOptions).params[entityVariableName].let {
            geologyFluid = it as WellGeologyFluid
        }
    }

    @Install(to = "wellGeologyFluidDl", target = Target.DATA_LOADER)
    private fun wellGeologyFluidDlLoadDelegate(loadContext: LoadContext<WellGeologyFluid>): WellGeologyFluid {
        return geologyFluid
    }

    @Subscribe
    private fun onAfterInit(event: AfterInitEvent) {

    }

    @Subscribe
    private fun onBeforeShow(event: BeforeShowEvent) {
        wellGeologyFluidDl.load()
        isCrossFieldValidate = false //avoid cross-filed validation
    }


    @Subscribe("casingDetailTable.create")
    private fun onCasingDetailTableCreate(event: Action.ActionPerformedEvent) {
        dataContext.create(WellCasingDetail::class.java).apply {
            this.wellGeologyFluid = geologyFluid
            this.order = casingDetailsDc.items.size + 1
        }.let {
            casingDetailsDc.mutableItems.add(it)
            casingDetailTable.requestFocus(it, "casingSize")
        }
    }

    companion object {
        const val entityVariableName: String = "geologyFluid"
    }

    @Install(to = "casingDetailTable.order", subject = "columnGenerator")
    private fun casingDetailTableOrderColumnGenerator(wellCasingDetail: WellCasingDetail): Component {
        @Suppress("UnstableApiUsage")
        return uiComponents.create(Label.TYPE_INTEGER).apply {
            this.setWidthFull()
            this.valueSource = ContainerValueSource(casingDetailTable.getInstanceContainer(wellCasingDetail), "order")
        }
    }

    @Install(to = "casingDetailTable.casingSize", subject = "columnGenerator")
    private fun casingDetailTableCasingSizeColumnGenerator(wellCasingDetail: WellCasingDetail): Component {
        return uiComponents.create(LookupField::class.java).apply {
            this.setWidthFull()
            this.isRequired = true
            @Suppress("UNCHECKED_CAST")
            (this as ComboBox<WellCasingSize>).setOptionsEnum(WellCasingSize::class.java)
            this.valueSource =
                ContainerValueSource(casingDetailTable.getInstanceContainer(wellCasingDetail), "casingSize")
        }
    }

    @Install(to = "casingDetailTable.casingWeight", subject = "columnGenerator")
    private fun casingDetailTableCasingWeightColumnGenerator(wellCasingDetail: WellCasingDetail): Component {
        return uiComponents.create(LookupField::class.java).apply {
            this.setWidthFull()
            this.isRequired = true
            @Suppress("UNCHECKED_CAST")
            (this as ComboBox<WellCasingWeight>).setOptionsEnum(WellCasingWeight::class.java)
            this.valueSource =
                ContainerValueSource(casingDetailTable.getInstanceContainer(wellCasingDetail), "casingWeight")
        }
    }

    @Install(to = "casingDetailTable.casingLength", subject = "columnGenerator")
    private fun casingDetailTableCasingLengthColumnGenerator(wellCasingDetail: WellCasingDetail): Component {
        @Suppress("UnstableApiUsage")
        return uiComponents.create(TextField.TYPE_BIGDECIMAL).apply {
            this.setWidthFull()
            this.isRequired = true
            this.datatype = datatypeRegistry.get(Length.NAME) as Datatype<BigDecimal>
            this.valueSource =
                ContainerValueSource(casingDetailTable.getInstanceContainer(wellCasingDetail), "casingLength")
        }
    }

    @Install(to = "casingDetailTable.removeRow", subject = "columnGenerator")
    private fun casingDetailTableRemoveRowColumnGenerator(wellCasingDetail: WellCasingDetail): Component {
        return uiComponents.create(LinkButton::class.java).apply {
            this.icon = CubaIcon.TRASH.source()
            this.action = BaseAction("removeRow").withHandler {
                dataContext.remove(wellCasingDetail)
                casingDetailsDc.mutableItems.remove(wellCasingDetail)
            }
        }
    }

    @Subscribe("tubingDetailTable.create")
    private fun onTubingDetailTableCreate(event: Action.ActionPerformedEvent) {
        dataContext.create(WellTubingDetail::class.java).apply {
            this.wellGeologyFluid = geologyFluid
            this.order = tubingDetailsDc.items.size + 1
        }.let {
            tubingDetailsDc.mutableItems.add(it)
            tubingDetailTable.requestFocus(it, "tubeSize")
        }
    }

    @Install(to = "tubingDetailTable.order", subject = "columnGenerator")
    private fun tubingDetailTableOrderColumnGenerator(wellTubingDetail: WellTubingDetail): Component {
        @Suppress("UnstableApiUsage")
        return uiComponents.create(Label.TYPE_INTEGER).apply {
            this.setWidthFull()
            this.valueSource = ContainerValueSource(tubingDetailTable.getInstanceContainer(wellTubingDetail), "order")
        }
    }

    @Install(to = "tubingDetailTable.tubeSize", subject = "columnGenerator")
    private fun tubingDetailTableTubeSizeColumnGenerator(wellTubingDetail: WellTubingDetail): Component {
        return uiComponents.create(LookupField::class.java).apply {
            this.setWidthFull()
            this.isRequired = true
            @Suppress("UNCHECKED_CAST")
            (this as ComboBox<WellTubeSize>).setOptionsEnum(WellTubeSize::class.java)
            this.valueSource =
                ContainerValueSource(tubingDetailTable.getInstanceContainer(wellTubingDetail), "tubeSize")
        }
    }

    @Install(to = "tubingDetailTable.tubeLength", subject = "columnGenerator")
    private fun tubingDetailTableTubeLengthColumnGenerator(wellTubingDetail: WellTubingDetail): Component {
        @Suppress("UnstableApiUsage")
        return uiComponents.create(TextField.TYPE_BIGDECIMAL).apply {
            this.setWidthFull()
            this.isRequired = true
            this.datatype = datatypeRegistry.get(Length.NAME) as Datatype<BigDecimal>
            this.valueSource =
                ContainerValueSource(tubingDetailTable.getInstanceContainer(wellTubingDetail), "tubeLength")
        }
    }

    @Install(to = "tubingDetailTable.removeRow", subject = "columnGenerator")
    private fun tubingDetailTableRemoveRowColumnGenerator(wellTubingDetail: WellTubingDetail): Component {
        return uiComponents.create(LinkButton::class.java).apply {
            this.icon = CubaIcon.TRASH.source()
            this.action = BaseAction("removeRow").withHandler {
                dataContext.remove(wellTubingDetail)
                tubingDetailsDc.mutableItems.remove(wellTubingDetail)
            }
        }
    }

    @Subscribe(id = "casingDetailsDc", target = Target.DATA_CONTAINER)
    private fun onCasingDetailsDcCollectionChange(event: CollectionContainer.CollectionChangeEvent<WellCasingDetail>) {
        var order = 0
        if (event.changeType == CollectionChangeType.REMOVE_ITEMS) {
            casingDetailsDc.mutableItems.forEach {
                it.order = ++order
            }
        }
    }


}
