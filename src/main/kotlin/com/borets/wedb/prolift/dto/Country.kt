package com.borets.wedb.prolift.dto

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import com.fasterxml.jackson.annotation.JsonProperty

@JsonIgnoreProperties(ignoreUnknown = true)
data class Country(
    @JsonProperty("code") var code: String?,
    @JsonProperty("name") var name: String?
)
