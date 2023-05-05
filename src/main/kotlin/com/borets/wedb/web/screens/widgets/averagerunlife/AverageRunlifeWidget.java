package com.borets.wedb.web.screens.widgets.averagerunlife;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.service.ChartsDataService;
import com.haulmont.addon.dashboard.web.annotation.DashboardWidget;
import com.haulmont.addon.dashboard.web.annotation.WidgetParam;
import com.haulmont.charts.gui.components.charts.SerialChart;
import com.haulmont.charts.gui.data.DataItem;
import com.haulmont.charts.gui.data.ListDataProvider;
import com.haulmont.charts.gui.data.MapDataItem;
import com.haulmont.cuba.gui.components.AbstractFrame;
import io.jmix.ui.WindowParam;

import javax.inject.Inject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.borets.wedb.web.screens.widgets.averagerunlife.AverageRunlifeWidget.CAPTION;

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