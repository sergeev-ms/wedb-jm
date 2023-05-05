package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum InstallTypePlan implements EnumClass<Integer> {

    DOWNHOLE(10),
    SURFACE(20),
    DOWNHOLE_AND_SURFACE(30),
    POOH(40);


    private Integer id;

    InstallTypePlan(Integer value) {
        this.id = value;
    }

    public Integer getId() {
        return id;
    }

    @Nullable
    public static InstallTypePlan fromId(Integer id) {
        for (InstallTypePlan at : InstallTypePlan.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}