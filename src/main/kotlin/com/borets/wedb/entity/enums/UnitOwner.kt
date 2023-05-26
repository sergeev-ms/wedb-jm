package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class UnitOwner(private val id: Int) : EnumClass<Int> {
    BORETS(10),
    CLIENT(20),
    COMPETITOR(30),
    PARTNER(40),
    JOINT_VENTURE(50);

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: Int): UnitOwner? = UnitOwner.values().find { it.id == id }
    }
}