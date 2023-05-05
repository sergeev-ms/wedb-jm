package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum MotorSealLoadCapability implements EnumClass<String> {

    HL("HL");

    private String id;

    MotorSealLoadCapability(String value) {
        this.id = value;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static MotorSealLoadCapability fromId(String id) {
        for (MotorSealLoadCapability at : MotorSealLoadCapability.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}