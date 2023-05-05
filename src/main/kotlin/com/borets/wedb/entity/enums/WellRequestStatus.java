package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum WellRequestStatus implements EnumClass<Integer> {

    EDITING(10),
    UNDER_AE_APPROVAL(20),
    UNDER_HQ_APPROVAL(30),
    APPROVED(40),
    NOT_APPROVED(50);

    private Integer id;

    WellRequestStatus(Integer value) {
        this.id = value;
    }

    public Integer getId() {
        return id;
    }

    @Nullable
    public static WellRequestStatus fromId(Integer id) {
        for (WellRequestStatus at : WellRequestStatus.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}