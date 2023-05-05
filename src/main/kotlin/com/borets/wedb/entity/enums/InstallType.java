package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum InstallType implements EnumClass<Integer> {

    NEW(10),
    INHERITED(20),
    OWN_REPLACEMENT(30);


    private Integer id;

    InstallType(Integer value) {
        this.id = value;
    }

    public Integer getId() {
        return id;
    }

    @Nullable
    public static InstallType fromId(Integer id) {
        for (InstallType at : InstallType.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}