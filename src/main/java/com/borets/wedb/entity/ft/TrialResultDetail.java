package com.borets.wedb.entity.ft;

import com.haulmont.cuba.core.entity.StandardEntity;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.*;

@JmixEntity
@Table(name = "WEDB_TRIAL_RESULT_DETAIL", indexes = {
        @Index(name = "IDX_WEDB_TRIAL_RESULT_DETAIL_CRITERIA_TYPE", columnList = "CRITERIA_TYPE_ID"),
        @Index(name = "IDX_WEDB_TRIAL_RESULT_DETAIL_FIELD_TRIAL", columnList = "FIELD_TRIAL_ID")
})
@Entity(name = "wedb_TrialResultDetail")
public class TrialResultDetail extends StandardEntity {
    private static final long serialVersionUID = -5093172569958070851L;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CRITERIA_TYPE_ID")
    private SuccessCriterionType criteriaType;

    @Lob
    @Column(name = "COMMENT_")
    private String comment;

    @Column(name = "IS_SUCCEED")
    private Boolean isSucceed;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "FIELD_TRIAL_ID", nullable = false)
    private com.borets.wedb.entity.ft.FieldTrial fieldTrial;

    public com.borets.wedb.entity.ft.FieldTrial getFieldTrial() {
        return fieldTrial;
    }

    public void setFieldTrial(FieldTrial fieldTrial) {
        this.fieldTrial = fieldTrial;
    }

    public Boolean getIsSucceed() {
        return isSucceed;
    }

    public void setIsSucceed(Boolean isSucceed) {
        this.isSucceed = isSucceed;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public SuccessCriterionType getCriteriaType() {
        return criteriaType;
    }

    public void setCriteriaType(SuccessCriterionType criteriaType) {
        this.criteriaType = criteriaType;
    }
}