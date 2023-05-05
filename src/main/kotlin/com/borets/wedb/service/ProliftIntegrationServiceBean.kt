package com.borets.wedb.service

import com.borets.wedb.entity.prolift.ProliftCase
import com.borets.wedb.entity.prolift.ProliftEquipment
import com.borets.wedb.entity.prolift.ProliftProject
import com.borets.wedb.prolift.worker.ProliftIntegrationWorker
import com.haulmont.cuba.core.global.DataManager
import org.springframework.stereotype.Service
import javax.inject.Inject


@Service(ProliftIntegrationService.NAME)
class ProliftIntegrationServiceBean : ProliftIntegrationService {
    @Inject
    private lateinit var proliftIntegrationWorker: ProliftIntegrationWorker

    @Inject
    private lateinit var dataManager: DataManager

    override fun getProjects(): List<ProliftProject> {
        return proliftIntegrationWorker.getProjects()
            .map {
                dataManager.create(ProliftProject::class.java).apply {
                    id = it.id
                    name = it.name
                    countryName = it.country?.name
                    client = it.client
                    well = it.well
                    field = it.field
                    creator = it.creator
                    createTs = it.createdAt
                    updateTs = it.updatedAt
                }
            }
            .toList()
            .sortedBy { it.name }
    }

    override fun getCases(projectId: Int): List<ProliftCase> {
        return proliftIntegrationWorker.getProjectCases(projectId)
            .map {
                dataManager.create(ProliftCase::class.java).apply {
                    id = it.id
                    name = it.name
                    createTs = it.createdAt
                    updateTs = it.updatedAt
                }
            }
            .toList()
            .sortedBy { it.name }
    }

    override fun getEquipment(caseId: Int): List<ProliftEquipment> {
        return proliftIntegrationWorker.getCaseEquipment(caseId)
            .map {
                dataManager.create(ProliftEquipment::class.java).apply {
                    number = it.number
                    description = it.desc
                    partNumber = it.partNumber
                    qty = it.quantity
                    od = it.od
                    length = it.length
                    mass = it.mass
                }
            }
            .toList()
            .sortedBy { it.number }
    }

}