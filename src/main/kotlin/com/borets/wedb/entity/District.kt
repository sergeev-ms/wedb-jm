package com.borets.wedb.entity

import com.haulmont.cuba.core.entity.BaseIntegerIdEntity
import io.jmix.core.metamodel.annotation.InstanceName
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.*

@JmixEntity
@Table(name = "WEDB_DISTRICT",
        indexes = [Index(name = "IDX_WEDB_DISTRICT_COUNTRY", columnList = "COUNTRY_ID")],
        uniqueConstraints = [UniqueConstraint(name = "IDX_WEDB_DISTRICT_UNQ", columnNames = ["NAME"])])
@Entity(name = "wedb\$District")
class District : BaseIntegerIdEntity() {
    @InstanceName
    @Column(name = "NAME")
    var name: String? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COUNTRY_ID")
    var country: CountryExt? = null

    companion object {
        private const val serialVersionUID = -4126744363224726774L
    }
}