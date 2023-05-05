package com.borets.wedb.service

import com.borets.wedb.entity.prolift.ProliftCase
import com.borets.wedb.entity.prolift.ProliftEquipment
import com.borets.wedb.entity.prolift.ProliftProject

interface ProliftIntegrationService {
    companion object {
        const val NAME = "wedb_ProliftIntegrationService"
    }

    fun getProjects(): List<ProliftProject>
    fun getCases(projectId: Int): List<ProliftCase>
    fun getEquipment(caseId: Int): List<ProliftEquipment>
}