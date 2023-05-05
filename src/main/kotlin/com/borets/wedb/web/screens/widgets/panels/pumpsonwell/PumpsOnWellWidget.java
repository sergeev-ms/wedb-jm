package com.borets.wedb.web.screens.widgets.panels.pumpsonwell;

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
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import static com.borets.wedb.web.screens.widgets.panels.pumpsonwell.PumpsOnWellWidget.CAPTION;

@DashboardWidget(name = CAPTION)
@UiController("wedb_PumpsOnWellWidget")
@UiDescriptor("pumps-on-well-widget.xml")
public class PumpsOnWellWidget extends ScreenFragment {
    public static final String CAPTION = "Panel. Pumps on Well";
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
    public String widgetCaption = "Pumps per Well (avg)";

    private Date today;
    private Date yearBefore;

    @Subscribe
    public void onAfterInit(AfterInitEvent event) {
        caption.setValue(widgetCaption);

        initDates();

        final Double avg = dataManager.loadValue("select count(p) as qty " +
                        "from wedb$UnitPump p join p.systemUnits su " +
                        "where su.system.dateInstall between :startDate and :endDate " +
                        "and p.country.id in :countries " +
                        "group by su.system", Double.class)
                .parameter("countries", countries)
                .parameter("startDate", yearBefore)
                .parameter("endDate", today)
                .list()
                .stream().collect(Collectors.averagingDouble(Double::doubleValue));
        final NumberFormat format = new DecimalFormat("0.0");
        value.setValue(format.format(avg));
    }

    private void initDates() {
        today = timeSource.currentTimestamp();
        final Calendar calendar = Calendar.getInstance();
        calendar.setTime(today);
        calendar.add(Calendar.YEAR, -1);
        yearBefore = calendar.getTime();
    }
}