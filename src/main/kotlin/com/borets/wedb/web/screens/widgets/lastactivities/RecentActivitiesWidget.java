package com.borets.wedb.web.screens.widgets.lastactivities;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.activities.Activity;
import com.borets.wedb.entity.enums.ActivityStatus;
import com.haulmont.addon.dashboard.web.annotation.DashboardWidget;
import com.haulmont.addon.dashboard.web.annotation.WidgetParam;
import io.jmix.ui.WindowParam;
import io.jmix.ui.model.CollectionLoader;
import io.jmix.ui.screen.ScreenFragment;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;
import java.util.Arrays;
import java.util.List;

import static com.borets.wedb.web.screens.widgets.lastactivities.RecentActivitiesWidget.CAPTION;

@DashboardWidget(name = CAPTION)
@UiController("wedb_RecentActivitiesWidget")
@UiDescriptor("recent-activities-widget.xml")
public class RecentActivitiesWidget extends ScreenFragment {
    public static final String CAPTION = "Recent Activities";

    @WidgetParam
    @WindowParam
    public List<CountryExt> countries;

    @WidgetParam
    @WindowParam
    public Integer maxResults;

    @Inject
    private CollectionLoader<Activity> activitiesDl;

    @Subscribe
    public void onAfterInit(AfterInitEvent event) {
        activitiesDl.setMaxResults(maxResults);
        activitiesDl.setParameter("countries", countries);
        activitiesDl.setParameter("states", Arrays.asList(ActivityStatus.APPROVED, ActivityStatus.UNDER_FS_APPROVAL));
        activitiesDl.load();
    }


}