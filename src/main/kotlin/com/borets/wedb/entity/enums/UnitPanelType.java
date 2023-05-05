package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum UnitPanelType implements EnumClass<Integer> {

    VSD(10),
    SWB(20);

    private Integer id;

    UnitPanelType(Integer value) {
        this.id = value;
    }

    public Integer getId() {
        return id;
    }

    @Nullable
    public static UnitPanelType fromId(Integer id) {
        for (UnitPanelType at : UnitPanelType.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}