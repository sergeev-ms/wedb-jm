package com.borets.wedb.web.screens.widgets.panels.activitytrend;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.screenoptions.WidgetScreenOption;
import com.borets.wedb.service.WidgetDataService;
import com.borets.wedb.web.screens.widgets.activitytrend.ActivityStatisticScreen;
import com.haulmont.addon.dashboard.web.annotation.DashboardWidget;
import com.haulmont.addon.dashboard.web.annotation.WidgetParam;
import io.jmix.core.TimeSource;
import io.jmix.core.metamodel.datatype.DatatypeFormatter;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.WindowParam;
import io.jmix.ui.component.Label;
import io.jmix.ui.component.LayoutClickNotifier;
import io.jmix.ui.icon.Icons;
import io.jmix.ui.icon.JmixIcon;
import io.jmix.ui.screen.OpenMode;
import io.jmix.ui.screen.ScreenFragment;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;
import java.util.Calendar;
import java.util.List;
import java.util.Objects;

import static com.borets.wedb.web.screens.widgets.panels.activitytrend.ActivityTrendWidget.NAME;

@DashboardWidget(name = NAME)
@UiController("wedb_ActivityTrendWidget")
@UiDescriptor("activity-trend-widget.xml")
public class ActivityTrendWidget extends ScreenFragment {
    static final String NAME = "Panel. Activity Trend";
    static final String CAPTION = "Activity Trend";
    @Inject
    private WidgetDataService widgetDataService;
    @Inject
    private DatatypeFormatter datatypeFormatter;

    @WidgetParam
    @WindowParam
    public List<CountryExt> countries;

    @WidgetParam
    @WindowParam
    public String widgetCaption;

    @WidgetParam
    @WindowParam
    public Integer window;

    @WidgetParam
    @WindowParam
    public Integer prevMonths = 0;

    @WidgetParam
    @WindowParam
    public Integer windowSizeForGraph;

    @Inject
    private Label<String> value;
    @Inject
    private Label<String> caption;
    @Inject
    private Icons icons;
    @Inject
    private Label<String> icon;
    @Inject
    private TimeSource timeSource;
    @Inject
    private ScreenBuilders screenBuilders;

    @Subscribe
    private void onAfterInit(AfterInitEvent event) {
        caption.setValue(Objects.isNull(widgetCaption) ? CAPTION : widgetCaption);
        final Integer installQty = widgetDataService.getInstallQty(countries, timeSource.currentTimestamp(), window);
        value.setValue(datatypeFormatter.formatInteger(installQty));

        final Calendar calendar = Calendar.getInstance();
        calendar.setTime(timeSource.currentTimestamp());
        calendar.add(Calendar.MONTH, -prevMonths);

        final Integer prevInstallQty = widgetDataService.getInstallQty(countries, calendar.getTime(), window);

        if (installQty.compareTo(prevInstallQty) > 0) {
            icon.setIcon(icons.get(JmixIcon.LONG_ARROW_UP));
            icon.addStyleName("greenColor");
        } else if (installQty.compareTo(prevInstallQty) == 0) {
            icon.setIcon(icons.get(JmixIcon.MINUS));
        } else {
            icon.setIcon(JmixIcon.LONG_ARROW_DOWN.source());
            icon.addStyleName("redColor");
        }
        icon.setDescription("Previous value: " + datatypeFormatter.formatInteger(prevInstallQty));
    }

    @Subscribe("wrapper")
    public void onWrapperLayoutClick(LayoutClickNotifier.LayoutClickEvent event) {
        screenBuilders.screen(this)
                .withScreenClass(ActivityStatisticScreen.class)
                .withOpenMode(OpenMode.DIALOG)
                .withOptions(new WidgetScreenOption(countries, windowSizeForGraph))
                .show();
    }
}