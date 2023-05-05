package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum WellGeometry implements EnumClass<String> {

    VERTICAL("V"),
    HORIZONTAL("H"),
    DEVIATED("DEV");

    private String id;

    WellGeometry(String value) {
        this.id = value;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static WellGeometry fromId(String id) {
        for (WellGeometry at : WellGeometry.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}