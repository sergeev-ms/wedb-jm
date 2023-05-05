package com.borets.wedb.prolift.dto

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.*

@JsonIgnoreProperties(ignoreUnknown = true)
data class Project(
    @JsonProperty("id") val id: Int,
    @JsonProperty("name") var name: String?,
    @JsonProperty("client") var client: String?,
    @JsonProperty("field") var field: String?,
    @JsonProperty("pad") var pad: String?,
    @JsonProperty("well") var well: String?,
    @JsonProperty("creator") var creator: String?,
    @JsonProperty("country") val country: Country?,
    @JsonProperty("created_at") val createdAt: Date,
    @JsonProperty("updated_at") val updatedAt: Date
)