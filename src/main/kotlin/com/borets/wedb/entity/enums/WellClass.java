package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum WellClass implements EnumClass<String> {

    OIL("O"),
    GAS("G"),
    OG("OG"),
    DRY("D"),
    INJECTION("I"),
    WATER("W");

    private String id;

    WellClass(String value) {
        this.id = value;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static WellClass fromId(String id) {
        for (WellClass at : WellClass.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}