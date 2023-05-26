package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class WellViscosity(private val id: String) : EnumClass<String> {
    v1("v1"),
    v2("v2"),
    v3("v3");

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: String): WellViscosity? = WellViscosity.values().find { it.id == id }
    }
}