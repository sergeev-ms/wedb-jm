package com.borets.wedb.entity.activities;

import com.borets.wedb.entity.enums.ActivityType;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_ACTIVITY_TESTING")
@Entity(name = "wedb$ActivityTesting")
public class ActivityTesting extends Activity {
    private static final long serialVersionUID = -7683957456632893004L;

    @Override
    protected ActivityType getActivityType() {
        return ActivityType.TESTING;
    }

}