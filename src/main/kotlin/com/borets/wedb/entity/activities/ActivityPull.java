package com.borets.wedb.entity.activities;

import com.borets.wedb.constraints.CheckTrialUnitsVisualCheck;
import com.borets.wedb.entity.Employee;
import com.borets.wedb.entity.enums.ActivityPullReason;
import com.borets.wedb.entity.enums.ActivityType;
import io.jmix.core.metamodel.annotation.JmixEntity;
import io.jmix.core.validation.group.UiCrossFieldChecks;

import javax.persistence.*;
import java.util.Date;

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_ACTIVITY_PULL", indexes = {
        @Index(name = "IDX_WEDB_ACTIVITY_PULL_FS_TECHNICIAN", columnList = "FS_TECHNICIAN_ID")
})
@Entity(name = "wedb$ActivityPull")
@CheckTrialUnitsVisualCheck(groups = UiCrossFieldChecks.class)
public class ActivityPull extends Activity {
    private static final long serialVersionUID = -6927610320567392281L;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "SENSOR_STOP_DATE")
    protected Date sensorStopDate;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "FAILURE_DATE")
    protected Date failureDate;

    @Column(name = "PULL_REASON")
    protected Integer pullReason;

    @Lob
    @Column(name = "PULL_COMMENT")
    protected String pullComment;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FS_TECHNICIAN_ID")
    protected Employee fsTechnician;


    public Employee getFsTechnician() {
        return fsTechnician;
    }

    public void setFsTechnician(Employee fsTechnician) {
        this.fsTechnician = fsTechnician;
    }

    public ActivityPullReason getPullReason() {
        return pullReason == null ? null : ActivityPullReason.fromId(pullReason);
    }

    public void setPullReason(ActivityPullReason pullReason) {
        this.pullReason = pullReason == null ? null : pullReason.getId();
    }

    public void setSensorStopDate(Date sensorStopDate) {
        this.sensorStopDate = sensorStopDate;
    }

    public Date getSensorStopDate() {
        return sensorStopDate;
    }

    public void setFailureDate(Date failureDate) {
        this.failureDate = failureDate;
    }

    public Date getFailureDate() {
        return failureDate;
    }

    public void setPullComment(String pullComment) {
        this.pullComment = pullComment;
    }

    public String getPullComment() {
        return pullComment;
    }

    @Override
    protected ActivityType getActivityType() {
        return ActivityType.PULL;
    }

}