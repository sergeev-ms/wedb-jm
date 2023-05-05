package com.borets.wedb.web.screens.widgets.mtbf;

import com.borets.wedb.entity.CountryExt;
import io.jmix.ui.screen.DialogMode;
import io.jmix.ui.screen.MapScreenOptions;
import io.jmix.ui.screen.Screen;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;
import java.util.List;
import java.util.Map;

@DialogMode(resizable = true, width = "1024", height = "768")
@UiController("wedb_MtbfStatisticScreen")
@UiDescriptor("mtbf-statistic-screen.xml")
public class MtbfStatisticScreen extends Screen {
    @Inject
    private MtbfStatisticWidget mtbfStatisticWidget;

    @Subscribe
    public void onInit(InitEvent event) {
        if (event.getOptions() instanceof MapScreenOptions) {
            setScreenOptions(event);
        }
    }

    @SuppressWarnings("unchecked cast")
    private void setScreenOptions(InitEvent event) {
        final Map<String, Object> params = ((MapScreenOptions) event.getOptions()).getParams();
        mtbfStatisticWidget.countries = ((List<CountryExt>) params.get("countries"));
        mtbfStatisticWidget.windowSize = ((int) params.get("windowSize"));
        mtbfStatisticWidget.period = ((int) params.get("period"));
    }
}