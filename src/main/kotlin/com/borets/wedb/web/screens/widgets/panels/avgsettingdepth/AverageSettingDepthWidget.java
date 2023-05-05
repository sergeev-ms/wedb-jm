package com.borets.wedb.web.screens.widgets.panels.avgsettingdepth;

import com.borets.wedb.entity.CountryExt;
import com.haulmont.addon.dashboard.web.annotation.DashboardWidget;
import com.haulmont.addon.dashboard.web.annotation.WidgetParam;
import com.haulmont.cuba.core.global.DataManager;
import io.jmix.core.TimeSource;
import io.jmix.core.metamodel.datatype.DatatypeFormatter;
import io.jmix.ui.WindowParam;
import io.jmix.ui.component.Label;
import io.jmix.ui.screen.ScreenFragment;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import static com.borets.wedb.web.screens.widgets.panels.avgsettingdepth.AverageSettingDepthWidget.CAPTION;

@DashboardWidget(name = CAPTION)
@UiController("wedb_AverageSettingDepthWidget")
@UiDescriptor("average-setting-depth-widget.xml")
public class AverageSettingDepthWidget extends ScreenFragment {
    public static final String CAPTION = "Panel. Average SD";
    @Inject
    private DataManager dataManager;
    @Inject
    private TimeSource timeSource;
    @Inject
    private DatatypeFormatter datatypeFormatter;

    @Inject
    private Label<String> value;
    @Inject
    private Label<String> caption;

    @WidgetParam
    @WindowParam
    public List<CountryExt> countries;

    @WidgetParam
    @WindowParam
    public String widgetCaption = "Setting Depth (avg)";

    private Date today;
    private Date yearBefore;

    @Subscribe
    public void onAfterInit(AfterInitEvent event) {
        caption.setValue(widgetCaption);

        initDates();

        final Integer avg = dataManager.loadValue("select avg(a.settingDepth) as qty " +
                        "from wedb$ActivityInstall a " +
                        "where a.country.id in :countries " +
                        "and a.state = @enum(com.borets.wedb.entity.enums.ActivityStatus.APPROVED) " +
                        "and a.dateAct between :startDate and :endDate ", Integer.class)
                .parameter("countries", countries)
                .parameter("startDate", yearBefore)
                .parameter("endDate", today)
                .one();
        value.setValue(String.valueOf(datatypeFormatter.formatInteger(avg)));
    }

    private void initDates() {
        today = timeSource.currentTimestamp();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTime(today);
        calendar.add(Calendar.YEAR, -1);
        yearBefore = calendar.getTime();
    }
}