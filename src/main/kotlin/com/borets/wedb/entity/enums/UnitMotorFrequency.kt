package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class UnitMotorFrequency(private val id: Int) : EnumClass<Int> {
    FIFTY_HZ(50),
    SIXTY_HZ(60);

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: Int): UnitMotorFrequency? = UnitMotorFrequency.values().find { it.id == id }
    }
}