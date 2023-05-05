package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum UnitOwner implements EnumClass<Integer> {

    BORETS(10),
    CLIENT(20),
    COMPETITOR(30),
    PARTNER(40),
    JOINT_VENTURE(50);

    private Integer id;

    UnitOwner(Integer value) {
        this.id = value;
    }

    public Integer getId() {
        return id;
    }

    @Nullable
    public static UnitOwner fromId(Integer id) {
        for (UnitOwner at : UnitOwner.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}