package com.borets.wedb.web.screens.widgets.panels.stagesonwell;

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

import static com.borets.wedb.web.screens.widgets.panels.stagesonwell.StagesOnWellWidget.CAPTION;

@DashboardWidget(name = CAPTION)
@UiController("wedb_StagesOnWellWidget")
@UiDescriptor("stages-on-well-widget.xml")
public class StagesOnWellWidget extends ScreenFragment {
    public static final String CAPTION = "Panel. Stages on Well";
    @Inject
    private DataManager dataManager;
    @Inject
    private TimeSource timeSource;
    @Inject
    private DatatypeFormatter datatypeFormatter;


    @Inject
    private Label<String> caption;

    @Inject
    private Label<String> value;

    @WidgetParam
    @WindowParam
    public List<CountryExt> countries;

    @WidgetParam
    @WindowParam
    public String widgetCaption = "Stages per Pump (avg)";

    private Date today;
    private Date yearBefore;

    @Subscribe
    public void onAfterInit(AfterInitEvent event) {
        caption.setValue(widgetCaption);

        initDates();

        final Double avg = dataManager.loadValue("select avg(s.stageQnty) as val " +
                        "from wedb_System s " +
                        "where s.country.id in :countries and s.dateInstall between :startDate and :endDate ", Double.class)
                .parameter("countries", countries)
                .parameter("startDate", yearBefore)
                .parameter("endDate", today)
                .one();
        value.setValue(datatypeFormatter.formatDouble(avg));
    }

    private void initDates() {
        today = timeSource.currentTimestamp();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTime(today);
        calendar.add(Calendar.YEAR, -1);
        yearBefore = calendar.getTime();
    }
}