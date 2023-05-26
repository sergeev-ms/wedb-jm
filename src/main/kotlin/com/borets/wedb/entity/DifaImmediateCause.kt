package com.borets.wedb.entity

import com.haulmont.cuba.core.entity.StandardEntity
import io.jmix.core.metamodel.annotation.InstanceName
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.Column
import javax.persistence.Entity
import javax.persistence.Table

@JmixEntity
@Table(name = "WEDB_DIFA_IMMEDIATE_CAUSE")
@Entity(name = "wedb\$DifaImmediateCause")
class DifaImmediateCause : StandardEntity() {
    @InstanceName
    @Column(name = "NAME")
    var name: String? = null

    companion object {
        private const val serialVersionUID = -7871849272436697607L
    }
}