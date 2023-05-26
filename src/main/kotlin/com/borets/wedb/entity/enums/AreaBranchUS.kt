package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class AreaBranchUS(private val id: Int) : EnumClass<Int> {
    MIDLAND(1000),
    BRECKENRIDGE(2000),
    OKLAHOMA_CITY(8000),
    EAST_TEXAS(3000),
    CARLSBAD(2500),
    WESTERN_OKLAHOMA(8500);

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: Int): AreaBranchUS? = AreaBranchUS.values().find { it.id == id }
    }
}