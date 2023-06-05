package com.borets.wedb.screen.activities.commissioning;

import com.borets.wedb.entity.activities.ActivityCommissioning;
import com.borets.wedb.entity.enums.ActivityType;
import com.borets.wedb.screen.activities.activity.edit.ActivityEdit;
import io.jmix.ui.navigation.Route;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import java.util.Set;

@Route(value = "commissioning")
@UiController("wedb$ActivityCommissioning.edit")
@UiDescriptor("activity-commissioning-edit.xml")
@EditedEntityContainer("activityDc")
public class ActivityCommissioningEdit extends ActivityEdit<ActivityCommissioning> {
    @Override
    protected Set<ActivityType> getLookupTypeSet() {
        return Set.of(ActivityType.INSTALL);
    }
}