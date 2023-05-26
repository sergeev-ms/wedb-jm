package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class WellSolids(private val id: String) : EnumClass<String> {
    I1("I1"),
    I2("I2"),
    I3("I3");

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: String): WellSolids? = WellSolids.values().find { it.id == id }
    }
}