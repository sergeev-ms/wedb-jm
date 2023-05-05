package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum ActivityType implements EnumClass<String> {

    INSTALL("I"),
    COMMISSIONING("C"),
    STOP("S"),
    FAILURE("F"),
    PULL("P"),
    TESTING("T"),
    DIFA("D"),
    OUT("O");

    private String id;

    ActivityType(String value) {
        this.id = value;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static ActivityType fromId(String id) {
        for (ActivityType at : ActivityType.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}