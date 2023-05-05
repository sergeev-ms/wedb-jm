package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum WellGasContent implements EnumClass<String> {

    g1("g1"),
    g2("g2"),
    g3("g3");

    private String id;

    WellGasContent(String value) {
        this.id = value;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static WellGasContent fromId(String id) {
        for (WellGasContent at : WellGasContent.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}