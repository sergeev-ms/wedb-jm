package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class InstallTypePlan(private val id: Int) : EnumClass<Int> {
    DOWNHOLE(10),
    SURFACE(20),
    DOWNHOLE_AND_SURFACE(30),
    POOH(40);

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: Int): InstallTypePlan? = InstallTypePlan.values().find { it.id == id }
    }
}