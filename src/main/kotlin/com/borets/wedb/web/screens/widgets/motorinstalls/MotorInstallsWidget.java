package com.borets.wedb.web.screens.widgets.motorinstalls;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.service.ChartsDataService;
import com.haulmont.addon.dashboard.web.annotation.DashboardWidget;
import com.haulmont.addon.dashboard.web.annotation.WidgetParam;
import com.haulmont.charts.gui.components.charts.PieChart;
import com.haulmont.charts.gui.data.DataItem;
import com.haulmont.charts.gui.data.ListDataProvider;
import com.haulmont.charts.gui.data.MapDataItem;
import com.haulmont.cuba.gui.components.AbstractFrame;
import io.jmix.ui.WindowParam;

import javax.inject.Inject;
import java.util.*;

import static com.borets.wedb.web.screens.widgets.motorinstalls.MotorInstallsWidget.CAPTION;


@DashboardWidget(name = CAPTION)
public class MotorInstallsWidget extends AbstractFrame {
    public static final String CAPTION = "MotorInstalls";
    @Inject
    private PieChart motorQntyChart;
    @Inject
    private ChartsDataService chartsDataService;

    @WidgetParam
    @WindowParam
    public List<CountryExt> countries;

    @Override
    public void init(Map<String, Object> params) {
        super.init(params);

        final Map<DataItem, List<DataItem>> motorSeriesByPower = convertMap(chartsDataService.getMotorSizeQnty(countries));

        final Set<DataItem> seriesSet = motorSeriesByPower.keySet();
        final ListDataProvider initialDataProvider = new ListDataProvider(new ArrayList<>(seriesSet));

        motorQntyChart.setSequencedAnimation(false);
        motorQntyChart.setDataProvider(initialDataProvider);

        motorQntyChart.addSliceClickListener(event -> {
            final DataItem selectedSlice = event.getDataItem();
            if (!seriesSet.contains(selectedSlice))
                return;
            seriesSet.forEach(dataItem -> {
                if (dataItem == selectedSlice) {
                    final List<DataItem> selectedSliceDataItems = motorSeriesByPower.get(selectedSlice);
                    motorQntyChart.setDataProvider(new ListDataProvider(selectedSliceDataItems));
                }
            });
        });
        motorQntyChart.addRightClickListener(event -> {
            if (motorQntyChart.getDataProvider() != initialDataProvider)
                motorQntyChart.setDataProvider(initialDataProvider);
        });

    }

    private Map<DataItem, List<DataItem>> convertMap(Map<Map<String, Object>, List<Map<String, Object>>> mapListMap) {
        final HashMap<DataItem, List<DataItem>> dataItemListHashMap = new HashMap<>();
        mapListMap.forEach((map, maps) -> {
            final List<DataItem> list = new ArrayList<>();
            maps.forEach(mapFromList -> list.add(createDataItem(mapFromList)));
            dataItemListHashMap.put(createDataItem(map), list);
        });
        return dataItemListHashMap;
    }

    private DataItem createDataItem(Map<String, Object> map) {
        final MapDataItem mapDataItem = new MapDataItem();
        map.forEach(mapDataItem::add);
        return mapDataItem;
    }
}