package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class UnitStatus(private val id: Int) : EnumClass<Int> {
    READY(10),
    INSTALLED(20),
    RUNNING(30),
    STOPPED(40),
    FAILED(50),
    OUT(60);

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: Int): UnitStatus? = UnitStatus.values().find { it.id == id }
    }
}