package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class ActivityInstallSystemType(private val id: Int) : EnumClass<Int> {
    ESP(10),
    HSESP(20),
    PCP(30),
    PLUNGER(40);

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: Int): ActivityInstallSystemType? = ActivityInstallSystemType.values().find { it.id == id }
    }
}