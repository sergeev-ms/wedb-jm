package com.borets.wedb.entity.activities;

import com.borets.wedb.entity.DifaFailureGroup;
import com.borets.wedb.entity.DifaFfUnit;
import com.borets.wedb.entity.DifaImmediateCause;
import com.borets.wedb.entity.DifaRootCause;
import com.borets.wedb.entity.enums.ActivityType;
import com.borets.wedb.entity.enums.DifaResponsibleParty;
import com.haulmont.cuba.core.entity.annotation.Lookup;
import com.haulmont.cuba.core.entity.annotation.LookupType;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.*;

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_ACTIVITY_DIFA", indexes = {
        @Index(name = "IDX_WEDB_ACTIVITY_DIFA_FF_UNIT", columnList = "FF_UNIT_ID"),
        @Index(name = "IDX_WEDB_ACTIVITY_DIFA_FAILURE_GROUP", columnList = "FAILURE_GROUP_ID"),
        @Index(name = "IDX_WEDB_ACTIVITY_DIFA_IMMEDIATE_CAUSE", columnList = "IMMEDIATE_CAUSE_ID"),
        @Index(name = "IDX_WEDB_ACTIVITY_DIFA_ROOT_CAUSE", columnList = "ROOT_CAUSE_ID")
})
@Entity(name = "wedb$ActivityDIFA")
public class ActivityDIFA extends Activity {
    private static final long serialVersionUID = 2680330921565819989L;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FF_UNIT_ID")
    protected DifaFfUnit ffUnit;

    @ManyToOne(fetch = FetchType.LAZY)
    @Lookup(type = LookupType.DROPDOWN, actions = {"clear"})
    @JoinColumn(name = "FAILURE_GROUP_ID")
    protected DifaFailureGroup failureGroup;

    @ManyToOne(fetch = FetchType.LAZY)
    @Lookup(type = LookupType.DROPDOWN, actions = {"clear"})
    @JoinColumn(name = "IMMEDIATE_CAUSE_ID")
    protected DifaImmediateCause immediateCause;

    @ManyToOne(fetch = FetchType.LAZY)
    @Lookup(type = LookupType.DROPDOWN)
    @JoinColumn(name = "ROOT_CAUSE_ID")
    protected DifaRootCause rootCause;

    @Column(name = "RESPONSIBLE_PARTY")
    protected Integer responsibleParty;

    @Column(name = "DEFECT")
    protected Boolean defect;

    @Column(name = "EHS_NUMBER")
    protected String ehsNumber;

    public String getEhsNumber() {
        return ehsNumber;
    }

    public void setEhsNumber(String ehsNumber) {
        this.ehsNumber = ehsNumber;
    }

    public void setFfUnit(DifaFfUnit ffUnit) {
        this.ffUnit = ffUnit;
    }

    public DifaFfUnit getFfUnit() {
        return ffUnit;
    }

    public void setFailureGroup(DifaFailureGroup failureGroup) {
        this.failureGroup = failureGroup;
    }

    public DifaFailureGroup getFailureGroup() {
        return failureGroup;
    }

    public void setImmediateCause(DifaImmediateCause immediateCause) {
        this.immediateCause = immediateCause;
    }

    public DifaImmediateCause getImmediateCause() {
        return immediateCause;
    }

    public void setRootCause(DifaRootCause rootCause) {
        this.rootCause = rootCause;
    }

    public DifaRootCause getRootCause() {
        return rootCause;
    }


    public DifaResponsibleParty getResponsibleParty() {
        return responsibleParty == null ? null : DifaResponsibleParty.fromId(responsibleParty);
    }

    public void setResponsibleParty(DifaResponsibleParty responsibleParty) {
        this.responsibleParty = responsibleParty == null ? null : responsibleParty.getId();
    }


    public void setDefect(Boolean defect) {
        this.defect = defect;
    }

    public Boolean getDefect() {
        return defect;
    }

    @Override
    protected ActivityType getActivityType() {
        return ActivityType.DIFA;
    }

}