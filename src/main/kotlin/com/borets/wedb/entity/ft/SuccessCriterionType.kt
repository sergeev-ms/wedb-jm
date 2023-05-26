package com.borets.wedb.entity.ft

import com.haulmont.cuba.core.entity.BaseUuidEntity
import io.jmix.core.annotation.DeletedBy
import io.jmix.core.annotation.DeletedDate
import io.jmix.core.metamodel.annotation.InstanceName
import io.jmix.core.metamodel.annotation.JmixEntity
import org.springframework.data.annotation.CreatedBy
import org.springframework.data.annotation.CreatedDate
import java.util.*
import javax.persistence.*

@JmixEntity
@Table(name = "WEDB_SUCCESS_CRITERION_TYPE")
@Entity(name = "wedb_SuccessCriterionType")
open class SuccessCriterionType : BaseUuidEntity() {
    @InstanceName
    @Column(name = "TITLE")
    var title: String? = null

    @Column(name = "DESCRIPTION")
    var description: String? = null

    @Column(name = "INCLUDE_TO_RESULTS")
    var includeToResults: Boolean? = true

    @Column(name = "ORDER_")
    var order: Int? = null

    @Temporal(TemporalType.TIMESTAMP)
    @CreatedDate
    @Column(name = "CREATE_TS")
    var createTs: Date? = null

    @CreatedBy
    @Column(name = "CREATED_BY", length = 50)
    var createdBy: String? = null

    @Temporal(TemporalType.TIMESTAMP)
    @DeletedDate
    @Column(name = "DELETE_TS")
    var deleteTs: Date? = null

    @DeletedBy
    @Column(name = "DELETED_BY", length = 50)
    var deletedBy: String? = null

    companion object {
        private const val serialVersionUID = -7485319243230101264L
    }
}