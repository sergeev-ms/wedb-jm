package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class WellGeometry(private val id: String) : EnumClass<String> {
    VERTICAL("V"),
    HORIZONTAL("H"),
    DEVIATED("DEV");

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: String): WellGeometry? = WellGeometry.values().find { it.id == id }
    }
}