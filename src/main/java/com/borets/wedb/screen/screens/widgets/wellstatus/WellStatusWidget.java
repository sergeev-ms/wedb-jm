package com.borets.wedb.screen.screens.widgets.wellstatus;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.service.WidgetDataService;
import com.haulmont.cuba.gui.components.AbstractFrame;
import io.jmix.charts.component.PieChart;
import io.jmix.charts.model.MarkerType;
import io.jmix.charts.model.legend.Legend;
import io.jmix.charts.model.settings.CreditsPosition;
import io.jmix.dashboardsui.annotation.DashboardWidget;
import io.jmix.dashboardsui.annotation.WidgetParam;
import io.jmix.ui.WindowParam;
import io.jmix.ui.data.impl.ListDataProvider;
import io.jmix.ui.data.impl.MapDataItem;

import javax.inject.Inject;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.borets.wedb.screen.screens.widgets.wellstatus.WellStatusWidget.CAPTION;

@DashboardWidget(name = CAPTION)
public class WellStatusWidget extends AbstractFrame {
    public static final String CAPTION = "Well Status";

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

        final List<Map<String, Object>> wellStatusQty = widgetDataService.getWellStatusQty(countries);

        final List<MapDataItem> mapDataItems = wellStatusQty.stream()
                .map(MapDataItem::new)
                .collect(Collectors.toList());
        pieChart.setDataProvider(new ListDataProvider(mapDataItems));
        initChart();
    }

    private void initChart() {
        pieChart.setTitleField("wellStatus")
                .setValueField("qty")
                .setCreditsPosition(CreditsPosition.BOTTOM_RIGHT)
                .setLabelsEnabled(false)
                .setInnerRadius("60%")
                .setLegend(new Legend()
                        .setMarkerType(MarkerType.CIRCLE)
                        .setAutoMargins(false)
                        .setMarginLeft(5));
        pieChart.setWidthFull();
        pieChart.setHeightFull();
    }
}