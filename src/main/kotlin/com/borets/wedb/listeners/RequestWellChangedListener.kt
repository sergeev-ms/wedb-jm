package com.borets.wedb.listeners

import com.borets.wedb.entity.*
import com.borets.wedb.entity.enums.WellRequestStatus
import com.haulmont.cuba.core.global.View
import com.haulmont.cuba.core.global.ViewBuilder
import io.jmix.core.FetchPlan
import io.jmix.core.entity.EntityValues
import org.springframework.context.event.EventListener
import org.springframework.stereotype.Component
import java.util.*

@Component("wedb_RequestWellChangedListener")
open class RequestWellChangedListener(private val dataManager: io.jmix.core.DataManager) {

    @EventListener
    open fun <T : RequestWell> beforeCommit(event: io.jmix.core.event.EntityChangedEvent<T>) {
        var request = dataManager.load(event.entityId)
            .fetchPlan { it.add("requestStatus") }
            .one()
        if (request.requestStatus != WellRequestStatus.APPROVED) return

        val view = ViewBuilder.of(WellSC::class.java)
            .addView(View.LOCAL)
            .addAll(
                "country", "customer", "serviceFacility", "area",
                "district", "basin", "oilfield", "reservoir", "pad"
            )
            .add("geologyFluid") { gfVb ->
                gfVb.addFetchPlan(FetchPlan.LOCAL)
                    .add("casingDetails", FetchPlan.LOCAL)
                    .add("tubingDetails", FetchPlan.LOCAL)
            }.build()

        when (request) {
            is RequestNewWell -> {
                request = dataManager.load(event.entityId)
                    .fetchPlan { it.addFetchPlan(view) }
                    .one()

                setupWellAttributesFromRequest(request, dataManager.create(Well::class.java))
            }

            is RequestEditWell -> {
                request = dataManager.load(event.entityId)
                    .fetchPlan {
                        it.addFetchPlan(view)
                            .add("wellToEdit") { wteVb ->
                                wteVb.addFetchPlan(view)
                            }
                    }
                    .one()
                if ((request as RequestEditWell).wellToEdit == null) return
                setupWellAttributesFromRequest(request, request.wellToEdit)
            }
        }
    }

    private fun setupWellAttributesFromRequest(wellRequest: RequestWell, wellToEdit: Well) {
        Well.getAttributeNamesToCopy().forEach {
            EntityValues.setValue(wellToEdit, it, EntityValues.getValue(wellRequest, it), true)
        }

        WellGeologyFluid.propertiesList.forEach { property ->
            EntityValues.setValue(wellToEdit.geologyFluid, property, EntityValues.getValue(wellRequest.geologyFluid, property), true)
        }

        dataManager.save(wellToEdit.geologyFluid, wellToEdit)

        syncCasingDetails(wellRequest, wellToEdit)
        syncTubingDetails(wellRequest, wellToEdit)

    }

    private fun syncCasingDetails(request: RequestWell, well: Well) {
        //casings to remove
        well.geologyFluid.casingDetails
            ?.filter { wellCasingDetail ->
                request.geologyFluid.casingDetails
                    ?.none { requestCasingDetail ->
                        requestCasingDetail.equalsApplicable(wellCasingDetail)
                    } ?: true
            }
            ?.forEach { dataManager.remove(it) }

        //casings to create
        request.geologyFluid.casingDetails
            ?.filter { installCasingDetail ->
                well.geologyFluid.casingDetails
                    ?.none { wellCasingDetail ->
                        wellCasingDetail.equalsApplicable(installCasingDetail)
                    } ?: true
            }
            ?.forEach { createFrom ->
                dataManager.create(WellCasingDetail::class.java).apply {
                    wellGeologyFluid = well.geologyFluid
                    order = createFrom.order
                    setCasingSize(createFrom.getCasingSize())
                    setCasingWeight(createFrom.getCasingWeight())
                    casingLength = createFrom.casingLength
                }.let { dataManager.save(it) }
            }
    }

    private fun syncTubingDetails(requestWell: RequestWell, well: Well) {
        //tubing to remove
        well.geologyFluid.tubingDetails
            ?.filter { wellTubingDetail ->
                requestWell.geologyFluid.tubingDetails
                    ?.none { installTubingDetail ->
                        installTubingDetail.equalsApplicable(wellTubingDetail)
                    } ?: true
            }
            ?.forEach { dataManager.remove(it) }

        //tubing to create
        requestWell.geologyFluid.tubingDetails
            ?.filter { installTubingDetail ->
                well.geologyFluid.tubingDetails
                    ?.none { wellTubingDetail ->
                        wellTubingDetail.equalsApplicable(installTubingDetail)
                    } ?: true
            }
            ?.forEach { createFrom ->
                dataManager.create(WellTubingDetail::class.java).apply {
                    wellGeologyFluid = well.geologyFluid
                    order = createFrom.order
                    setTubeSize(createFrom.getTubeSize())
                    tubeLength = createFrom.tubeLength
                }.let {
                    dataManager.save(it)
                }
            }
    }
}
