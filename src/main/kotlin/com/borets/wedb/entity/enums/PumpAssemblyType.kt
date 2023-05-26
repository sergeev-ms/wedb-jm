package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class PumpAssemblyType(private val id: String) : EnumClass<String> {
    FP("FP"),
    CP("CP"),
    PK("PK");

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: String): PumpAssemblyType? = PumpAssemblyType.values().find { it.id == id }
    }
}