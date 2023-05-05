package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum WellCorrosion implements EnumClass<String> {

    c1("c1"),
    c2("c2"),
    c3("c3");

    private String id;

    WellCorrosion(String value) {
        this.id = value;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static WellCorrosion fromId(String id) {
        for (WellCorrosion at : WellCorrosion.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}