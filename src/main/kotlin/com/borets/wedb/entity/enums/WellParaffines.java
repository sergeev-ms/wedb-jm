package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum WellParaffines implements EnumClass<String> {

    p1("p1"),
    p2("p2"),
    p3("p3");

    private String id;

    WellParaffines(String value) {
        this.id = value;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static WellParaffines fromId(String id) {
        for (WellParaffines at : WellParaffines.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}