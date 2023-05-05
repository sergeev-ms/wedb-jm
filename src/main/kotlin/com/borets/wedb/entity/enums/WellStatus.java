package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum WellStatus implements EnumClass<Integer> {

    READY(10),
    INSTALLED(20),
    RUNNING(30),
    STOPPED(40),
    FAILED(50),
    OUT(60);

    private Integer id;

    WellStatus(Integer value) {
        this.id = value;
    }

    public Integer getId() {
        return id;
    }

    @Nullable
    public static WellStatus fromId(Integer id) {
        for (WellStatus at : WellStatus.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}