package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum WellTubeSize implements EnumClass<String> {

    TWO_AND_THREE_EIGHTS("2 3/8"),
    TWO_AND_FIVE_EIGHTS("2 5/8"),
    TWO_AND_SEVEN_EIGHTS("2 7/8"),
    THREE_AND_HALF("3 1/2"),
    FOUR_AND_HALF("4 1/2"),
    FIVE_AND_HALF("5 1/2");

    private String id;

    WellTubeSize(String value) {
        this.id = value;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static WellTubeSize fromId(String id) {
        for (WellTubeSize at : WellTubeSize.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}