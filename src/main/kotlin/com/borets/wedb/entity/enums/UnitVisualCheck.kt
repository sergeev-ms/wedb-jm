package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class UnitVisualCheck(private val id: Int) : EnumClass<Int> {
    GOOD(10),
    BAD(20);

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: Int): UnitVisualCheck? = UnitVisualCheck.values().find { it.id == id }
    }
}