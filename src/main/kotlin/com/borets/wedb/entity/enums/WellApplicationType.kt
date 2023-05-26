package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class WellApplicationType(private val id: String) : EnumClass<String> {
    CONVENTIONAL("C"),
    UNCONVENTIONAL("U"),
    WATER_PRODUCTION("W"),
    CO2("CO2");

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: String): WellApplicationType? = WellApplicationType.values().find { it.id == id }
    }
}