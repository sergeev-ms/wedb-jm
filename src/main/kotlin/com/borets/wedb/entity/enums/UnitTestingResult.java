package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum UnitTestingResult implements EnumClass<Integer> {

    PASSED(10),
    FAILED(20);

    private Integer id;

    UnitTestingResult(Integer value) {
        this.id = value;
    }

    public Integer getId() {
        return id;
    }

    @Nullable
    public static UnitTestingResult fromId(Integer id) {
        for (UnitTestingResult at : UnitTestingResult.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}