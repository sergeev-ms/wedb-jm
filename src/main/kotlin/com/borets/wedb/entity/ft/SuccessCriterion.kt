package com.borets.wedb.entity.ft;

import com.haulmont.cuba.core.entity.StandardEntity;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.*;

@JmixEntity
@Table(name = "WEDB_SUCCESS_CRITERION", indexes = {
        @Index(name = "IDX_WEDB_SUCCESS_CRITERION_FIELD_TRIAL", columnList = "FIELD_TRIAL_ID"),
        @Index(name = "IDX_WEDB_SUCCESS_CRITERION_TYPE", columnList = "TYPE_ID")
})
@Entity(name = "wedb_SuccessCriterion")
public class SuccessCriterion extends StandardEntity {
    private static final long serialVersionUID = -7485319243230101264L;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TYPE_ID")
    private SuccessCriterionType type;

    @Column(name = "PRIMARY_")
    private Boolean primary = false;

    @InstanceName
    @Column(name = "DESCRIPTION")
    private String description;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "FIELD_TRIAL_ID", nullable = false)
    private com.borets.wedb.entity.ft.FieldTrial fieldTrial;

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public com.borets.wedb.entity.ft.FieldTrial getFieldTrial() {
        return fieldTrial;
    }

    public void setFieldTrial(FieldTrial fieldTrial) {
        this.fieldTrial = fieldTrial;
    }

    public Boolean getPrimary() {
        return primary;
    }

    public void setPrimary(Boolean primary) {
        this.primary = primary;
    }

    public SuccessCriterionType getType() {
        return type;
    }

    public void setType(SuccessCriterionType type) {
        this.type = type;
    }
}