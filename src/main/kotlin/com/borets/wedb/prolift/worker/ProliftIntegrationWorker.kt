package com.borets.wedb.prolift.worker

import com.borets.wedb.prolift.dto.Case
import com.borets.wedb.prolift.dto.Equipment
import com.borets.wedb.prolift.dto.Project

interface ProliftIntegrationWorker {
    fun getProjects(): List<Project>
    fun getProjectCases(projectId: Number): List<Case>
    fun getCaseEquipment(caseId: Number): List<Equipment>
}