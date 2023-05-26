package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class WellRemovalReason(private val id: Int) : EnumClass<Int> {
    SHUT(10),
    CONVERSION(20),
    LOST(30);

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: Int): WellRemovalReason? = WellRemovalReason.values().find { it.id == id }
    }
}