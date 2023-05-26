package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class WellTubeSize(private val id: String) : EnumClass<String> {
    TWO_AND_THREE_EIGHTS("2 3/8"),
    TWO_AND_FIVE_EIGHTS("2 5/8"),
    TWO_AND_SEVEN_EIGHTS("2 7/8"),
    THREE_AND_HALF("3 1/2"),
    FOUR_AND_HALF("4 1/2"),
    FIVE_AND_HALF("5 1/2");

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: String): WellTubeSize? = WellTubeSize.values().find { it.id == id }
    }
}