package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class UnitCondition(private val id: String) : EnumClass<String> {
    NEW("n"),
    USED("u"),
    REMANUFACTURED("r");

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: String): UnitCondition? = UnitCondition.values().find { it.id == id }
    }
}