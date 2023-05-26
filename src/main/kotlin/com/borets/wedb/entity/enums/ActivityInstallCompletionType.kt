package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class ActivityInstallCompletionType(private val id: Int) : EnumClass<Int> {
    REGULAR(10),
    INVERTED(20),
    DUAL(30),
    OTHER(40);

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: Int): ActivityInstallCompletionType? = ActivityInstallCompletionType.values().find { it.id == id }
    }
}