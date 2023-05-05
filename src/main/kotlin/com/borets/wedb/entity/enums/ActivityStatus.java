package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum ActivityStatus implements EnumClass<Integer> {

    EDITING(10),
    UNDER_FS_APPROVAL(20),
    NOT_APPROVED(30),
    UNDER_AE_APPROVAL(40),
    UNDER_SERVICE_MANAGER_APPROVAL(45),
    APPROVED(50);

    private Integer id;

    ActivityStatus(Integer value) {
        this.id = value;
    }

    public Integer getId() {
        return id;
    }

    @Nullable
    public static ActivityStatus fromId(Integer id) {
        for (ActivityStatus at : ActivityStatus.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}