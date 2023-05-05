package com.borets.wedb.web.screens.widgets.pullreasons;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.activities.Activity;
import com.borets.wedb.entity.enums.ActivityPullReason;
import com.borets.wedb.screenoptions.ActivityBrowseOptions;
import com.borets.wedb.service.WidgetDataService;
import com.borets.wedb.web.activities.activity.ActivityBrowse;
import com.haulmont.addon.dashboard.web.annotation.DashboardWidget;
import com.haulmont.addon.dashboard.web.annotation.WidgetParam;
import com.haulmont.charts.gui.amcharts.model.CreditsPosition;
import com.haulmont.charts.gui.amcharts.model.Legend;
import com.haulmont.charts.gui.amcharts.model.MarkerType;
import com.haulmont.charts.gui.components.charts.Chart;
import com.haulmont.charts.gui.components.charts.PieChart;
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
import java.util.stream.Collectors;

import static com.borets.wedb.web.screens.widgets.pullreasons.PullReasonWidget.CAPTION;

@DashboardWidget(name = CAPTION)
@UiController("wedb_PullReasonWidget")
@UiDescriptor("pull-reason-widget.xml")
public class PullReasonWidget extends ScreenFragment {
    public static final String CAPTION = "Pull Reasons";
    @Inject
    private WidgetDataService widgetDataService;
    @Inject
    private ScreenBuilders screenBuilders;

    @WidgetParam
    @WindowParam
    public List<CountryExt> countries;

    @Inject
    private PieChart pieChart;
    @Inject
    private DataManager dataManager;

    @Subscribe
    public void onInit(InitEvent event) {
        final List<Map<String, Object>> pullReasonsQty = widgetDataService.getPullReasonsQty(countries);

        final List<MapDataItem> mapDataItems = pullReasonsQty.stream()
                .map(MapDataItem::new)
                .collect(Collectors.toList());
        pieChart.setDataProvider(new ListDataProvider(mapDataItems));
        initChart();
    }

    @Subscribe("pieChart")
    public void onPieChartLegendItemClick(Chart.LegendItemClickEvent event) {
        final DataItem dataItem = event.getDataItemNN();
        showLookupScreen(dataItem);
    }

    @Subscribe("pieChart")
    public void onPieChartSliceClick(Chart.SliceClickEvent event) {
        final DataItem dataItem = event.getDataItemNN();
        showLookupScreen(dataItem);
    }

    private void showLookupScreen(DataItem dataItem) {
        final ActivityPullReason pullReason = (ActivityPullReason) dataItem.getValue("pullReasonEnum");
        final List<Activity> pulls = dataManager.load(Activity.class)
                .query("select e from wedb$ActivityPull e where e.pullReason = :pullReason")
                .view("activity-browse-view")
                .setParameters(ParamsMap.of("pullReason", pullReason))
                .list();
        screenBuilders.lookup(Activity.class, this)
                .withScreenClass(ActivityBrowse.class)
                .withOpenMode(OpenMode.DIALOG)
                .withOptions(new ActivityBrowseOptions()
                        .withLoadDelegate(activityLoadContext -> pulls))
                .show();
    }


    private void initChart() {
        pieChart.setTitleField("pullReason")
                .setValueField("qty")
                .setCreditsPosition(CreditsPosition.BOTTOM_RIGHT)
                .setLabelsEnabled(false)
                .setInnerRadius("60%")
                .setLegend(new Legend()
                        .setMarkerType(MarkerType.CIRCLE)
                        .setAutoMargins(false)
                        .setMarginLeft(5));
        pieChart.setWidthFull();
        pieChart.setHeightFull();
    }
}