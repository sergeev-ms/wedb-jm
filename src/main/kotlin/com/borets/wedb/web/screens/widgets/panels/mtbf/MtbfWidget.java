package com.borets.wedb.web.screens.widgets.panels.mtbf;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.service.RunlifeService;
import com.borets.wedb.web.screens.widgets.mtbf.MtbfStatisticScreen;
import com.haulmont.addon.dashboard.web.annotation.DashboardWidget;
import com.haulmont.addon.dashboard.web.annotation.WidgetParam;
import io.jmix.core.common.util.ParamsMap;
import io.jmix.core.metamodel.datatype.DatatypeFormatter;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.WindowParam;
import io.jmix.ui.component.CssLayout;
import io.jmix.ui.component.Label;
import io.jmix.ui.screen.MapScreenOptions;
import io.jmix.ui.screen.OpenMode;
import io.jmix.ui.screen.ScreenFragment;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;
import java.util.List;
import java.util.Map;

import static com.borets.wedb.web.screens.widgets.panels.mtbf.MtbfWidget.NAME;

@DashboardWidget(name = NAME)
@UiController("wedb_MtbfWidget")
@UiDescriptor("mtbf-widget.xml")
public class MtbfWidget extends ScreenFragment {
    static final String NAME = "Panel. MTBF value";
    @Inject
    private RunlifeService runlifeService;
    @Inject
    private DatatypeFormatter datatypeFormatter;
    @Inject
    private ScreenBuilders screenBuilders;

    @WidgetParam
    @WindowParam
    public String widgetCaption = "MTBF";

    @WidgetParam
    @WindowParam
    public List<CountryExt> countries;

    @WidgetParam
    @WindowParam
    public Integer windowSize = 12;

    @WidgetParam
    @WindowParam
    public Integer period = 36;

    @Inject
    private Label<String> value;
    @Inject
    private Label<String> caption;
    @Inject
    private CssLayout wrapper;

    @Subscribe
    private void onAfterInit(AfterInitEvent event) {
        caption.setValue(widgetCaption);

        final List<Map<String, Object>> statistic = runlifeService.getMtbfRollingYearStatistic(countries, 12, 1);
        final double mtbf = statistic.stream()
                .findFirst()
                .map(stringObjectMap ->
                        stringObjectMap.values().stream()
                                .filter(o -> (o instanceof Integer))
                                .mapToDouble(value -> (Integer) value)
                                .average()
                                .orElse(0)
                ).orElse(0d);

        value.setValue(datatypeFormatter.formatInteger((int) mtbf));

        wrapper.addLayoutClickListener(layoutClickEvent ->
                screenBuilders.screen(this)
                        .withScreenClass(MtbfStatisticScreen.class)
                        .withOpenMode(OpenMode.DIALOG)
                        .withOptions(new MapScreenOptions(ParamsMap.of(
                                "countries", countries,
                                "windowSize", windowSize,
                                "period", period)))
                        .show());
    }

}