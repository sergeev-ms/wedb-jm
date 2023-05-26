package com.borets.wedb.entity

import com.haulmont.cuba.core.entity.BaseUuidEntity
import io.jmix.core.annotation.DeletedBy
import io.jmix.core.annotation.DeletedDate
import io.jmix.core.metamodel.annotation.InstanceName
import io.jmix.core.metamodel.annotation.JmixEntity
import java.util.*
import javax.persistence.*

@JmixEntity
@Table(name = "WEDB_MANUFACTURER")
@Entity(name = "wedb\$Manufacturer")
open class Manufacturer : BaseUuidEntity() {
    @Temporal(TemporalType.DATE)
    @DeletedDate
    @Column(name = "DELETE_TS")
    var deleteTs: Date? = null

    @DeletedBy
    @Column(name = "DELETED_BY", length = 50)
    var deletedBy: String? = null

    @InstanceName
    @Column(name = "NAME")
    var name: String? = null


    companion object {
        private const val serialVersionUID = -6516696522502988393L
    }
}