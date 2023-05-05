package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum WellCasingSize implements EnumClass<String> {
    FOUR_AND_HALF("4 1/2"),
    FIVE("5"),
    FIVE_AND_HALF("5 1/2"),
    SIX_AND_FIVE_EIGHTS("6 5/8"),
    SEVEN("7"),
    SEVEN_AND_FIVE_EIGHTS("7 5/8"),
    SEVEN_AND_THREE_FOURS("7 3/4"),
    EIGHT_AND_FIVE_EIGHTS("8 5/8"),
    NINE_AND_FIVE_EIGHTS("9 5/8"),
    NINE_AND_SEVEN_EIGHTS("9 7/8"),
    TEN_AND_THREE_FOURS("10 3/4"),
    THIRTEEN_AND_THREE_EIGHTS("13 3/8");

    private String id;

    WellCasingSize(String value) {
        this.id = value;
    }

    public String getId() {
        return id;
    }

    @Nullable
    public static WellCasingSize fromId(String id) {
        for (WellCasingSize at : WellCasingSize.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}