package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class MotorSealConfiguration(private val id: String) : EnumClass<String> {
    SB("SB"),
    BPB("BPB"),
    BPBSL("BPBSL"),
    BSB("BSB"),
    BSBSL("BSBSL"),
    FSB("FSB"),
    LSB("LSB"),
    LSBPB("LSBPB"),
    LSBSB("LSBSB"),
    LSLSL("LSLSL"),
    BSL("BSL"),
    BSLSL("BSLSL"),
    LSL("LSL");

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: String): MotorSealConfiguration? = MotorSealConfiguration.values().find { it.id == id }
    }
}