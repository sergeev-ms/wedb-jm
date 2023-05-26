package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class ActivityFailureType(private val id: Int) : EnumClass<Int> {
    FAILURE(10),
    DWO(20);

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: Int): ActivityFailureType? = ActivityFailureType.values().find { it.id == id }
    }
}