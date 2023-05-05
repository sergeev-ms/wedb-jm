package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum WellDepthGroup implements EnumClass<String> {

    D1("D1"),
    D2("D2"),
    D3("D3"),
    D4("D4");

    private String id;

    WellDepthGroup(String value) {
        this.id = value;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static WellDepthGroup fromId(String id) {
        for (WellDepthGroup at : WellDepthGroup.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}