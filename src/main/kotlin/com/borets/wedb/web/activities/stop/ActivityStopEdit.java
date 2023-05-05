package com.borets.wedb.web.activities.stop;

import com.borets.wedb.entity.activities.ActivityStop;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$ActivityStop.edit")
@UiDescriptor("activity-stop-edit.xml")
@EditedEntityContainer("activityStopDc")
@LoadDataBeforeShow
public class ActivityStopEdit extends StandardEditor<ActivityStop> {
}