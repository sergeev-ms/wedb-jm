package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum ActivityInstallSystemType implements EnumClass<Integer> {

    ESP(10),
    HSESP(20),
    PCP(30),
    PLUNGER(40);

    private Integer id;

    ActivityInstallSystemType(Integer value) {
        this.id = value;
    }

    public Integer getId() {
        return id;
    }

    @Nullable
    public static ActivityInstallSystemType fromId(Integer id) {
        for (ActivityInstallSystemType at : ActivityInstallSystemType.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}