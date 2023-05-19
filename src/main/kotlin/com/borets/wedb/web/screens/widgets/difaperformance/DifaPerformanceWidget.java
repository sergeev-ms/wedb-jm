package com.borets.wedb.web.screens.widgets.difaperformance;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.service.WidgetDataService;
import io.jmix.charts.component.AngularGaugeChart;
import io.jmix.charts.model.Align;
import io.jmix.charts.model.Color;
import io.jmix.charts.model.GaugeAxis;
import io.jmix.charts.model.GaugeBand;
import io.jmix.charts.model.label.Label;
import io.jmix.charts.model.settings.CreditsPosition;
import io.jmix.dashboardsui.annotation.DashboardWidget;
import io.jmix.dashboardsui.annotation.WidgetParam;
import io.jmix.ui.WindowParam;
import io.jmix.ui.data.impl.MapDataItem;
import io.jmix.ui.screen.ScreenFragment;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;
import java.util.*;
import java.util.stream.Collectors;

import static com.borets.wedb.web.screens.widgets.difaperformance.DifaPerformanceWidget.CAPTION;

@DashboardWidget(name = CAPTION)
@UiController("wedb_DifaPerformanceWidget")
@UiDescriptor("difa-performance-widget.xml")
public class DifaPerformanceWidget extends ScreenFragment {
    public static final String CAPTION = "DIFA Performance";
    @Inject
    private WidgetDataService widgetDataService;
//    @Inject
//    private ScreenBuilders screenBuilders;
//@Inject
//private DataManager dataManager;

    @WidgetParam
    @WindowParam
    public List<CountryExt> countries;

    @Inject
    private AngularGaugeChart gaugeChart;

    @Subscribe
    public void onInit(InitEvent event) {
        final List<Map<String, Object>> pullReasonsQty = widgetDataService.getDifaPerformance(countries);

        final List<MapDataItem> mapDataItems = pullReasonsQty.stream()
                .map(MapDataItem::new)
                .collect(Collectors.toList());
        initChart(mapDataItems);
    }

    /**
     * Init chart for 4 ONLY dataItems. Need to be enhanced: scale down width and offset
     *
     * @param mapDataItems
     */
    private void initChart(List<MapDataItem> mapDataItems) {

        final GaugeAxis axis = new GaugeAxis()
                .setAxisAlpha(0d)
                .setLabelsEnabled(false)
                .setTickAlpha(0d)
                .setStartValue(0d)
                .setEndValue(100d)
                .setStartAngle(0)
                .setEndAngle(270);

        List<Color> colors = initColors();
        List<Label> labels = new ArrayList<>();

        int radius = 100;
        int width = 15;
        int offset = 5;
        final int labelX = 48;
        int labelY = 6;
        int i = 0;
        for (Iterator<MapDataItem> iterator = mapDataItems.iterator(); iterator.hasNext() && i < 4; i++) {
            MapDataItem mapDataItem = iterator.next();

            int innerRadius = radius - width;

            final Double ratio = ((Double) mapDataItem.getValue("ratio")) * 100;
            final GaugeBand valueBand = new GaugeBand()
                    .setColor(colors.get(i))
                    .setStartValue(0d)
                    .setEndValue(ratio)
                    .setRadius(getPercentValue(radius))
                    .setBalloonText("Ratio is " + ratio.intValue())
                    .setInnerRadius(getPercentValue(innerRadius));
            axis.addBands(createBackgroundBand(radius, innerRadius), valueBand);
            labels.add(new io.jmix.charts.model.label.Label()
                    .setText(((String) mapDataItem.getValue("countryName")))
                    .setAlign(Align.RIGHT)
                    .setSize(15)
                    .setX(getPercentValue(labelX))
                    .setY(getPercentValue(labelY))
                    .setColor(colors.get(i))
            );

            radius = innerRadius - offset;
            labelY += 9;
        }

        gaugeChart
                .setAxes(Collections.singletonList(axis))
                .setAllLabels(labels)
                .setCreditsPosition(CreditsPosition.BOTTOM_RIGHT);

        gaugeChart.setWidthFull();
        gaugeChart.setHeightFull();
    }

    private List<Color> initColors() {
        final ArrayList<Color> colors = new ArrayList<>();
        colors.add(new Color("#84b761"));
        colors.add(new Color("#FFD700"));
        colors.add(new Color("#ff696e"));
        colors.add(new Color("#6970ff"));
        return colors;
    }

    private String getPercentValue(int radius) {
        return ((Integer) radius).toString() + "%";
    }

    private GaugeBand createBackgroundBand(int radius, int innerRadius) {
        return new GaugeBand()
                .setColor(new Color("#eee"))
                .setStartValue(0d)
                .setEndValue(100d)
                .setRadius(getPercentValue(radius))
                .setInnerRadius(getPercentValue(innerRadius));
    }
}