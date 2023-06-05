package com.borets.wedb.screen.screens.reports.runlife;

import com.borets.wedb.entity.system.System;
import com.borets.wedb.service.RunlifeService;
import io.jmix.charts.component.SerialChart;
import io.jmix.charts.model.Position;
import io.jmix.charts.model.axis.CategoryAxis;
import io.jmix.charts.model.axis.ValueAxis;
import io.jmix.charts.model.cursor.Cursor;
import io.jmix.charts.model.export.Export;
import io.jmix.charts.model.graph.Graph;
import io.jmix.charts.model.graph.GraphType;
import io.jmix.charts.model.legend.Legend;
import io.jmix.charts.model.legend.LegendPosition;
import io.jmix.core.Metadata;
import io.jmix.core.entity.KeyValueEntity;
import io.jmix.ui.data.DataProvider;
import io.jmix.ui.data.impl.ContainerDataProvider;
import io.jmix.ui.data.impl.ListDataProvider;
import io.jmix.ui.data.impl.MapDataItem;
import io.jmix.ui.model.CollectionChangeType;
import io.jmix.ui.model.CollectionContainer;
import io.jmix.ui.model.KeyValueCollectionContainer;
import io.jmix.ui.navigation.Route;
import io.jmix.ui.screen.*;

import javax.inject.Inject;
import java.util.*;
import java.util.stream.Collectors;

@Route("runlife-statistic")
@UiController("wedb_RunlifeReportScreen")
@UiDescriptor("runlife-report-screen.xml")
public class RunlifeReportScreen extends Screen {
    @Inject
    private RunlifeService runlifeService;
    @Inject
    private Metadata metadata;

    @Inject
    private CollectionContainer<System> systemsDc;
    @Inject
    private KeyValueCollectionContainer mtbfDc;

    @Inject
    private SerialChart runlifeChart;
    @Inject
    private SerialChart mtbfChart;

    private ListDataProvider rlDataProvider;

    private static final String CATEGORY_FIELD_NAME = RunlifeService.groupProperty;

    @Subscribe
    public void onAfterInit(AfterInitEvent event) {
        rlDataProvider = new ListDataProvider();

        initChart(runlifeChart, rlDataProvider, Position.LEFT);
        initRlGraphs();
        initChart(mtbfChart, new ContainerDataProvider(mtbfDc), Position.RIGHT);
        initMtbfGraph();
    }


    @Subscribe(id = "systemsDc", target = Target.DATA_CONTAINER)
    public void onSystemsDcCollectionChange(CollectionContainer.CollectionChangeEvent<System> event) {
        if (CollectionChangeType.REFRESH.equals(event.getChangeType())) {
            refreshRunlife();
            refreshMtbf();
        }
    }

    private void refreshMtbf() {
        mtbfDc.getMutableItems().clear();
        final List<Map<String, Object>> statistic = runlifeService.getMtbfStatisticWithSystems(systemsDc.getItems(), 12, 12);
        statistic.stream()
                .sorted(Comparator.comparing(stringObjectMap -> ((Date) stringObjectMap.get(CATEGORY_FIELD_NAME))))
                .map(stringObjectMap -> {
                    final KeyValueEntity kvEntity = metadata.create(KeyValueEntity.class);
                    kvEntity.setValue(CATEGORY_FIELD_NAME,
                            stringObjectMap.get(CATEGORY_FIELD_NAME));
                    kvEntity.setValue(RunlifeService.valueProperty,
                            stringObjectMap.get(RunlifeService.valueProperty));
                    return kvEntity;
                })
                .forEach(keyValueEntity -> mtbfDc.getMutableItems().add(keyValueEntity));

    }

    private void refreshRunlife() {
        final List<Map<String, Object>> statistic = runlifeService.getAverageRunlifeStatisticWithSystems(12, systemsDc.getItems());
        final List<MapDataItem> mapDataItems = statistic.stream()
                .map(MapDataItem::new)
                .sorted(Comparator.comparing(mapDataItem -> ((Date) mapDataItem.getValue(CATEGORY_FIELD_NAME))))
                .collect(Collectors.toList());

        rlDataProvider.removeAll();
        rlDataProvider.addItems(mapDataItems);
    }

    private void initChart(SerialChart chart, DataProvider provider, Position valueAxisPosition) {
        chart.setCategoryField(CATEGORY_FIELD_NAME);

        chart.setCategoryAxis(
                new CategoryAxis()
                        .setGridAlpha(0d)
                        .setAxisAlpha(0.8d)
                        .setParseDates(true)
                        .setEqualSpacing(true));


        chart.setValueAxes(Collections.singletonList(
                new ValueAxis()
                        .setAxisAlpha(0.5d)
                        .setPosition(valueAxisPosition)
                        .setLabelsEnabled(true)
                        .setGridAlpha(0d)));
        chart.setLegend(
                new Legend()
                        .setPosition(LegendPosition.BOTTOM)
                        .setUseGraphSettings(true));

        chart.setChartCursor(new Cursor());
        chart.setExport(new Export());

        chart.setDataProvider(provider);
    }

    private void initRlGraphs() {
        runlifeChart.addGraphs(getLineGraph("All", "All"), getGraph("Running"), getGraph("Failed"));
    }

    private void initMtbfGraph() {
        mtbfChart.addGraphs(getLineGraph("MTBF", "value"));
    }

    private Graph getLineGraph(String id, String field) {
        return new Graph()
                .setId(id)
                .setTitle(id)
                .setType(GraphType.LINE)
                .setLineThickness(2)
                .setValueField(field);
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