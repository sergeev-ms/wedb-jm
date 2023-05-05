package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum UnitVisualCheck implements EnumClass<Integer> {
    GOOD(10),
    BAD(20);

    private Integer id;

    UnitVisualCheck(Integer value) {
        this.id = value;
    }

    public Integer getId() {
        return id;
    }

    @Nullable
    public static UnitVisualCheck fromId(Integer id) {
        for (UnitVisualCheck at : UnitVisualCheck.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}