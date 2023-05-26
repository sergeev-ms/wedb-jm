package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class ActivityType(private val id: String) : EnumClass<String> {
    INSTALL("I"),
    COMMISSIONING("C"),
    STOP("S"),
    FAILURE("F"),
    PULL("P"),
    TESTING("T"),
    DIFA("D"),
    OUT("O");

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: String): ActivityType? = ActivityType.values().find { it.id == id }
    }
}