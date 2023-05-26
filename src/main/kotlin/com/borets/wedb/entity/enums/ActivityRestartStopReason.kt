package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class ActivityRestartStopReason(private val id: Int) : EnumClass<Int> {
    EQUIPMENT_REPLACEMENT(10),
    SOFTWARE_UPDATE(20),
    OTHER(30);

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: Int): ActivityRestartStopReason? = ActivityRestartStopReason.values().find { it.id == id }
    }
}