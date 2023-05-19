package com.borets.wedb.entity.activities;

import com.borets.wedb.entity.Employee;
import com.borets.wedb.entity.enums.ActivityFailureReason;
import com.borets.wedb.entity.enums.ActivityFailureType;
import com.borets.wedb.entity.enums.ActivityType;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.*;
import java.util.Date;

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_ACTIVITY_FAILURE", indexes = {
        @Index(name = "IDX_WEDB_ACTIVITY_FAILURE_FS_TECHNICIAN", columnList = "FS_TECHNICIAN_ID")
})
@Entity(name = "wedb$ActivityFailure")
public class ActivityFailure extends Activity {
    private static final long serialVersionUID = -6927610320567392281L;

    @Column(name = "TYPE_")
    protected Integer type = ActivityFailureType.FAILURE.getId();

    @Column(name = "REASON")
    protected Integer reason;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "SENSOR_STOP_DATE")
    protected Date sensorStopDate;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FS_TECHNICIAN_ID")
    protected Employee fsTechnician;

    @Column(name = "EHS_NUMBER")
    protected String ehsNumber;

    public ActivityFailureType getType() {
        return type == null ? null : ActivityFailureType.fromId(type);
    }

    public void setType(ActivityFailureType type) {
        this.type = type == null ? null : type.getId();
    }

    public String getEhsNumber() {
        return ehsNumber;
    }

    public void setEhsNumber(String ehsNumber) {
        this.ehsNumber = ehsNumber;
    }

    public void setReason(ActivityFailureReason reason) {
        this.reason = reason == null ? null : reason.getId();
    }

    public ActivityFailureReason getReason() {
        return reason == null ? null : ActivityFailureReason.fromId(reason);
    }

    public Employee getFsTechnician() {
        return fsTechnician;
    }

    public void setFsTechnician(Employee fsTechnician) {
        this.fsTechnician = fsTechnician;
    }

    public void setSensorStopDate(Date sensorStopDate) {
        this.sensorStopDate = sensorStopDate;
    }

    public Date getSensorStopDate() {
        return sensorStopDate;
    }

    @Override
    protected ActivityType getActivityType() {
        return ActivityType.FAILURE;
    }
}