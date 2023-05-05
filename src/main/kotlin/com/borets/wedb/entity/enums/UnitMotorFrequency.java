package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum UnitMotorFrequency implements EnumClass<Integer> {

    FIFTY_HZ(50),
    SIXTY_HZ(60);

    private Integer id;

    UnitMotorFrequency(Integer value) {
        this.id = value;
    }

    public Integer getId() {
        return id;
    }

    @Nullable
    public static UnitMotorFrequency fromId(Integer id) {
        for (UnitMotorFrequency at : UnitMotorFrequency.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}