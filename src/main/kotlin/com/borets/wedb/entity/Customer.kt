package com.borets.wedb.entity

import com.haulmont.cuba.core.entity.StandardEntity
import io.jmix.core.metamodel.annotation.InstanceName
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.*
import javax.validation.constraints.NotNull

@JmixEntity
@Table(name = "WEDB_CUSTOMER", indexes = [Index(name = "IDX_WEDB_CUSTOMER_COUNTRY", columnList = "COUNTRY_ID")])
@Entity(name = "wedb\$Customer")
class Customer : StandardEntity() {
    @InstanceName
    @Column(name = "NAME", nullable = false)
    @NotNull
    var name: String? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COUNTRY_ID")
    var country: CountryExt? = null

    @Column(name = "EXTERNAL_ID")
    var externalId: String? = null

    companion object {
        private const val serialVersionUID = -5931456974810492213L
    }
}