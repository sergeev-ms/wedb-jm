package com.borets.wedb.entity.newtech;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum TrackerStatus implements EnumClass<Integer> {

    ORDERED(10),
    SHIPPING(20),
    STOCK(30),
    INSTALLED(40),
    FAILED(50);

    private Integer id;

    TrackerStatus(Integer value) {
        this.id = value;
    }

    public Integer getId() {
        return id;
    }

    @Nullable
    public static TrackerStatus fromId(Integer id) {
        for (TrackerStatus at : TrackerStatus.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}