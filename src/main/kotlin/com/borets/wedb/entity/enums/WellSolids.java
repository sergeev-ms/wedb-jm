package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum WellSolids implements EnumClass<String> {

    I1("I1"),
    I2("I2"),
    I3("I3");

    private String id;

    WellSolids(String value) {
        this.id = value;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static WellSolids fromId(String id) {
        for (WellSolids at : WellSolids.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}