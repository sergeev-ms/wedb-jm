package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum WellTemperature implements EnumClass<String> {

    t1("t1"),
    t2("t2"),
    t3("t3"),
    t4("t4");

    private String id;

    WellTemperature(String value) {
        this.id = value;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static WellTemperature fromId(String id) {
        for (WellTemperature at : WellTemperature.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}