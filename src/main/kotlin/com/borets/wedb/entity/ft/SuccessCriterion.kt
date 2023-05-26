package com.borets.wedb.entity.ft

import com.haulmont.cuba.core.entity.StandardEntity
import io.jmix.core.metamodel.annotation.InstanceName
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.*

@JmixEntity
@Table(name = "WEDB_SUCCESS_CRITERION", indexes = [
    Index(name = "IDX_WEDB_SUCCESS_CRITERION_FIELD_TRIAL", columnList = "FIELD_TRIAL_ID"),
    Index(name = "IDX_WEDB_SUCCESS_CRITERION_TYPE", columnList = "TYPE_ID")])
@Entity(name = "wedb_SuccessCriterion")
class SuccessCriterion : StandardEntity() {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TYPE_ID")
    var type: SuccessCriterionType? = null

    @Column(name = "PRIMARY_")
    var primary : Boolean? = false

    @InstanceName
    @Column(name = "DESCRIPTION")
    var description: String? = null

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "FIELD_TRIAL_ID", nullable = false)
    var fieldTrial: FieldTrial? = null

    companion object {
        private const val serialVersionUID = -7485319243230101264L
    }
}