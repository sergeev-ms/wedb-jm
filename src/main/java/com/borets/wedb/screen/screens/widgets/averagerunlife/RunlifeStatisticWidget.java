package com.borets.wedb.screen.screens.widgets.averagerunlife;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.service.RunlifeService;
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

import javax.inject.Inject;
import java.util.*;
import java.util.stream.Collectors;

@DashboardWidget(name = RunlifeStatisticWidget.CAPTION)
@UiController("wedb_RunlifeStatisticWidget")
@UiDescriptor("runlife-statistic-widget.xml")
public class RunlifeStatisticWidget extends ScreenFragment {
    public static final String CAPTION = "Runlife Statistic";
    @Inject
    private RunlifeService runlifeService;
    @Inject
    private SerialChart runlifeStatisticChart;

    @WidgetParam
    @WindowParam
    public int period = 12;

    @WidgetParam
    @WindowParam
    public List<CountryExt> countries;

    private String categoryFieldName = RunlifeService.groupProperty;

    @Subscribe
    public void onInit(InitEvent event) {
        final List<Map<String, Object>> statistic = runlifeService.getAverageRunlifeStatistic(countries, period);

        statistic.stream()
                .limit(1)
                .flatMap(stringObjectMap -> stringObjectMap.keySet().stream())
                .filter(s -> !s.equals(categoryFieldName))
                .map(this::getGraph)
                .forEach(graph -> runlifeStatisticChart.addGraphs(graph));

        final List<MapDataItem> mapDataItems = statistic.stream().map(MapDataItem::new)
                .sorted(Comparator.comparing(mapDataItem -> ((Date) mapDataItem.getValue(categoryFieldName)))).collect(Collectors.toList());
        final ListDataProvider dataProvider = new ListDataProvider(mapDataItems);

        final Integer lastRL = mapDataItems.stream()
                .reduce((mapDataItem, mapDataItem2) -> mapDataItem2)
                .map(mapDataItem -> ((int) mapDataItem.getValue("All")))
                .orElse(0);

        initChart(dataProvider, lastRL);
    }

    private Graph getGraph(String id) {
        if ("All".equals(id))
            return new Graph()
                    .setId(id)
                    .setTitle(id)
                    .setType(GraphType.LINE)
                    .setLineThickness(2)
                    .setValueField(id);
        else
            return new Graph()
                    .setId(id)
                    .setTitle(id)
                    .setType(GraphType.COLUMN)
                    .setFillAlphas(0.9d)
                    .setValueField(id);
    }

    private void initChart(ListDataProvider provider, int indicator) {
        runlifeStatisticChart.setCategoryField(categoryFieldName);

        runlifeStatisticChart.setCategoryAxis(
                new CategoryAxis()
                        .setGridAlpha(0d)
                        .setAxisAlpha(0.8d)
                        .setParseDates(true)
                        .setEqualSpacing(true));


        runlifeStatisticChart.setValueAxes(Collections.singletonList(
                new ValueAxis()
                        .setAxisAlpha(0d)
                        .setLabelsEnabled(false)
                        .setGridAlpha(0d)));
        runlifeStatisticChart.setLegend(
                new Legend()
                        .setPosition(LegendPosition.BOTTOM)
                        .setUseGraphSettings(true));

        runlifeStatisticChart.setChartCursor(new Cursor());
        runlifeStatisticChart.setExport(new Export());

        runlifeStatisticChart.addLabels(
                new Label()
                        .setBold(false)
                        .setSize(35)
                        .setText(String.valueOf(indicator))
                        .setX("10")
                        .setY("0")
                        .setId("yellow-thin"));

        runlifeStatisticChart.setDataProvider(provider);
    }
}