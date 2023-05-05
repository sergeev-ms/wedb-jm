package com.borets.wedb.prolift.dto

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.*

@JsonIgnoreProperties(ignoreUnknown = true)
data class Case(
    @JsonProperty("id") val id: Int,
    @JsonProperty("name") var name: String?,
    @JsonProperty("created_at") val createdAt: Date,
    @JsonProperty("updated_at") val updatedAt: Date
)
