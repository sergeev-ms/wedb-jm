package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum UnitStatus implements EnumClass<Integer> {

    READY(10),
    INSTALLED(20),
    RUNNING(30),
    STOPPED(40),
    FAILED(50),
    OUT(60);

    private Integer id;

    UnitStatus(Integer value) {
        this.id = value;
    }

    public Integer getId() {
        return id;
    }

    @Nullable
    public static UnitStatus fromId(Integer id) {
        for (UnitStatus at : UnitStatus.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}