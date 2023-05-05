package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum ActivityFailureType implements EnumClass<Integer> {

    FAILURE(10),
    DWO(20);

    private Integer id;

    ActivityFailureType(Integer value) {
        this.id = value;
    }

    public Integer getId() {
        return id;
    }

    @Nullable
    public static ActivityFailureType fromId(Integer id) {
        for (ActivityFailureType at : ActivityFailureType.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}