package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum WellViscosity implements EnumClass<String> {

    v1("v1"),
    v2("v2"),
    v3("v3");

    private String id;

    WellViscosity(String value) {
        this.id = value;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static WellViscosity fromId(String id) {
        for (WellViscosity at : WellViscosity.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}