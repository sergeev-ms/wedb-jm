package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class WellFieldType(private val id: String) : EnumClass<String> {
    LAND("l"),
    OFFSHORE("o");

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: String): WellFieldType? = WellFieldType.values().find { it.id == id }
    }
}