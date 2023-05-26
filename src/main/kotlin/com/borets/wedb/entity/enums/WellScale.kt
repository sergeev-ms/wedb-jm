package com.borets.wedb.entity.enums

import io.jmix.core.metamodel.datatype.impl.EnumClass

enum class WellScale(private val id: String) : EnumClass<String> {
    s1("s1"),
    s2("s2"),
    s3("s3");

    override fun getId() = id

    companion object {

        @JvmStatic
        fun fromId(id: String): WellScale? = WellScale.values().find { it.id == id }
    }
}