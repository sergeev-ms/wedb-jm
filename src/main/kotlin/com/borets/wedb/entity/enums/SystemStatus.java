package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum SystemStatus implements EnumClass<Integer> {

    READY(10),
    INSTALLED(20),
    RUNNING(30),
    FAILED(40),
    PULLED(50),
    OUT(60);

    private Integer id;

    SystemStatus(Integer value) {
        this.id = value;
    }

    public Integer getId() {
        return id;
    }

    @Nullable
    public static SystemStatus fromId(Integer id) {
        for (SystemStatus at : SystemStatus.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}