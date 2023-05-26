package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class SystemType(private val id: String) : EnumClass<String> {
    ESP("ESP"),
    PCP("PCP"),
    HPS("HPS"),
    WR2("WR2"),
    CBM("CBM"),
    ESPHS("ESPHS"),
    ESP_IMW("ISP/IMW"),
    SAGD("SAGD");

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: String): SystemType? = SystemType.values().find { it.id == id }
    }
}