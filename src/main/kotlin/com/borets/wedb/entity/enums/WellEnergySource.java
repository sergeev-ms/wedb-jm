package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum WellEnergySource implements EnumClass<Integer> {

    GRID(10),
    GENERATOR(20);

    private Integer id;

    WellEnergySource(Integer value) {
        this.id = value;
    }

    public Integer getId() {
        return id;
    }

    @Nullable
    public static WellEnergySource fromId(Integer id) {
        for (WellEnergySource at : WellEnergySource.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}