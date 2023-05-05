package com.borets.wedb.web.screens.widgets.wellcasings;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.service.WidgetDataService;
import com.haulmont.addon.dashboard.web.annotation.DashboardWidget;
import com.haulmont.addon.dashboard.web.annotation.WidgetParam;
import com.haulmont.charts.gui.amcharts.model.CreditsPosition;
import com.haulmont.charts.gui.amcharts.model.Legend;
import com.haulmont.charts.gui.amcharts.model.MarkerType;
import com.haulmont.charts.gui.components.charts.PieChart;
import com.haulmont.charts.gui.data.ListDataProvider;
import com.haulmont.charts.gui.data.MapDataItem;
import com.haulmont.cuba.gui.components.AbstractFrame;
import io.jmix.ui.WindowParam;

import javax.inject.Inject;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.borets.wedb.web.screens.widgets.wellcasings.WellCasingsWidget.CAPTION;


@DashboardWidget(name = CAPTION)
public class WellCasingsWidget extends AbstractFrame {
    public static final String CAPTION = "Well Casing Size";
    @Inject
    private WidgetDataService widgetDataService;

    @WidgetParam
    @WindowParam
    public List<CountryExt> countries;

    @Inject
    private PieChart pieChart;

    @Override
    public void init(Map<String, Object> params) {
        super.init(params);

        final List<Map<String, Object>> casingSizesQty = widgetDataService.getCasingSizesQty(countries);
        final List<MapDataItem> mapDataItems = casingSizesQty.stream()
                .map(MapDataItem::new)
                .collect(Collectors.toList());
        pieChart.setDataProvider(new ListDataProvider(mapDataItems));
        initChart();

    }

    private void initChart() {
        pieChart.setTitleField("casingSize")
                .setValueField("qty")
                .setCreditsPosition(CreditsPosition.BOTTOM_RIGHT)
                .setLabelsEnabled(false)
                .setInnerRadius("60%")
                .setLegend(new Legend()
                        .setMarkerType(MarkerType.CIRCLE)
                        .setAutoMargins(false)
                        .setMarginLeft(25));
        pieChart.setWidthFull();
        pieChart.setHeightFull();
    }
}