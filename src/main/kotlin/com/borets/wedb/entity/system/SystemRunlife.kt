package com.borets.wedb.entity.system

import io.jmix.core.entity.annotation.JmixGeneratedValue
import io.jmix.core.entity.annotation.JmixId
import io.jmix.core.metamodel.annotation.JmixEntity
import io.jmix.core.metamodel.annotation.JmixProperty
import java.util.*
import javax.persistence.Temporal
import javax.persistence.TemporalType

@JmixEntity(name = "wedb_SystemRunlife")
open class SystemRunlife {

    @JmixGeneratedValue
    @JmixProperty(mandatory = true)
    @JmixId
    var id: UUID? = null

    @Temporal(TemporalType.DATE)
    @Transient
    var windowBegin: Date? = null

    @Temporal(TemporalType.DATE)
    @Transient
    var windowEnd: Date? = null

    var isStoppedByClientDecision: Boolean? = null

    var isRunsInsideWindow: Boolean? = null

    var isOutWithoutStop: Boolean? = null

    var isStoppedInsideWindow: Boolean? = null

    var runlife: Int? = null

    companion object {
        private const val serialVersionUID = 1293319926195392206L
    }
}