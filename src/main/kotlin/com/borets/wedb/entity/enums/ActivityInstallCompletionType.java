package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum ActivityInstallCompletionType implements EnumClass<Integer> {

    REGULAR(10),
    INVERTED(20),
    DUAL(30),
    OTHER(40);

    private Integer id;

    ActivityInstallCompletionType(Integer value) {
        this.id = value;
    }

    public Integer getId() {
        return id;
    }

    @Nullable
    public static ActivityInstallCompletionType fromId(Integer id) {
        for (ActivityInstallCompletionType at : ActivityInstallCompletionType.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}