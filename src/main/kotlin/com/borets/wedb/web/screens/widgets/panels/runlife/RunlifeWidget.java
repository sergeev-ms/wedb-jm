package com.borets.wedb.web.screens.widgets.panels.runlife;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.service.RunlifeService;
import com.borets.wedb.web.screens.widgets.averagerunlife.RunlifeStatisticScreen;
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

import static com.borets.wedb.web.screens.widgets.panels.runlife.RunlifeWidget.NAME;

@DashboardWidget(name = NAME)
@UiController("wedb_RunlifeWidget")
@UiDescriptor("runlife-widget.xml")
public class RunlifeWidget extends ScreenFragment {
    static final String NAME = "Panel. Runlife value";
    @Inject
    private RunlifeService runlifeService;
    @Inject
    private DatatypeFormatter datatypeFormatter;
    @Inject
    private ScreenBuilders screenBuilders;

    @Inject
    private CssLayout wrapper;
    @Inject
    private Label<String> value;
    @Inject
    private Label<String> caption;

    @WidgetParam
    @WindowParam
    public String widgetCaption = "Runlife";

    @WidgetParam
    @WindowParam
    public Integer period = 36;

    @WidgetParam
    @WindowParam
    public List<CountryExt> countries;

    @Subscribe
    private void onAfterInit(AfterInitEvent event) {
        caption.setValue(widgetCaption);

        final List<Map<String, Object>> statistic = runlifeService.getAverageRunlifeStatistic(countries, 1);
        final double rl = statistic.stream().mapToInt(stringObjectMap -> (((Integer) stringObjectMap.get("All")))).average().orElse(0);
        value.setValue(datatypeFormatter.formatInteger((int) rl));

        wrapper.addLayoutClickListener(layoutClickEvent -> {
            screenBuilders.screen(this)
                    .withScreenClass(RunlifeStatisticScreen.class)
                    .withOptions(new MapScreenOptions(ParamsMap.of(
                            "countries", countries,
                            "period", period)))
                    .withOpenMode(OpenMode.DIALOG)
                    .show();
        });

    }
}