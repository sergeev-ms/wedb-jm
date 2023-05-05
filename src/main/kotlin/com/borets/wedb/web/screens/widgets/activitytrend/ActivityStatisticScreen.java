package com.borets.wedb.web.screens.widgets.activitytrend;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.screenoptions.WidgetScreenOption;
import com.borets.wedb.service.ReportHelperService;
import com.borets.wedb.service.WidgetDataService;
import com.haulmont.charts.gui.amcharts.model.*;
import com.haulmont.charts.gui.components.charts.SerialChart;
import com.haulmont.charts.gui.data.ListDataProvider;
import com.haulmont.charts.gui.data.MapDataItem;
import io.jmix.ui.screen.DialogMode;
import io.jmix.ui.screen.Screen;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@DialogMode(resizable = true, width = "1024", height = "768")
@UiController("wedb_ActivityStatisticScreen")
@UiDescriptor("activity-statistic-screen.xml")
public class ActivityStatisticScreen extends Screen {
    @Inject
    private WidgetDataService widgetDataService;

    @Inject
    private SerialChart activityTrendChart;

    private int windowSize = 36;
    private List<CountryExt> countries;
    @Inject
    private ReportHelperService reportHelperService;


    @Subscribe
    public void onInit(InitEvent event) {

        if (event.getOptions() instanceof WidgetScreenOption) {
            final WidgetScreenOption options = (WidgetScreenOption) event.getOptions();
            this.countries = options.getCountries();
            if (options.getWindowSize() != null)
                this.windowSize = options.getWindowSize();
        }

        final List<Map<String, Object>> installStatistic = widgetDataService.getInstallStatistic(this.countries, this.windowSize);

        installStatistic.stream()
                .map(stringObjectMap -> stringObjectMap.get("countryName"))
                .distinct()
                .filter(Objects::nonNull)
                .map(Object::toString)
                .forEach(countryName ->
                        activityTrendChart.addGraphs(new Graph()
                                .setId(countryName)
                                .setTitle(countryName)
                                .setType(GraphType.LINE)
                                .setLineThickness(2)
                                .setValueField(countryName)
                                .setFillAlphas(0.1)));

        final List<Map<String, Object>> pivot = reportHelperService.pivotReportData(installStatistic, "month", "countryName", "qty", ReportHelperService.AggregationMode.SUM);


        final ListDataProvider dataProvider = new ListDataProvider(pivot.stream()
                .map(MapDataItem::new)
                .collect(Collectors.toList()));

        final Double total = pivot.stream()
                .reduce((stringObjectMap, stringObjectMap2) -> stringObjectMap2)
                .map(stringObjectMap -> ((double) stringObjectMap.getOrDefault("null", 0)))
                .orElse(0d);

        initChart(dataProvider, total);
    }

    private void initChart(ListDataProvider dataProvider, Double indicator) {
        activityTrendChart.setDataProvider(dataProvider);

        activityTrendChart.setCategoryField("month");
        activityTrendChart.setCategoryAxis(
                new CategoryAxis()
                        .setGridAlpha(0d)
                        .setParseDates(true)
                        .setAxisAlpha(0.8d));

        activityTrendChart.setValueAxes(Collections.singletonList(
                new ValueAxis()
                        .setAxisAlpha(0d)
                        .setLabelsEnabled(false)
                        .setGridAlpha(0d)
                        .setStackType(StackType.REGULAR)));

        activityTrendChart.setLegend(
                new Legend()
                        .setPosition(LegendPosition.BOTTOM)
                        .setUseGraphSettings(true));

        activityTrendChart.setExport(new Export());

        activityTrendChart.addLabels(
                new Label()
                        .setBold(false)
                        .setSize(35)
                        .setText(String.valueOf(indicator.intValue()))
                        .setX("10")
                        .setY("0")
                        .setId("yellow-thin"));

        activityTrendChart.setChartCursor(new Cursor());

    }
}