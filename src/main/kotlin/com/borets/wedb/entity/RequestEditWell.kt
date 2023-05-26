package com.borets.wedb.entity

import io.jmix.core.metamodel.annotation.DependsOnProperties
import io.jmix.core.metamodel.annotation.InstanceName
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.Entity
import javax.persistence.FetchType
import javax.persistence.JoinColumn
import javax.persistence.ManyToOne

@JmixEntity
@Entity(name = "wedb\$WellRequestEdit")
class RequestEditWell : RequestWell() {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "WELL_TO_EDIT_ID")
    var wellToEdit: Well? = null


    @InstanceName
    @DependsOnProperties("wellName", "wellID")
    fun getInstanceName(): String {
        return "$wellName ($wellID)"
    }

    companion object {
        private const val serialVersionUID = -5505624343736730146L
    }
}