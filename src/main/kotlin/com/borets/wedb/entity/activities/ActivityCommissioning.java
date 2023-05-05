package com.borets.wedb.entity.activities;

import com.borets.wedb.entity.enums.ActivityType;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_ACTIVITY_COMMISSIONING")
@Entity(name = "wedb$ActivityCommissioning")
public class ActivityCommissioning extends Activity {
    private static final long serialVersionUID = -191811708607484968L;

    @Override
    protected ActivityType getActivityType() {
        return ActivityType.COMMISSIONING;
    }
}