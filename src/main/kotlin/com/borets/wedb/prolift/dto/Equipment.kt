package com.borets.wedb.prolift.dto

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import com.fasterxml.jackson.annotation.JsonProperty
import java.math.BigDecimal

@JsonIgnoreProperties(ignoreUnknown = true)
data class Equipment(
    @JsonProperty("number") var number: Int?,
    @JsonProperty("desc") var desc: String?,
    @JsonProperty("partNumber") var partNumber: String?,
    @JsonProperty("quantity") var quantity: Int?,
    @JsonProperty("OD") var od: String?,
    @JsonProperty("length") var length: BigDecimal?,
    @JsonProperty("mass") var mass: BigDecimal?,
)
