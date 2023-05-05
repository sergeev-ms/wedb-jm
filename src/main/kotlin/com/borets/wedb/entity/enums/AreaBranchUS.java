package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum AreaBranchUS implements EnumClass<Integer> {

    MIDLAND(1000),
    BRECKENRIDGE(2000),
    OKLAHOMA_CITY(8000),
    EAST_TEXAS(3000),
    CARLSBAD(2500),
    WESTERN_OKLAHOMA(8500);

    private Integer id;

    AreaBranchUS(Integer value) {
        this.id = value;
    }

    public Integer getId() {
        return id;
    }

    @Nullable
    public static AreaBranchUS fromId(Integer id) {
        for (AreaBranchUS at : AreaBranchUS.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}