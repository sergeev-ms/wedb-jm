package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class WellEnergySource(private val id: Int) : EnumClass<Int> {
    GRID(10),
    GENERATOR(20);

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: Int): WellEnergySource? = WellEnergySource.values().find { it.id == id }
    }
}