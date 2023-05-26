package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class UnitPanelType(private val id: Int) : EnumClass<Int> {
    VSD(10),
    SWB(20);

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: Int): UnitPanelType? = UnitPanelType.values().find { it.id == id }
    }
}