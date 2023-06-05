package com.borets.wedb.screen.screens.widgets.mtbf;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.service.ReportHelperService;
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

@DashboardWidget(name = MtbfStatisticWidget.CAPTION)
@UiController("wedb_MtbfStatisticWidget")
@UiDescriptor("mtbf-statistic-widget.xml")
public class MtbfStatisticWidget extends ScreenFragment {
    public static final String CAPTION = "MTBF Statistic";
    @Inject
    private ReportHelperService reportHelperService;
    @Inject
    private SerialChart mtbfStatisticChart;

    @WidgetParam
    @WindowParam
    public int windowSize;

    @WidgetParam
    @WindowParam
    public int period;

    @WidgetParam
    @WindowParam
    public List<CountryExt> countries;
    @Inject
    private RunlifeService runlifeService;

    @Subscribe
    public void onInit(InitEvent event) {

        final List<Map<String, Object>> statistic = runlifeService.getMtbfRollingYearStatistic(countries, windowSize, period);
        statistic.stream()
                .flatMap(stringObjectMap -> stringObjectMap.keySet().stream())
                .distinct()
                .filter(s -> !s.equals(RunlifeService.groupProperty))
                .map(countryName -> new Graph()
                        .setId(countryName)
                        .setTitle(countryName)
                        .setType(GraphType.LINE)
                        .setLineThickness(2)
                        .setValueField(countryName))
                .forEach(graph -> mtbfStatisticChart.addGraphs(graph));
        final List<Map<String, Object>> sorted = statistic.stream()
                .sorted(Comparator.comparing(o -> ((Date) o.get(RunlifeService.groupProperty))))
                .collect(Collectors.toList());
        final List<MapDataItem> mapDataItems = sorted.stream().map(MapDataItem::new).collect(Collectors.toList());
        final ListDataProvider dataProvider = new ListDataProvider(mapDataItems);

        final Map<String, Object> lastMtbfAverageMap = sorted.stream().reduce((stringObjectMap, stringObjectMap2) -> stringObjectMap2).orElse(null);
        double lastMtbfAverage = 0d;
        if (lastMtbfAverageMap != null) {
            lastMtbfAverageMap.remove(RunlifeService.groupProperty);
            lastMtbfAverage = lastMtbfAverageMap.values().stream()
                    .filter(Objects::nonNull)
                    .mapToInt(o -> (int) o)
                    .average()
                    .orElse(0);
        }

        initChart(dataProvider, lastMtbfAverage);
    }

    private void initChart(ListDataProvider provider, Double lastMtbfAverage) {
        mtbfStatisticChart.setCategoryField(RunlifeService.groupProperty);
        mtbfStatisticChart.setCategoryAxis(new CategoryAxis()
                .setGridAlpha(0d)
                .setAxisAlpha(0.8d)
                .setParseDates(true)
        );

        mtbfStatisticChart.setValueAxes(Collections.singletonList(new ValueAxis()
                .setAxisAlpha(0d)
                .setLabelsEnabled(false)
                .setGridAlpha(0d)));

        mtbfStatisticChart.setLegend(new Legend()
                .setPosition(LegendPosition.BOTTOM)
                .setUseGraphSettings(true)
        );

        mtbfStatisticChart.setChartCursor(new Cursor());
        mtbfStatisticChart.setExport(new Export());

        mtbfStatisticChart.addLabels(new Label()
                .setBold(false)
                .setSize(35)
                .setText(String.valueOf(lastMtbfAverage.intValue()))
                .setX("10")
                .setY("0")
                .setId("yellow-thin"));

        mtbfStatisticChart.setDataProvider(provider);
    }
}