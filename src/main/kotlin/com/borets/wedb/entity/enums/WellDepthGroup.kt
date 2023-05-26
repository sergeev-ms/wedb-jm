package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class WellDepthGroup(private val id: String) : EnumClass<String> {
    D1("D1"),
    D2("D2"),
    D3("D3"),
    D4("D4");

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: String): WellDepthGroup? = WellDepthGroup.values().find { it.id == id }
    }
}