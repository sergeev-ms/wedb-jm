package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum UnitDriveType implements EnumClass<Integer> {

    VSD(10),
    FSD(20);

    private Integer id;

    UnitDriveType(Integer value) {
        this.id = value;
    }

    public Integer getId() {
        return id;
    }

    @Nullable
    public static UnitDriveType fromId(Integer id) {
        for (UnitDriveType at : UnitDriveType.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}