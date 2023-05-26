package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class WellGasContent(private val id: String) : EnumClass<String> {
    g1("g1"),
    g2("g2"),
    g3("g3");

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: String): WellGasContent? = WellGasContent.values().find { it.id == id }
    }
}