package com.borets.wedb.entity.ft

import com.haulmont.cuba.core.entity.StandardEntity
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.*

@JmixEntity
@Table(name = "WEDB_TRIAL_RESULT_DETAIL", indexes = [
    Index(name = "IDX_WEDB_TRIAL_RESULT_DETAIL_CRITERIA_TYPE", columnList = "CRITERIA_TYPE_ID"),
    Index(name = "IDX_WEDB_TRIAL_RESULT_DETAIL_FIELD_TRIAL", columnList = "FIELD_TRIAL_ID")])
@Entity(name = "wedb_TrialResultDetail")
class TrialResultDetail : StandardEntity() {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CRITERIA_TYPE_ID")
    var criteriaType: SuccessCriterionType? = null

    @Lob
    @Column(name = "COMMENT_")
    var comment: String? = null

    @Column(name = "IS_SUCCEED")
    var isSucceed: Boolean? = null

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "FIELD_TRIAL_ID", nullable = false)
    var fieldTrial: FieldTrial? = null

    companion object {
        private const val serialVersionUID = -5093172569958070851L
    }
}