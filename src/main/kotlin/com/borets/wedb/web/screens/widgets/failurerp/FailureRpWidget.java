package com.borets.wedb.web.screens.widgets.failurerp;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.activities.Activity;
import com.borets.wedb.screenoptions.ActivityBrowseOptions;
import com.borets.wedb.service.WidgetDataService;
import com.borets.wedb.web.activities.activity.ActivityBrowse;
import com.haulmont.cuba.core.global.DataManager;
import io.jmix.charts.component.Chart;
import io.jmix.charts.component.PieChart;
import io.jmix.charts.model.MarkerType;
import io.jmix.charts.model.legend.Legend;
import io.jmix.charts.model.settings.CreditsPosition;
import io.jmix.core.common.util.ParamsMap;
import io.jmix.dashboardsui.annotation.DashboardWidget;
import io.jmix.dashboardsui.annotation.WidgetParam;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.WindowParam;
import io.jmix.ui.data.DataItem;
import io.jmix.ui.data.impl.ListDataProvider;
import io.jmix.ui.data.impl.MapDataItem;
import io.jmix.ui.screen.*;

import javax.inject.Inject;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.borets.wedb.web.screens.widgets.failurerp.FailureRpWidget.CAPTION;

@DashboardWidget(name = CAPTION)
@UiController("wedb_FailureRpWidget")
@UiDescriptor("failure-rp-widget.xml")
public class FailureRpWidget extends ScreenFragment {
    public static final String CAPTION = "Failure Responsible Party";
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
        final List<Map<String, Object>> wellTypesQty = widgetDataService.getResponsibleParty(countries);

        final List<MapDataItem> mapDataItems = wellTypesQty.stream()
                .map(MapDataItem::new)
                .collect(Collectors.toList());
        pieChart.setDataProvider(new ListDataProvider(mapDataItems));
        initChart();
    }

    @Subscribe("pieChart")
    public void onPieChartSliceClick(Chart.SliceClickEvent event) {
        final DataItem dataItem = event.getDataItemNN();
        final int party = (int) dataItem.getValue("party");
        final List<Activity> activities = dataManager.load(Activity.class)
                .query("select e from wedb$ActivityDIFA e where e.responsibleParty = :party")
                .setParameters(ParamsMap.of("party", party))
                .view("activity-browse-view")
                .list();
        screenBuilders.lookup(Activity.class, this)
                .withScreenClass(ActivityBrowse.class)
                .withOpenMode(OpenMode.DIALOG)
                .withOptions(new ActivityBrowseOptions()
                        .withLoadDelegate(activityLoadContext -> activities))
                .show();
    }


    private void initChart() {
        pieChart.setTitleField("partyName")
                .setValueField("qty")
                .setCreditsPosition(CreditsPosition.BOTTOM_RIGHT)
                .setLabelsEnabled(false)
//                .setInnerRadius("60%")
                .setLegend(new Legend()
                        .setMarkerType(MarkerType.CIRCLE)
                        .setAutoMargins(false)
                        .setMarginLeft(25));
        pieChart.setWidthFull();
        pieChart.setHeightFull();
    }
}