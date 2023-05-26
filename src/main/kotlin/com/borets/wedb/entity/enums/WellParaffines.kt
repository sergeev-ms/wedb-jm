package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class WellParaffines(private val id: String) : EnumClass<String> {
    p1("p1"),
    p2("p2"),
    p3("p3");

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: String): WellParaffines? = WellParaffines.values().find { it.id == id }
    }
}