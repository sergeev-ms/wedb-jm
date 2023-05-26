package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class WellTemperature(private val id: String) : EnumClass<String> {
    t1("t1"),
    t2("t2"),
    t3("t3"),
    t4("t4");

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: String): WellTemperature? = WellTemperature.values().find { it.id == id }
    }
}