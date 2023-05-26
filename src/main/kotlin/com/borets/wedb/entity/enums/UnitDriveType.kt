package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class UnitDriveType(private val id: Int) : EnumClass<Int> {
    VSD(10),
    FSD(20);

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: Int): UnitDriveType? = UnitDriveType.values().find { it.id == id }
    }
}