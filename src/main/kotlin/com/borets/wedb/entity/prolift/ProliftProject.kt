package com.borets.wedb.entity.prolift

import com.haulmont.cuba.core.entity.BaseIntegerIdEntity
import io.jmix.core.metamodel.annotation.InstanceName
import io.jmix.core.metamodel.annotation.JmixEntity
import org.springframework.data.annotation.CreatedBy
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedBy
import org.springframework.data.annotation.LastModifiedDate
import java.util.*
import javax.persistence.Temporal
import javax.persistence.TemporalType

@JmixEntity(name = "wedb_ProliftProject")
open class ProliftProject : BaseIntegerIdEntity() {
    @InstanceName
    var name: String? = null

    var countryName: String? = null

    var client: String? = null

    var field: String? = null

    var pad: String? = null

    var well: String? = null

    var creator: String? = null

    @Temporal(TemporalType.TIMESTAMP)
    @CreatedDate
    var createTs: Date? = null

    @CreatedBy
    var createdBy: String? = null

    @Temporal(TemporalType.TIMESTAMP)
    @LastModifiedDate
    var updateTs: Date? = null

    @LastModifiedBy
    var updatedBy: String? = null
}