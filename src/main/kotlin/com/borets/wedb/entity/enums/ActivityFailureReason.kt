package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class ActivityFailureReason(private val id: Int) : EnumClass<Int> {
    SUR_ELECTRICAL(10),
    WELL_PERFORMANCE(30),
    DH_ELECTRICAL(40),
    DH_MECHANICAL(50),
    LOST_IN_HOLE(60),
    CLIENT_DECISION(100),
    MISS_RUN(110);

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: Int): ActivityFailureReason? = ActivityFailureReason.values().find { it.id == id }
    }
}