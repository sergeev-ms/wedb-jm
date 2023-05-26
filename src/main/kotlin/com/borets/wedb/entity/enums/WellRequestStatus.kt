package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class WellRequestStatus(private val id: Int) : EnumClass<Int> {
    EDITING(10),
    UNDER_AE_APPROVAL(20),
    UNDER_HQ_APPROVAL(30),
    APPROVED(40),
    NOT_APPROVED(50);

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: Int): WellRequestStatus? = WellRequestStatus.values().find { it.id == id }
    }
}