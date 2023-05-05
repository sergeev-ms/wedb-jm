package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum InstallPlanStatus implements EnumClass<Integer> {

    DESIGN_IN_PROGRESS(10),
    DESIGN_APPROVED(20),
    EQ_ON_LOCATION(25),
    DONE(30);

    private Integer id;

    InstallPlanStatus(Integer value) {
        this.id = value;
    }

    public Integer getId() {
        return id;
    }

    @Nullable
    public static InstallPlanStatus fromId(Integer id) {
        for (InstallPlanStatus at : InstallPlanStatus.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}