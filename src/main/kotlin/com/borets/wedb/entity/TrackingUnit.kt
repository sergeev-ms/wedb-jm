package com.borets.wedb.entity

import com.borets.wedb.entity.units.Unit
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.Entity
import javax.persistence.FetchType
import javax.persistence.JoinColumn
import javax.persistence.ManyToOne

@JmixEntity
@Entity(name = "wedb_TrackingUnit")
class TrackingUnit : Tracking() {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "UNIT_ID")
    var unit: Unit? = null

    companion object {
        private const val serialVersionUID = 7229097215979783981L
    }
}