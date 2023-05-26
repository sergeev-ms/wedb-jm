package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class InstallPlanStatus(private val id: Int) : EnumClass<Int> {
    DESIGN_IN_PROGRESS(10),
    DESIGN_APPROVED(20),
    EQ_ON_LOCATION(25),
    DONE(30);

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: Int): InstallPlanStatus? = InstallPlanStatus.values().find { it.id == id }
    }
}