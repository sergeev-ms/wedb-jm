package com.borets.wedb.web.screens.widgets.wellstock;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.service.ReportHelperService;
import com.borets.wedb.service.WidgetDataService;
import com.haulmont.cuba.core.global.DataManager;
import io.jmix.charts.component.SerialChart;
import io.jmix.charts.model.axis.CategoryAxis;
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
import org.perf4j.StopWatch;
import org.perf4j.slf4j.Slf4JStopWatch;
import org.slf4j.Logger;

import javax.inject.Inject;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

import static com.borets.wedb.web.screens.widgets.wellstock.WellStockWidget.CAPTION;

@DashboardWidget(name = CAPTION)
@UiController("wedb_WellStockWidget")
@UiDescriptor("well-stock-widget.xml")
public class WellStockWidget extends ScreenFragment {
    public static final String CAPTION = "Well Stock";
    @Inject
    private Logger log;
    @Inject
    private DataManager dataManager;
    @Inject
    private ReportHelperService reportHelperService;
    @Inject
    private WidgetDataService widgetDataService;

    @Inject
    private SerialChart wellStockChart;

    @WidgetParam
    @WindowParam
    public List<CountryExt> countries;

    @WidgetParam
    @WindowParam
    public int windowSize;

    @Subscribe
    public void onInit(InitEvent event) {
        StopWatch sw = new Slf4JStopWatch(log);
        sw.start();
        final List<Map<String, Object>> runningQtyList = widgetDataService.getFirstWellInstallRunningQty(countries, windowSize);

        runningQtyList.stream()
                .filter(stringObjectMap -> stringObjectMap.get("countryId") != null)
                .map(stringObjectMap -> UUID.fromString((String) stringObjectMap.get("countryId")))
                .distinct()
                .map(uuid -> dataManager.load(CountryExt.class).id(uuid).one())
                .map(country -> new Graph()
                        .setId(country.getName())
                        .setTitle(country.getName())
                        .setType(GraphType.LINE)
                        .setLineThickness(2)
                        .setValueField(country.getId().toString().toUpperCase()))
                .forEach(graph -> wellStockChart.addGraphs(graph));

        final List<Map<String, Object>> dataItems =
                reportHelperService.pivotReportData(runningQtyList, "date", "countryId", "qty", ReportHelperService.AggregationMode.SUM);


        final List<MapDataItem> collect = dataItems.stream()
                .map(MapDataItem::new).collect(Collectors.toList());
        final ListDataProvider dataProvider = new ListDataProvider();
        dataProvider.addItems(collect);

        final Integer total = dataItems.stream()
                .reduce((stringObjectMap, stringObjectMap2) -> stringObjectMap2)
                .map(stringObjectMap -> ((Double) stringObjectMap.getOrDefault("null", 0)).intValue())
                .orElse(0);

        sw.stop("data is ready");

        initChart(dataProvider, total);
    }

    private void initChart(ListDataProvider dataProvider, int indicator) {
        wellStockChart.setDataProvider(dataProvider);

        wellStockChart.setCategoryField("date");
        wellStockChart.setCategoryAxis(
                new CategoryAxis()
                        .setGridAlpha(0d)
                        .setParseDates(true)
                        .setAxisAlpha(0.8d));

        wellStockChart.setValueAxes(Collections.singletonList(
                new ValueAxis()
                        .setAxisAlpha(0d)
                        .setLabelsEnabled(false)
                        .setGridAlpha(0d)));

        wellStockChart.setLegend(
                new Legend()
                        .setPosition(LegendPosition.BOTTOM)
                        .setUseGraphSettings(true)
                        .setMarkerSize(10)
                        .setValueWidth(30)
        );

        wellStockChart.setExport(new Export());

        wellStockChart.addLabels(
                new Label()
                        .setBold(false)
                        .setSize(35)
                        .setText(String.valueOf(indicator))
                        .setX("10")
                        .setY("0")
                        .setId("yellow-thin"));

        wellStockChart.setChartCursor(new Cursor());

    }
}