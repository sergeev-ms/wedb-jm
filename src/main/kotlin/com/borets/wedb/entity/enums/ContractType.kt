package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class ContractType(private val id: Int) : EnumClass<Int> {
    SALE(10),
    LEASE(20),
    RENTAL(30);

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: Int): ContractType? = ContractType.values().find { it.id == id }
    }
}