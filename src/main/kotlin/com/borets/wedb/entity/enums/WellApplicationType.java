package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum WellApplicationType implements EnumClass<String> {

    CONVENTIONAL("C"),
    UNCONVENTIONAL("U"),
    WATER_PRODUCTION("W"),
    CO2("CO2");

    private String id;

    WellApplicationType(String value) {
        this.id = value;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static WellApplicationType fromId(String id) {
        for (WellApplicationType at : WellApplicationType.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}