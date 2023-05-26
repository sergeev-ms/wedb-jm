package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class InstallType(private val id: Int) : EnumClass<Int> {
    NEW(10),
    INHERITED(20),
    OWN_REPLACEMENT(30);

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: Int): InstallType? = InstallType.values().find { it.id == id }
    }
}