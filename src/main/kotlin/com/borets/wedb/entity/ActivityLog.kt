package com.borets.wedb.entity;

import com.borets.wedb.entity.activities.Activity;
import com.borets.wedb.entity.enums.ActivityType;
import com.borets.wedb.entity.enums.UnitCondition;
import com.borets.wedb.entity.system.System;
import com.borets.wedb.entity.units.Unit;
import com.haulmont.cuba.core.entity.StandardEntity;
import io.jmix.core.DeletePolicy;
import io.jmix.core.entity.annotation.OnDelete;
import io.jmix.core.metamodel.annotation.DependsOnProperties;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.*;
import java.util.Date;

@JmixEntity
@Table(name = "WEDB_ACTIVITY_LOG", indexes = {
        @Index(name = "IDX_WEDB_ACTIVITY_LOG_ACTIVITY", columnList = "ACTIVITY_ID"),
        @Index(name = "IDX_WEDB_ACTIVITY_LOG_INITIAL_ACTIVITY", columnList = "INITIAL_ACTIVITY_ID"),
        @Index(name = "IDX_WEDB_ACTIVITY_LOG_UNIT", columnList = "UNIT_ID"),
        @Index(name = "IDX_WEDB_ACTIVITY_LOG_WELL", columnList = "WELL_ID"),
        @Index(name = "IDX_WEDB_ACTIVITY_LOG_SYSTEM", columnList = "SYSTEM_ID")
})
@Entity(name = "wedb$ActivityLog")
public class ActivityLog extends StandardEntity {
    private static final long serialVersionUID = 2820139996397341501L;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(DeletePolicy.UNLINK)
    @JoinColumn(name = "ACTIVITY_ID")
    protected Activity activity;

    @Column(name = "ACTIVITY_DATE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date activityDate;

    @Column(name = "ACTIVITY_TYPE", length = 50)
    protected String activityType;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "INITIAL_ACTIVITY_ID")
    protected Activity initialActivity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "UNIT_ID")
    protected Unit unit;


    @Column(name = "UNIT_CONDITION", length = 50)
    protected String unitCondition;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "WELL_ID")
    protected Well well;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SYSTEM_ID")
    protected System system;

    public Date getActivityDate() {
        return activityDate;
    }

    public void setActivityDate(Date activityDate) {
        this.activityDate = activityDate;
    }

    public System getSystem() {
        return system;
    }

    public void setSystem(System system) {
        this.system = system;
    }


    public void setInitialActivity(Activity initialActivity) {
        this.initialActivity = initialActivity;
    }

    public Activity getInitialActivity() {
        return initialActivity;
    }


    public void setUnitCondition(UnitCondition unitCondition) {
        this.unitCondition = unitCondition == null ? null : unitCondition.getId();
    }

    public UnitCondition getUnitCondition() {
        return unitCondition == null ? null : UnitCondition.fromId(unitCondition);
    }


    public void setActivity(Activity activity) {
        this.activity = activity;
    }

    public Activity getActivity() {
        return activity;
    }


    public void setWell(Well well) {
        this.well = well;
    }

    public Well getWell() {
        return well;
    }


    public void setActivityType(ActivityType activityType) {
        this.activityType = activityType == null ? null : activityType.getId();
    }

    public ActivityType getActivityType() {
        return activityType == null ? null : ActivityType.fromId(activityType);
    }


    public void setUnit(Unit unit) {
        this.unit = unit;
    }

    public Unit getUnit() {
        return unit;
    }


    @DependsOnProperties({"activityType", "unit"})
    @InstanceName
    public String getInstanceName() {
        return String.format("%s (%s)", activityType, unit);
    }
}
