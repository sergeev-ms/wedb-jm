package com.borets.wedb.web.screens.widgets.ffunit;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.activities.Activity;
import com.borets.wedb.screenoptions.ActivityBrowseOptions;
import com.borets.wedb.service.WidgetDataService;
import com.borets.wedb.web.activities.activity.ActivityBrowse;
import com.haulmont.addon.dashboard.web.annotation.DashboardWidget;
import com.haulmont.addon.dashboard.web.annotation.WidgetParam;
import com.haulmont.charts.gui.amcharts.model.BulletType;
import com.haulmont.charts.gui.amcharts.model.CreditsPosition;
import com.haulmont.charts.gui.amcharts.model.Graph;
import com.haulmont.charts.gui.components.charts.Chart;
import com.haulmont.charts.gui.components.charts.RadarChart;
import com.haulmont.charts.gui.data.DataItem;
import com.haulmont.charts.gui.data.ListDataProvider;
import com.haulmont.charts.gui.data.MapDataItem;
import com.haulmont.cuba.core.global.DataManager;
import io.jmix.core.common.util.ParamsMap;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.WindowParam;
import io.jmix.ui.screen.OpenMode;
import io.jmix.ui.screen.ScreenFragment;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

import static com.borets.wedb.web.screens.widgets.ffunit.FfUnitWidget.CAPTION;

@DashboardWidget(name = CAPTION)
@UiController("wedb_FfUnitWidget")
@UiDescriptor("ff-unit-widget.xml")
public class FfUnitWidget extends ScreenFragment {
    public static final String CAPTION = "First Failed Unit";
    @Inject
    private WidgetDataService widgetDataService;
    @Inject
    private ScreenBuilders screenBuilders;
    @Inject
    private DataManager dataManager;

    @WidgetParam
    @WindowParam
    public List<CountryExt> countries;

    @Inject
    private RadarChart radarChart;

    @Subscribe
    public void onInit(InitEvent event) {
        final List<Map<String, Object>> ffUnitQty = widgetDataService.getFirstFailedUnitsQty(countries);

        final List<MapDataItem> mapDataItems = ffUnitQty.stream()
                .map(MapDataItem::new)
                .collect(Collectors.toList());
        radarChart.setDataProvider(new ListDataProvider(mapDataItems));
        initChart();
    }

    @Subscribe("radarChart")
    public void onRadarChartGraphItemClick(Chart.GraphItemClickEvent event) {
        final DataItem dataItem = event.getDataItemNN();
        final UUID ffunitId = (UUID) dataItem.getValue("ffUnitId");
        final List<Activity> difas = dataManager.load(Activity.class)
                .query("select e from wedb$ActivityDIFA e where e.ffUnit.id = :ffUnitId")
                .view("activity-browse-view")
                .setParameters(ParamsMap.of("ffUnitId", ffunitId))
                .list();
        screenBuilders.lookup(Activity.class, this)
                .withScreenClass(ActivityBrowse.class)
                .withOpenMode(OpenMode.DIALOG)
                .withOptions(new ActivityBrowseOptions()
                        .withLoadDelegate(activityLoadContext -> difas))
                .show();
    }

    private void initChart() {
        radarChart
                .addGraphs(new Graph()
                        .setValueField("qty")
                        .setBullet(BulletType.ROUND)
                )
                .setCategoryField("ffUnit")
                .setCreditsPosition(CreditsPosition.BOTTOM_RIGHT);
        radarChart.setWidthFull();
        radarChart.setHeightFull();
    }
}