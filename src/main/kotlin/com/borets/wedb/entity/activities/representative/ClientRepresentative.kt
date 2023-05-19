package com.borets.wedb.entity.activities.representative

import com.borets.wedb.entity.activities.Activity
import com.haulmont.cuba.core.entity.StandardEntity
import io.jmix.core.metamodel.annotation.InstanceName
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.*

@JmixEntity
@Table(name = "WEDB_CLIENT_REPRESENTATIVE", indexes = [
    Index(name = "IDX_WEDB_CLIENT_REPRESENTATIVE_ACTIVITY", columnList = "ACTIVITY_ID")
])
@Entity(name = "wedb_ClientRepresentative")
open class ClientRepresentative : StandardEntity() {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ACTIVITY_ID", nullable = false)
    var activity: Activity? = null

    @InstanceName
    @Column(name = "NAME")
    var name: String? = null

    @Column(name = "PHONE")
    var phone: String? = null

    companion object {
        private const val serialVersionUID = -7592566941668318501L
    }
}