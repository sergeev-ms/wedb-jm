package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum WellScale implements EnumClass<String> {

    s1("s1"),
    s2("s2"),
    s3("s3");

    private String id;

    WellScale(String value) {
        this.id = value;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static WellScale fromId(String id) {
        for (WellScale at : WellScale.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}