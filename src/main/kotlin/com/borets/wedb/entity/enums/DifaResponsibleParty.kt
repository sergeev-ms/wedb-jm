package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class DifaResponsibleParty(private val id: Int) : EnumClass<Int> {
    BORETS(10),
    CLIENT(20),
    THIRD_PARTY(30);

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: Int): DifaResponsibleParty? = DifaResponsibleParty.values().find { it.id == id }
    }
}