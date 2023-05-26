package com.borets.wedb.entity.ft

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class TrialType(private val id: Int) : EnumClass<Int> {
    POC(10),
    QUALIFICATION(20);

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: Int): TrialType? = TrialType.values().find { it.id == id }
    }
}