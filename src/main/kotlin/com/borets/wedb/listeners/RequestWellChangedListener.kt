package com.borets.wedb.listeners

import com.borets.wedb.entity.*
import com.borets.wedb.entity.enums.WellRequestStatus
import com.haulmont.cuba.core.TransactionalDataManager
import com.haulmont.cuba.core.app.events.EntityChangedEvent
import com.haulmont.cuba.core.global.View
import com.haulmont.cuba.core.global.ViewBuilder
import io.jmix.core.entity.EntityValues
import org.springframework.context.event.EventListener
import org.springframework.stereotype.Component
import java.util.*
import javax.inject.Inject

@Component("wedb_RequestWellChangedListener")
open class RequestWellChangedListener {
    @Inject
    private lateinit var transactionalDataManager: TransactionalDataManager

    @EventListener
    open fun <T : RequestWell> beforeCommit(event: EntityChangedEvent<T, UUID>) {
        var request = transactionalDataManager.load(event.entityId)
            .view { it.add("requestStatus") }
            .one()
        if (request.requestStatus != WellRequestStatus.APPROVED) return

        val view = ViewBuilder.of(WellSC::class.java)
            .addView(View.LOCAL)
            .addAll(
                "country", "customer", "serviceFacility", "area",
                "district", "basin", "oilfield", "reservoir", "pad"
            )
            .add("geologyFluid") { gfVb ->
                gfVb.addFetchPlan(View.LOCAL)
                    .add("casingDetails", View.LOCAL)
                    .add("tubingDetails", View.LOCAL)
            }.build()

        when (request) {
            is RequestNewWell -> {
                request = transactionalDataManager.load(event.entityId)
                    .view { it.addFetchPlan(view) }
                    .one()

                transactionalDataManager.create(Well::class.java).let {
                    setupWellAttributesFromRequest(request, it)
                }
            }

            is RequestEditWell -> {
                request = transactionalDataManager.load(event.entityId)
                    .view {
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

        WellGeologyFluid.getPropertiesList().forEach { property ->
            EntityValues.setValue(wellToEdit.geologyFluid, property, EntityValues.getValue(wellRequest.geologyFluid, property), true)
        }

        transactionalDataManager.save(wellToEdit.geologyFluid, wellToEdit)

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
            ?.forEach { transactionalDataManager.remove(it) }

        //casings to create
        request.geologyFluid.casingDetails
            ?.filter { installCasingDetail ->
                well.geologyFluid.casingDetails
                    ?.none { wellCasingDetail ->
                        wellCasingDetail.equalsApplicable(installCasingDetail)
                    } ?: true
            }
            ?.forEach { createFrom ->
                transactionalDataManager.create(WellCasingDetail::class.java).apply {
                    wellGeologyFluid = well.geologyFluid
                    order = createFrom.order
                    setCasingSize(createFrom.getCasingSize())
                    setCasingWeight(createFrom.getCasingWeight())
                    casingLength = createFrom.casingLength
                }.let { transactionalDataManager.save(it) }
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
            ?.forEach { transactionalDataManager.remove(it) }

        //tubing to create
        requestWell.geologyFluid.tubingDetails
            ?.filter { installTubingDetail ->
                well.geologyFluid.tubingDetails
                    ?.none { wellTubingDetail ->
                        wellTubingDetail.equalsApplicable(installTubingDetail)
                    } ?: true
            }
            ?.forEach { createFrom ->
                transactionalDataManager.create(WellTubingDetail::class.java).apply {
                    wellGeologyFluid = well.geologyFluid
                    order = createFrom.order
                    setTubeSize(createFrom.getTubeSize())
                    tubeLength = createFrom.tubeLength
                }.let {
                    transactionalDataManager.save(it)
                }
            }
    }
}
