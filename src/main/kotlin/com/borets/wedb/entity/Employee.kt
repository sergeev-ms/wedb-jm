package com.borets.wedb.entity

import com.haulmont.cuba.core.entity.StandardEntity
import io.jmix.core.metamodel.annotation.InstanceName
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.*

@JmixEntity
@Table(name = "WEDB_EMPLOYEE", indexes = [
    Index(name = "IDX_WEDB_EMPLOYEE_COUNTRY", columnList = "COUNTRY_ID"),
    Index(name = "IDX_WEDB_EMPLOYEE_USER", columnList = "USER_ID")])
@Entity(name = "wedb\$Employee")
class Employee : StandardEntity() {
    @InstanceName
    @Column(name = "NAME")
    var name: String? = null

    @Column(name = "FIRST_NAME")
    var firstName: String? = null

    @Column(name = "LAST_NAME")
    var lastName: String? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COUNTRY_ID")
    var country: CountryExt? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "USER_ID")
    var user: User? = null

    @Column(name = "EXTERNAL_ID")
    var externalId: String? = null

    companion object {
        private const val serialVersionUID = -6116151616359264001L
    }
}