package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum MotorSealConfiguration implements EnumClass<String> {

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

    private String id;

    MotorSealConfiguration(String value) {
        this.id = value;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static MotorSealConfiguration fromId(String id) {
        for (MotorSealConfiguration at : MotorSealConfiguration.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}