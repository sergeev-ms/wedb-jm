package com.borets.wedb.screen.screens.widgets.wellstock;

import com.borets.wedb.screenoptions.WidgetScreenOption;
import io.jmix.ui.screen.DialogMode;
import io.jmix.ui.screen.Screen;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;

@DialogMode(resizable = true, width = "1024", height = "768")
@UiController("wedb_WellStockStatisticScreen")
@UiDescriptor("well-stock-statistic-screen.xml")
public class WellStockStatisticScreen extends Screen {
    @Inject
    private WellStockWidget wellStockWidget;

    @Subscribe
    public void onInit(InitEvent event) {
        if (event.getOptions() instanceof WidgetScreenOption) {
            final WidgetScreenOption options = (WidgetScreenOption) event.getOptions();
            wellStockWidget.countries = options.getCountries();
            wellStockWidget.windowSize = options.getWindowSize();
        }
    }
}