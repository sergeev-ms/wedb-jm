package com.borets.wedb.entity

import com.borets.addons.pna.entity.Part
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.Entity
import javax.persistence.FetchType
import javax.persistence.JoinColumn
import javax.persistence.ManyToOne

@JmixEntity
@Entity(name = "wedb_TrackingPart")
class TrackingPart : Tracking() {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PART_ID")
    var part: Part? = null

    companion object {
        private const val serialVersionUID = -412332688087578282L
    }
}