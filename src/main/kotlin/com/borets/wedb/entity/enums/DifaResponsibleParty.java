package com.borets.wedb.entity.enums;

import io.jmix.core.metamodel.datatype.impl.EnumClass;

import javax.annotation.Nullable;


public enum DifaResponsibleParty implements EnumClass<Integer> {

    BORETS(10),
    CLIENT(20),
    THIRD_PARTY(30);

    private Integer id;

    DifaResponsibleParty(Integer value) {
        this.id = value;
    }

    public Integer getId() {
        return id;
    }

    @Nullable
    public static DifaResponsibleParty fromId(Integer id) {
        for (DifaResponsibleParty at : DifaResponsibleParty.values()) {
            if (at.getId().equals(id)) {
                return at;
            }
        }
        return null;
    }
}