package com.borets.wedb.web.screens.widgets.panels.wellstatus;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.service.WidgetDataService;
import com.haulmont.addon.dashboard.web.annotation.DashboardWidget;
import com.haulmont.addon.dashboard.web.annotation.WidgetParam;
import io.jmix.core.metamodel.datatype.DatatypeFormatter;
import io.jmix.ui.WindowParam;
import io.jmix.ui.component.Label;
import io.jmix.ui.screen.ScreenFragment;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static com.borets.wedb.web.screens.widgets.panels.wellstatus.WellStatusWidget.NAME;

@DashboardWidget(name = NAME)
@UiController("wedb_WellStatusQtyWidget")
@UiDescriptor("wells-status-widget.xml")
public class WellStatusWidget extends ScreenFragment {
    static final String NAME = "Panel. Well Status Qty";
    static final String CAPTION = "Well Qty";
    @Inject
    private WidgetDataService widgetDataService;
    @Inject
    private DatatypeFormatter datatypeFormatter;

    @WidgetParam
    @WindowParam
    public List<CountryExt> countries;

    @WidgetParam
    @WindowParam
    public String widgetCaption;

    @WidgetParam
    @WindowParam
    public String motorType;

    @Inject
    private Label<String> value;
    @Inject
    private Label<String> caption;

    @Subscribe
    private void onAfterInit(AfterInitEvent event) {
        caption.setValue(Objects.isNull(widgetCaption) ? CAPTION : widgetCaption);
        final List<Map<String, Object>> wellStatusStatisticQty = widgetDataService.getWellStatusStatisticQty(countries, 1);
        final Integer running = wellStatusStatisticQty.stream()
                .filter(stringObjectMap -> stringObjectMap.get("activityType").equals("Running"))
                .findFirst()
                .map(stringObjectMap -> ((Integer) stringObjectMap.get("qty")))
                .orElse(0);

        value.setValue(datatypeFormatter.formatInteger(running));
    }
}