package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class ActivityStatus(private val id: Int) : EnumClass<Int> {
    EDITING(10),
    UNDER_FS_APPROVAL(20),
    NOT_APPROVED(30),
    UNDER_AE_APPROVAL(40),
    UNDER_SERVICE_MANAGER_APPROVAL(45),
    APPROVED(50);

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: Int): ActivityStatus? = ActivityStatus.values().find { it.id == id }
    }
}