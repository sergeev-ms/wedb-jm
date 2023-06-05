package com.borets.wedb.screen.screens.widgets.panels.wellstock;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.screen.screens.widgets.wellstock.WellStockStatisticScreen;
import com.borets.wedb.screenoptions.WidgetScreenOption;
import com.borets.wedb.service.WidgetDataService;
import io.jmix.core.metamodel.datatype.DatatypeFormatter;
import io.jmix.dashboardsui.annotation.DashboardWidget;
import io.jmix.dashboardsui.annotation.WidgetParam;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.WindowParam;
import io.jmix.ui.component.CssLayout;
import io.jmix.ui.component.Label;
import io.jmix.ui.screen.*;

import javax.inject.Inject;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static com.borets.wedb.screen.screens.widgets.panels.wellstock.WellStockWidget.NAME;

@DashboardWidget(name = NAME)
@UiController("wedb_WellStockPanelWidget")
@UiDescriptor("well-stock-widget.xml")
public class WellStockWidget extends ScreenFragment {
    static final String NAME = "Panel. Well Stock value";
    @Inject
    private WidgetDataService widgetDataService;
    @Inject
    private DatatypeFormatter datatypeFormatter;

    @WidgetParam
    @WindowParam
    public List<CountryExt> countries;

    @WidgetParam
    @WindowParam
    public Integer windowSizeForGraph = 36;

    @WidgetParam
    @WindowParam
    public String widgetCaption = "Well Stock";

    @Inject
    private Label<String> value;
    @Inject
    private Label<String> caption;
    @Inject
    private CssLayout wrapper;
    @Inject
    private ScreenBuilders screenBuilders;

    @Subscribe
    private void onAfterInit(AfterInitEvent event) {
        caption.setValue(widgetCaption);

        final List<Map<String, Object>> statistic = widgetDataService.getFirstWellInstallRunningQty(countries, 1);
        final double wellCount = statistic.stream()
                .filter(stringObjectMap -> Objects.nonNull(stringObjectMap.get("countryId")))
                .mapToInt(stringObjectMap -> (((Integer) stringObjectMap.get("qty")))).sum();
        value.setValue(datatypeFormatter.formatDouble(wellCount));

        wrapper.addLayoutClickListener(layoutClickEvent -> {
            screenBuilders.screen(this)
                    .withScreenClass(WellStockStatisticScreen.class)
                    .withOpenMode(OpenMode.DIALOG)
                    .withOptions(new WidgetScreenOption(countries, windowSizeForGraph))
                    .show();
        });
    }
}