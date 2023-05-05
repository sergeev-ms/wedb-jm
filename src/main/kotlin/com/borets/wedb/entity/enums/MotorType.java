package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum MotorType implements EnumClass<String> {

    IL("IL"),
    PL("PL");

    private String id;

    MotorType(String value) {
        this.id = value;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static MotorType fromId(String id) {
        for (MotorType at : MotorType.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}