package com.borets.wedb.entity.activities;

import com.borets.wedb.entity.enums.ActivityType;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_ACTIVITY_STOP")
@Entity(name = "wedb$ActivityStop")
public class ActivityStop extends Activity {
    private static final long serialVersionUID = -5835898979388094354L;

    @Override
    protected ActivityType getActivityType() {
        return ActivityType.STOP;
    }
}