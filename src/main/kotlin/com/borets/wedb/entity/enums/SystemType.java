package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum SystemType implements EnumClass<String> {

    ESP("ESP"),
    PCP("PCP"),
    HPS("HPS"),
    WR2("WR2"),
    CBM("CBM"),
    ESPHS("ESPHS"),
    ESP_IMW("ISP/IMW"),
    SAGD("SAGD");

    private String id;

    SystemType(String value) {
        this.id = value;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static SystemType fromId(String id) {
        for (SystemType at : SystemType.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}