package com.borets.wedb.screen.screens.widgets.activitiesqty;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.service.ReportHelperService;
import com.borets.wedb.service.WidgetDataService;
import io.jmix.charts.component.SerialChart;
import io.jmix.charts.model.axis.CategoryAxis;
import io.jmix.charts.model.axis.StackType;
import io.jmix.charts.model.axis.ValueAxis;
import io.jmix.charts.model.cursor.Cursor;
import io.jmix.charts.model.export.Export;
import io.jmix.charts.model.graph.Graph;
import io.jmix.charts.model.graph.GraphType;
import io.jmix.charts.model.legend.Legend;
import io.jmix.charts.model.legend.LegendPosition;
import io.jmix.dashboardsui.annotation.DashboardWidget;
import io.jmix.dashboardsui.annotation.WidgetParam;
import io.jmix.ui.WindowParam;
import io.jmix.ui.data.impl.ListDataProvider;
import io.jmix.ui.data.impl.MapDataItem;
import io.jmix.ui.screen.ScreenFragment;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@DashboardWidget(name = ActivityQtyWidget.CAPTION)
@UiController("wedb_ActivityQtyWidget")
@UiDescriptor("activity-qty-widget.xml")
public class ActivityQtyWidget extends ScreenFragment {
    public static final String CAPTION = "Activities";
    @Inject
    private WidgetDataService widgetDataService;
    @Inject
    private ReportHelperService reportHelperService;

    @WidgetParam
    @WindowParam
    private int windowSize;

    @WidgetParam
    @WindowParam
    public List<CountryExt> countries;

    @Inject
    private SerialChart activitiesChart;

    @Subscribe
    public void onAfterInit(AfterInitEvent event) {
        List<Map<String, Object>> activitiesQty = widgetDataService.getActivitiesQty(countries, windowSize);

        activitiesQty.stream()
                .map(stringObjectMap -> stringObjectMap.get("type").toString())
                .distinct()
                .map(this::getGraph)
                .forEach(graph -> activitiesChart.addGraphs(graph));

        activitiesQty = reportHelperService.pivotReportData(activitiesQty, "month", "type", "qty",
                ReportHelperService.AggregationMode.AVG);

        final List<MapDataItem> mapDataItems = activitiesQty.stream().map(MapDataItem::new).collect(Collectors.toList());
        activitiesChart.setDataProvider(new ListDataProvider(mapDataItems));

        initChart();
    }

    private void initChart() {
        activitiesChart.setCategoryField("month");

        activitiesChart.setCategoryAxis(
                new CategoryAxis()
                        .setGridAlpha(0d)
                        .setAxisAlpha(0.8d)
                        .setParseDates(true)
                        .setEqualSpacing(true)
        );

        activitiesChart.setValueAxes(Collections.singletonList(
                new ValueAxis()
                        .setStackType(StackType.REGULAR)
                        .setAxisAlpha(0d)
                        .setLabelsEnabled(false)
                        .setGridAlpha(0d)));

        activitiesChart.setLegend(
                new Legend()
                        .setPosition(LegendPosition.BOTTOM)
                        .setUseGraphSettings(true)
                        .setValueWidth(30)
                        .setLabelWidth(70)
                        .setAutoMargins(false)
                        .setMarginLeft(5)
                        .setMarkerSize(10)
        );

        activitiesChart.setChartCursor(new Cursor());
        activitiesChart.setExport(new Export());
    }

    private Graph getGraph(String id) {
        return new Graph()
                .setId(id)
                .setTitle(id)
                .setType(GraphType.COLUMN)
                .setFillAlphas(0.9d)
                .setValueField(id);
    }

}