package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class MotorType(private val id: String) : EnumClass<String> {
    IL("IL"),
    PL("PL");

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: String): MotorType? = MotorType.values().find { it.id == id }
    }
}