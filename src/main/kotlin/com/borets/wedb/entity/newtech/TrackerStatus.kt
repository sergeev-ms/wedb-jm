package com.borets.wedb.entity.newtech

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class TrackerStatus(private val id: Int) : EnumClass<Int> {
    ORDERED(10),
    SHIPPING(20),
    STOCK(30),
    INSTALLED(40),
    FAILED(50);

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: Int): TrackerStatus? = TrackerStatus.values().find { it.id == id }
    }
}