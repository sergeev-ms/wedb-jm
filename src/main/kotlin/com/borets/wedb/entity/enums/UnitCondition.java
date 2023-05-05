package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum UnitCondition implements EnumClass<String> {

    NEW("n"),
    USED("u"),
    REMANUFACTURED("r");

    private String id;

    UnitCondition(String value) {
        this.id = value;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static UnitCondition fromId(String id) {
        for (UnitCondition at : UnitCondition.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}