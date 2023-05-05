package com.borets.wedb.entity.activities;

import com.borets.wedb.entity.enums.ActivityType;
import com.borets.wedb.entity.enums.WellRemovalReason;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_ACTIVITY_OUT")
@Entity(name = "wedb_ActivityOut")
public class ActivityOut extends Activity {
    private static final long serialVersionUID = 9174047711896873844L;

    @Column(name = "REASON")
    protected Integer reason;

    public WellRemovalReason getReason() {
        return reason == null ? null : WellRemovalReason.fromId(reason);
    }

    public void setReason(WellRemovalReason reason) {
        this.reason = reason == null ? null : reason.getId();
    }

    @Override
    protected ActivityType getActivityType() {
        return ActivityType.OUT;
    }

}