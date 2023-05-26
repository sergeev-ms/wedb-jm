package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class UnitTestingResult(private val id: Int) : EnumClass<Int> {
    PASSED(10),
    FAILED(20);

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: Int): UnitTestingResult? = UnitTestingResult.values().find { it.id == id }
    }
}