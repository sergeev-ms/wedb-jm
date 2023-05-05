package com.borets.wedb.web.screens.widgets.welltypes;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.Well;
import com.borets.wedb.entity.enums.WellClass;
import com.borets.wedb.service.WidgetDataService;
import com.borets.wedb.web.wells.well.WellBrowse;
import com.haulmont.addon.dashboard.web.annotation.DashboardWidget;
import com.haulmont.addon.dashboard.web.annotation.WidgetParam;
import com.haulmont.charts.gui.amcharts.model.CreditsPosition;
import com.haulmont.charts.gui.amcharts.model.Legend;
import com.haulmont.charts.gui.amcharts.model.MarkerType;
import com.haulmont.charts.gui.components.charts.Chart;
import com.haulmont.charts.gui.components.charts.PieChart;
import com.haulmont.charts.gui.data.DataItem;
import com.haulmont.charts.gui.data.ListDataProvider;
import com.haulmont.charts.gui.data.MapDataItem;
import com.haulmont.cuba.core.global.DataManager;
import io.jmix.core.common.util.ParamsMap;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.WindowParam;
import io.jmix.ui.screen.OpenMode;
import io.jmix.ui.screen.ScreenFragment;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.borets.wedb.web.screens.widgets.welltypes.WellTypeWidget.CAPTION;

@DashboardWidget(name = CAPTION)
@UiController("wedb_WellTypeWidget")
@UiDescriptor("well-type-widget.xml")
public class WellTypeWidget extends ScreenFragment {
    public static final String CAPTION = "Well Types";
    @Inject
    private DataManager dataManager;
    @Inject
    private ScreenBuilders screenBuilders;

    @Inject
    private WidgetDataService widgetDataService;

    @WidgetParam
    @WindowParam
    public List<CountryExt> countries;

    @Inject
    private PieChart pieChart;

    @Subscribe
    public void onInit(InitEvent event) {
        final List<Map<String, Object>> wellTypesQty = widgetDataService.getWellTypesQty(countries);

        final List<MapDataItem> mapDataItems = wellTypesQty.stream()
                .map(MapDataItem::new)
                .collect(Collectors.toList());
        pieChart.setDataProvider(new ListDataProvider(mapDataItems));
        initChart();
    }

    @Subscribe("pieChart")
    public void onPieChartSliceClick(Chart.SliceClickEvent event) {
        final DataItem dataItem = event.getDataItemNN();
        final WellClass wellClass = (WellClass) dataItem.getValue("wellClassEnum");
        final List<Well> wells = dataManager.load(Well.class)
                .query("select e from wedb$Well e where e.geologyFluid.wellClass = :wellClass")
                .setParameters(ParamsMap.of("wellClass", wellClass))
                .view("well-with-lookups")
                .list();
        final WellBrowse wellBrowse = screenBuilders.lookup(Well.class, this)
                .withScreenClass(WellBrowse.class)
                .withOpenMode(OpenMode.DIALOG)
                .build();
        wellBrowse.setWells(wells);
        wellBrowse.show();
    }


    private void initChart() {
        pieChart.setTitleField("wellClass")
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