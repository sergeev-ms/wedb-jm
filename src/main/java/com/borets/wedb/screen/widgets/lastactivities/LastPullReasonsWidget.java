package com.borets.wedb.screen.widgets.lastactivities;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.activities.ActivityPull;
import com.borets.wedb.entity.enums.ActivityStatus;
import io.jmix.dashboardsui.annotation.DashboardWidget;
import io.jmix.dashboardsui.annotation.WidgetParam;
import io.jmix.ui.WindowParam;
import io.jmix.ui.model.CollectionLoader;
import io.jmix.ui.screen.ScreenFragment;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

import static com.borets.wedb.screen.widgets.lastactivities.LastPullReasonsWidget.CAPTION;

@DashboardWidget(name = CAPTION)
@UiController("wedb_LastPullReasonsWiget")
@UiDescriptor("last-pull-reasons-widget.xml")
public class LastPullReasonsWidget extends ScreenFragment {
    public static final String CAPTION = "LastPullReasons";

    @WidgetParam
    @WindowParam
    public List<CountryExt> countries;

    @Autowired
    private CollectionLoader<ActivityPull> pullsDl;

    @Subscribe
    public void onAfterInit(AfterInitEvent event) {
        pullsDl.setParameter("countries", countries);
        pullsDl.setParameter("state", ActivityStatus.APPROVED);
        pullsDl.load();
    }
}