package com.borets.wedb.entity

import com.haulmont.cuba.core.entity.BaseIntegerIdEntity
import io.jmix.core.metamodel.annotation.InstanceName
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.*

@JmixEntity
@Table(name = "WEDB_PAD",
        indexes = [Index(name = "IDX_WEDB_PAD_COUNTRY", columnList = "COUNTRY_ID")],
        uniqueConstraints = [UniqueConstraint(name = "IDX_WEDB_PAD_UNQ", columnNames = ["NAME"])])
@Entity(name = "wedb\$Pad")
class Pad : BaseIntegerIdEntity() {
    @InstanceName
    @Column(name = "NAME")
    var name: String? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COUNTRY_ID")
    var country: CountryExt? = null

    companion object {
        private const val serialVersionUID = -3771632572501525184L
    }
}