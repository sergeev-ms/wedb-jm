package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class WellCorrosion(private val id: String) : EnumClass<String> {
    c1("c1"),
    c2("c2"),
    c3("c3");

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: String): WellCorrosion? = WellCorrosion.values().find { it.id == id }
    }
}