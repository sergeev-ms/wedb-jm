package com.borets.wedb.entity.ft;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum TrialType implements EnumClass<Integer> {

    POC(10),
    QUALIFICATION(20);

    private Integer id;

    TrialType(Integer value) {
        this.id = value;
    }

    public Integer getId() {
        return id;
    }

    @Nullable
    public static TrialType fromId(Integer id) {
        for (TrialType at : TrialType.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}