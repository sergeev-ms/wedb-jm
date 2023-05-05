package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum ActivityFailureReason implements EnumClass<Integer> {

    SUR_ELECTRICAL(10),
    WELL_PERFORMANCE(30),
    DH_ELECTRICAL(40),
    DH_MECHANICAL(50),
    LOST_IN_HOLE(60),
    CLIENT_DECISION(100),
    MISS_RUN(110);

    private Integer id;

    ActivityFailureReason(Integer value) {
        this.id = value;
    }

    public Integer getId() {
        return id;
    }

    @Nullable
    public static ActivityFailureReason fromId(Integer id) {
        for (ActivityFailureReason at : ActivityFailureReason.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}