package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum PumpAssemblyType implements EnumClass<String> {

    FP("FP"),
    CP("CP"),
    PK("PK");

    private String id;

    PumpAssemblyType(String value) {
        this.id = value;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static PumpAssemblyType fromId(String id) {
        for (PumpAssemblyType at : PumpAssemblyType.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}