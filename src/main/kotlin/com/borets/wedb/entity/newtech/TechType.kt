package com.borets.wedb.entity.newtech

import com.haulmont.cuba.core.entity.StandardEntity
import io.jmix.core.metamodel.annotation.InstanceName
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.Column
import javax.persistence.Entity
import javax.persistence.Table

@JmixEntity
@Table(name = "WEDB_TECH_TYPE")
@Entity(name = "wedb_TechType")
class TechType : StandardEntity() {
    @InstanceName
    @Column(name = "NAME")
    var name: String? = null

    companion object {
        private const val serialVersionUID = 3588577502064965418L
    }
}