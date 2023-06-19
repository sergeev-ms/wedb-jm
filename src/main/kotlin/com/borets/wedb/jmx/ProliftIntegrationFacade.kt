package com.borets.wedb.jmx

import com.borets.wedb.prolift.worker.ProliftIntegrationWorker
import io.jmix.core.security.Authenticated
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.jmx.export.annotation.ManagedOperation
import org.springframework.jmx.export.annotation.ManagedOperationParameter
import org.springframework.jmx.export.annotation.ManagedOperationParameters
import org.springframework.jmx.export.annotation.ManagedResource
import org.springframework.stereotype.Component

@ManagedResource(description = "JMX bean for check Prolift integration")
@Component("wedb_ProliftIntegrationFacade")
open class ProliftIntegrationFacade {
    @Autowired
    private lateinit var proliftIntegrationWorker: ProliftIntegrationWorker

    @ManagedOperation(description = "Get all Projects")
    @Authenticated
    fun getProjects(): String {
        return proliftIntegrationWorker.getProjects().prettyPrint()
    }

    @ManagedOperation(description = "Get Project's cases")
    @ManagedOperationParameters(value = [ManagedOperationParameter(name = "projectId",description = "ID of the Project")])
    @Authenticated
    fun getCases(projectId: Int): String {
        return proliftIntegrationWorker.getProjectCases(projectId).prettyPrint()
    }

    @ManagedOperation(description = "Get Case's equipment")
    @ManagedOperationParameters(value = [ManagedOperationParameter(name = "caseId", description = "ID of the Case")])
    @Authenticated
    fun getCaseEquipment(caseId: Int): String {
        return proliftIntegrationWorker.getCaseEquipment(caseId).prettyPrint()
    }



}

fun Any.prettyPrint(): String {

    var indentLevel = 0
    val indentWidth = 4

    fun padding() = "".padStart(indentLevel * indentWidth)

    val toString = toString()

    val stringBuilder = StringBuilder(toString.length)

    var i = 0
    while (i < toString.length) {
        when (val char = toString[i]) {
            '(', '[', '{' -> {
                indentLevel++
                stringBuilder.appendLine(char).append(padding())
            }

            ')', ']', '}' -> {
                indentLevel--
                stringBuilder.appendLine().append(padding()).append(char)
            }

            ',' -> {
                stringBuilder.appendLine(char).append(padding())
                // ignore space after comma as we have added a newline
                val nextChar = toString.getOrElse(i + 1) { char }
                if (nextChar == ' ') i++
            }

            else -> {
                stringBuilder.append(char)
            }
        }
        i++
    }

    return stringBuilder.toString()
}