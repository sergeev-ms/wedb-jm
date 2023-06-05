package com.borets.wedb.screen.screens.widgets.wellstatus;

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
import io.jmix.charts.model.label.Label;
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

@DashboardWidget(name = WellStatusStatisticWidget.CAPTION)
@UiController("wedb_WellStatusStatistic")
@UiDescriptor("well-status-statistic-widget.xml")
public class WellStatusStatisticWidget extends ScreenFragment {
    public static final String CAPTION = "Well Status Statistic";
    @Inject
    private ReportHelperService reportHelperService;
    @Inject
    private WidgetDataService widgetDataService;

    @Inject
    private SerialChart wellStatusStatisticChart;

    @WidgetParam
    @WindowParam
    private int windowSize;

    @WidgetParam
    @WindowParam
    public List<CountryExt> countries;

    @Subscribe
    public void onAfterInit(AfterInitEvent event) {
        List<Map<String, Object>> statistic = widgetDataService.getWellStatusStatisticQty(countries, windowSize);

        statistic.stream()
                .map(stringObjectMap -> stringObjectMap.get("activityType").toString())
                .distinct()
                .map(this::getGraph)
                .forEach(graph -> wellStatusStatisticChart.addGraphs(graph));

        statistic = reportHelperService.pivotReportData(statistic, "date", "activityType", "qty", ReportHelperService.AggregationMode.SUM);

        final List<MapDataItem> mapDataItems = statistic.stream().map(MapDataItem::new).collect(Collectors.toList());
        final ListDataProvider dataProvider = new ListDataProvider(mapDataItems);

        final Integer lastTotalValue = statistic.stream()
                .reduce((stringObjectMap, stringObjectMap2) -> stringObjectMap2)
                .map(stringObjectMap -> ((Double) stringObjectMap.getOrDefault("Total", 0)).intValue())
                .orElse(0);

        initChart(dataProvider, lastTotalValue);
    }

    private Graph getGraph(String id) {
        if ("Total".equals(id))
            return new Graph()
                    .setId(id)
                    .setTitle(id)
                    .setType(GraphType.LINE)
                    .setValueField(id)
                    .setLineThickness(2)
                    .setLineAlpha(0.9d);
        else
            return new Graph()
                    .setId(id)
                    .setTitle(id)
                    .setType(GraphType.COLUMN)
                    .setFillAlphas(0.9d)
                    .setValueField(id);
    }

    private void initChart(ListDataProvider provider, Integer indicator) {
        wellStatusStatisticChart.setCategoryField("date");
        wellStatusStatisticChart.setCategoryAxis(
                new CategoryAxis()
                        .setGridAlpha(0d)
                        .setAxisAlpha(0.8d)
                        .setParseDates(true)
                        .setEqualSpacing(true));
        wellStatusStatisticChart.setValueAxes(Collections.singletonList(
                new ValueAxis()
                        .setAxisAlpha(0d)
                        .setLabelsEnabled(false)
                        .setGridAlpha(0d)
                        .setStackType(StackType.REGULAR)
        ));
        wellStatusStatisticChart.setLegend(
                new Legend()
                        .setPosition(LegendPosition.BOTTOM)
                        .setUseGraphSettings(true)
                        .setValueWidth(30)
                        .setMarkerSize(10)
        );
        wellStatusStatisticChart.setChartCursor(new Cursor());
        wellStatusStatisticChart.setExport(new Export());
        wellStatusStatisticChart.setDataProvider(provider);

        wellStatusStatisticChart.addLabels(new Label()
                .setBold(false)
                .setSize(35)
                .setText(String.valueOf(indicator))
                .setX("10")
                .setY("0")
                .setId("yellow-thin"));
    }
}