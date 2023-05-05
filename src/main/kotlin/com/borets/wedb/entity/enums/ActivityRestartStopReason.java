package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum ActivityRestartStopReason implements EnumClass<Integer> {

    EQUIPMENT_REPLACEMENT(10),
    SOFTWARE_UPDATE(20),
    OTHER(30);

    private Integer id;

    ActivityRestartStopReason(Integer value) {
        this.id = value;
    }

    public Integer getId() {
        return id;
    }

    @Nullable
    public static ActivityRestartStopReason fromId(Integer id) {
        for (ActivityRestartStopReason at : ActivityRestartStopReason.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}