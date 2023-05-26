package com.borets.wedb.entity.ft;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.Customer;
import com.borets.wedb.entity.Well;
import com.borets.wedb.entity.enums.UnitTestingResult;
import com.borets.wedb.entity.newtech.TechType;
import com.borets.wedb.entity.newtech.Tracker;
import com.borets.wedb.entity.system.System;
import com.haulmont.cuba.core.entity.StandardEntity;
import com.haulmont.cuba.core.global.AppBeans;
import io.jmix.core.DeletePolicy;
import io.jmix.core.EntityStates;
import io.jmix.core.Messages;
import io.jmix.core.entity.annotation.OnDelete;
import io.jmix.core.metamodel.annotation.Composition;
import io.jmix.core.metamodel.annotation.DependsOnProperties;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.*;
import java.util.List;

@JmixEntity
@Table(name = "WEDB_FIELD_TRIAL", indexes = {
        @Index(name = "IDX_WEDB_FIELD_TRIAL_COUNTRY", columnList = "COUNTRY_ID"),
        @Index(name = "IDX_WEDB_FIELD_TRIAL_CUSTOMER", columnList = "CUSTOMER_ID"),
        @Index(name = "IDX_WEDB_FIELD_TRIAL_WELL", columnList = "WELL_ID"),
        @Index(name = "IDX_WEDB_FIELD_TRIAL_TECHNOLOGY_TYPE", columnList = "TECHNOLOGY_TYPE_ID"),
        @Index(name = "IDX_WEDB_FIELD_TRIAL_SYSTEM", columnList = "SYSTEM_ID"),
        @Index(name = "IDX_WEDB_FIELD_TRIAL_SUCCESS_CRITERIA", columnList = "")
})
@Entity(name = "wedb_FieldTrial")
public class FieldTrial extends StandardEntity {
    private static final long serialVersionUID = -4016339501644101838L;

    @Column(name = "NUMBER_", length = 50)
    String number;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COUNTRY_ID")
    CountryExt country;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CUSTOMER_ID")
    Customer customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "WELL_ID")
    Well well;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TECHNOLOGY_TYPE_ID")
    TechType technologyType;

    @Column(name = "TYPE_")
    Integer type;

    @Column(name = "NPD_NUMBER")
    String npdNumber;

    @Column(name = "TRIAL_RESULT")
    private Integer trialResult;

    @OneToMany(mappedBy = "fieldTrial")
    private List<Tracker> trackers;

    @Composition
    @OnDelete(DeletePolicy.CASCADE)
    @OneToMany(mappedBy = "fieldTrial")
    private List<TrialResultDetail> trialResults;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SYSTEM_ID")
    private System system;

    @OneToMany(mappedBy = "fieldTrial")
    @Composition
    @OnDelete(DeletePolicy.CASCADE)
    private List<SuccessCriterion> successCriteria;

    @Column(name = "DURATION")
    private Integer duration;

    public void setSuccessCriteria(List<SuccessCriterion> successCriteria) {
        this.successCriteria = successCriteria;
    }

    public List<SuccessCriterion> getSuccessCriteria() {
        return successCriteria;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public System getSystem() {
        return system;
    }

    public void setSystem(System system) {
        this.system = system;
    }

    public List<TrialResultDetail> getTrialResults() {
        return trialResults;
    }

    public void setTrialResults(List<TrialResultDetail> trialResults) {
        this.trialResults = trialResults;
    }

    public UnitTestingResult getTrialResult() {
        return trialResult == null ? null : UnitTestingResult.fromId(trialResult);
    }

    public void setTrialResult(UnitTestingResult trialResult) {
        this.trialResult = trialResult == null ? null : trialResult.getId();
    }

    public List<Tracker> getTrackers() {
        return trackers;
    }

    public void setTrackers(List<Tracker> trackers) {
        this.trackers = trackers;
    }

    public void setType(com.borets.wedb.entity.ft.TrialType activityType) {
        this.type = activityType == null ? null : activityType.getId();
    }

    public com.borets.wedb.entity.ft.TrialType getType() {
        return type == null ? null : TrialType.fromId(type);
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public CountryExt getCountry() {
        return country;
    }

    public void setCountry(CountryExt country) {
        this.country = country;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Well getWell() {
        return well;
    }

    public void setWell(Well well) {
        this.well = well;
    }

    public TechType getTechnologyType() {
        return technologyType;
    }

    public void setTechnologyType(TechType technologyType) {
        this.technologyType = technologyType;
    }

    public String getNpdNumber() {
        return npdNumber;
    }

    public void setNpdNumber(String npdNumber) {
        this.npdNumber = npdNumber;
    }

    @DependsOnProperties({"number"})
    @InstanceName
    public String getInstanceTitle() {
        final Messages messages = AppBeans.get(Messages.class);
        final EntityStates entityStates = AppBeans.get(EntityStates.class);
        if (entityStates.isNew(this))
            return messages.getMessage(this.getClass(), "newFieldTrialTitle");
        else
            return messages.formatMessage(this.getClass(), "fieldTrialTitle", getNumber());
    }

}