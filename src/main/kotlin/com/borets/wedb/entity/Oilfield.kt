package com.borets.wedb.entity

import com.haulmont.cuba.core.entity.BaseIntegerIdEntity
import io.jmix.core.metamodel.annotation.InstanceName
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.*

@JmixEntity
@Table(name = "WEDB_OILFIELD", indexes = [
    Index(name = "IDX_WEDB_OILFIELD_COUNTRY", columnList = "COUNTRY_ID")
], uniqueConstraints = [
    UniqueConstraint(name = "IDX_WEDB_OILFIELD_UNQ", columnNames = ["NAME"])
])
@Entity(name = "wedb\$Oilfield")
open class Oilfield : BaseIntegerIdEntity() {
    @InstanceName
    @Column(name = "NAME")
    var name: String? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COUNTRY_ID")
    var country: CountryExt? = null

    @Column(name = "EXTERNAL_ID")
    var externalId: String? = null

    companion object {
        private const val serialVersionUID = -6208277511892094724L
    }
}