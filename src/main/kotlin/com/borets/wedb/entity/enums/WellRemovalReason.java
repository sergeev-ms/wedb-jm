package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum WellRemovalReason implements EnumClass<Integer> {

    SHUT(10),
    CONVERSION(20),
    LOST(30);

    private Integer id;

    WellRemovalReason(Integer value) {
        this.id = value;
    }

    public Integer getId() {
        return id;
    }

    @Nullable
    public static WellRemovalReason fromId(Integer id) {
        for (WellRemovalReason at : WellRemovalReason.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}