package com.borets.wedb.screen.screens.widgets.averagerunlife;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.service.ChartsDataService;
import com.haulmont.cuba.gui.components.AbstractFrame;
import io.jmix.charts.component.SerialChart;
import io.jmix.dashboardsui.annotation.DashboardWidget;
import io.jmix.dashboardsui.annotation.WidgetParam;
import io.jmix.ui.WindowParam;
import io.jmix.ui.data.DataItem;
import io.jmix.ui.data.impl.ListDataProvider;
import io.jmix.ui.data.impl.MapDataItem;

import javax.inject.Inject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.borets.wedb.screen.screens.widgets.averagerunlife.AverageRunlifeWidget.CAPTION;

@DashboardWidget(name = CAPTION)
public class AverageRunlifeWidget extends AbstractFrame {
    public static final String CAPTION = "AverageRunlife";
    @Inject
    private SerialChart runLifeChart;
    @Inject
    private ChartsDataService chartsDataService;

    @WidgetParam
    @WindowParam
    public List<CountryExt> countries = new ArrayList<>();

    @Override
    public void init(Map<String, Object> params) {
        super.init(params);
        final List<Map<String, Object>> mapList = chartsDataService.getRunLife(countries);
        List<DataItem> runLifeMdi = mapList.stream()
                .map(o -> new MapDataItem()
                        .add("country", o.get("countryName"))
                        .add("runLifeRunning", o.get("true"))
                        .add("runLifeFailed", o.get("false"))
                ).collect(Collectors.toList());
        runLifeChart.setDataProvider(new ListDataProvider(runLifeMdi));
    }
}