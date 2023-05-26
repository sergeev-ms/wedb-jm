package com.borets.wedb.entity.newtech

import com.borets.wedb.entity.CountryExt
import com.borets.wedb.entity.User
import com.haulmont.cuba.core.entity.StandardEntity
import io.jmix.core.metamodel.annotation.InstanceName
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.*

@JmixEntity
@Table(name = "WEDB_NTT_RESPONSIBLE", indexes = [Index(name = "IDX_WEDB_NTT_RESPONSIBLE_COUNTRY", columnList = "COUNTRY_ID"), Index(name = "IDX_WEDB_NTT_RESPONSIBLE_USER", columnList = "USER_ID")])
@Entity(name = "wedb_NTTResponsible")
class NTTResponsible : StandardEntity() {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COUNTRY_ID")
    var country: CountryExt? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @InstanceName
    @JoinColumn(name = "USER_ID")
    var user: User? = null

    companion object {
        private const val serialVersionUID = -7241749596720368912L
    }
}