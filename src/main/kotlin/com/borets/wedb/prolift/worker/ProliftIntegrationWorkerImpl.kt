package com.borets.wedb.prolift.worker

import com.borets.wedb.prolift.dto.Case
import com.borets.wedb.prolift.dto.Equipment
import com.borets.wedb.prolift.dto.Project
import org.slf4j.Logger
import org.springframework.beans.factory.annotation.Value
import org.springframework.core.ParameterizedTypeReference
import org.springframework.http.*
import org.springframework.stereotype.Component
import org.springframework.web.client.RestTemplate
import javax.inject.Inject

@Component
class ProliftIntegrationWorkerImpl : ProliftIntegrationWorker {

    @Value("\${wedb.prolift.uri}")
    private lateinit var proliftUri : String

    @Value("\${wedb.prolift.apiKey}")
    private lateinit var proliftApiKey : String


    @Inject
    private lateinit var log: Logger

    override fun getProjects(): List<Project> {
        val requestEntity: HttpEntity<String> = HttpEntity(null, getAuthHeaders())
        val restTemplate = RestTemplate()

        val response: ResponseEntity<List<Project>> = restTemplate.exchange(
            "${proliftUri}/projects",
            HttpMethod.GET,
            requestEntity,
            object : ParameterizedTypeReference<List<Project>>() {}
        )
        log.info("Projects response status: ${response.statusCode}")
        log.info("Response Projects size: ${response.body?.size}")

        return if (response.statusCode == HttpStatus.OK && response.body != null) {
            response.body!!
        } else listOf()
    }

    override fun getProjectCases(projectId: Number): List<Case> {
        val requestEntity: HttpEntity<String> = HttpEntity(null, getAuthHeaders())
        val restTemplate = RestTemplate()

        val response: ResponseEntity<List<Case>> = restTemplate.exchange(
            "${proliftUri}/projects/$projectId/cases",
            HttpMethod.GET,
            requestEntity,
            object : ParameterizedTypeReference<List<Case>>() {}
        )
        log.info("Cases response status: ${response.statusCode}")
        log.info("Response Cases size: ${response.body?.size}")

        return if (response.statusCode == HttpStatus.OK && response.body != null) {
            response.body!!
        } else listOf()
    }

    override fun getCaseEquipment(caseId: Number): List<Equipment> {
        val requestEntity: HttpEntity<String> = HttpEntity(null, getAuthHeaders())
        val restTemplate = RestTemplate()

        val response: ResponseEntity<List<Equipment>> = restTemplate.exchange(
            "${proliftUri}/cases/$caseId",
            HttpMethod.GET,
            requestEntity,
            object : ParameterizedTypeReference<List<Equipment>>() {}
        )
        log.info("Case response status: ${response.statusCode}")
        log.info("Response Cases size: ${response.body?.size}")

        return if (response.statusCode == HttpStatus.OK && response.body != null) {
            response.body!!
        } else listOf()
    }

    private fun getAuthHeaders(): HttpHeaders {
        val httpHeaders = HttpHeaders()
        httpHeaders.add("api-key", proliftApiKey)
        httpHeaders.add(HttpHeaders.ACCEPT, "application/json")
        return httpHeaders
    }
}