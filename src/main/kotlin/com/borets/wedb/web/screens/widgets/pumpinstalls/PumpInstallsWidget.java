package com.borets.wedb.web.screens.widgets.pumpinstalls;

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

import static com.borets.wedb.web.screens.widgets.pumpinstalls.PumpInstallsWidget.CAPTION;

@DashboardWidget(name = CAPTION)
public class PumpInstallsWidget extends AbstractFrame {
    public static final String CAPTION = "PumpInstalls";
    @Inject
    private ChartsDataService chartsDataService;
    @Inject
    private PieChart pumpQtyChart;

    @WidgetParam
    @WindowParam
    public List<CountryExt> countries;


    @Override
    public void init(Map<String, Object> params) {
        super.init(params);
        final Map<DataItem, List<DataItem>> pumpFlowratesBySeries = convertMap(chartsDataService.getPumpFlowratesBySeries(countries));
        final Set<DataItem> seriesSet = pumpFlowratesBySeries.keySet();

        final ListDataProvider initialDataProvider = new ListDataProvider(new ArrayList<>(seriesSet));
        pumpQtyChart.setDataProvider(initialDataProvider);
        pumpQtyChart.addSliceClickListener(event -> {
            final DataItem selectedSlice = event.getDataItem();
            if (!seriesSet.contains(selectedSlice))
                return;

            final ListDataProvider flowrates = new ListDataProvider(pumpFlowratesBySeries.get(selectedSlice));
            pumpQtyChart.setDataProvider(flowrates);
        });
        pumpQtyChart.addRightClickListener(event -> {
            if (pumpQtyChart.getDataProvider() != initialDataProvider)
                pumpQtyChart.setDataProvider(initialDataProvider);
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