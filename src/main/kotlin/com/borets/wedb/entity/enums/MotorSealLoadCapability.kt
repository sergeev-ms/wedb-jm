package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class MotorSealLoadCapability(private val id: String) : EnumClass<String> {
    HL("HL");

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: String): MotorSealLoadCapability? = MotorSealLoadCapability.values().find { it.id == id }
    }
}