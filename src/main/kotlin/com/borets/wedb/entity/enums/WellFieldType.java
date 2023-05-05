package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum WellFieldType implements EnumClass<String> {

    LAND("l"),
    OFFSHORE("o");

    private String id;

    WellFieldType(String value) {
        this.id = value;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static WellFieldType fromId(String id) {
        for (WellFieldType at : WellFieldType.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}