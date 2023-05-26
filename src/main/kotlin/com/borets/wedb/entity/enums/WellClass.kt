package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class WellClass(private val id: String) : EnumClass<String> {
    OIL("O"),
    GAS("G"),
    OG("OG"),
    DRY("D"),
    INJECTION("I"),
    WATER("W");

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: String): WellClass? = WellClass.values().find { it.id == id }
    }
}