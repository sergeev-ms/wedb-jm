package com.borets.wedb.web.screens.widgets.panels.pmmrunning;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.activities.Activity;
import com.borets.wedb.entity.activities.ActivityInstall;
import com.borets.wedb.entity.system.System;
import com.borets.wedb.screenoptions.ActivityBrowseOptions;
import com.borets.wedb.service.WidgetDataService;
import com.borets.wedb.web.activities.activity.ActivityBrowse;
import com.haulmont.addon.dashboard.web.annotation.DashboardWidget;
import com.haulmont.addon.dashboard.web.annotation.WidgetParam;
import com.haulmont.cuba.core.global.DataManager;
import com.haulmont.cuba.core.global.ViewRepository;
import io.jmix.core.metamodel.datatype.DatatypeFormatter;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.WindowParam;
import io.jmix.ui.component.Label;
import io.jmix.ui.component.LayoutClickNotifier;
import io.jmix.ui.screen.OpenMode;
import io.jmix.ui.screen.ScreenFragment;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static com.borets.wedb.web.screens.widgets.panels.pmmrunning.PmmRunningWidget.NAME;

@DashboardWidget(name = NAME)
@UiController("wedb_PmmRunningWidget")
@UiDescriptor("pmm-running-widget.xml")
public class PmmRunningWidget extends ScreenFragment {
    static final String NAME = "Panel. PMM Running";
    static final String CAPTION = "PMM Running";
    @Inject
    private WidgetDataService widgetDataService;
    @Inject
    private DatatypeFormatter datatypeFormatter;
    @Inject
    private ScreenBuilders screenBuilders;
    @Inject
    private DataManager dataManager;
    @Inject
    private ViewRepository viewRepository;

    @WidgetParam
    @WindowParam
    public List<CountryExt> countries;

    @WidgetParam
    @WindowParam
    public String widgetCaption;

    @WidgetParam
    @WindowParam
    public String widgetDescription;

    @WidgetParam
    @WindowParam
    public String motorType;

    @Inject
    private Label<String> value;
    @Inject
    private Label<String> caption;

    private List<System> pmmRunning;

    @Subscribe
    private void onAfterInit(AfterInitEvent event) {
        caption.setValue(Objects.isNull(widgetCaption) ? CAPTION : widgetCaption);
        pmmRunning = widgetDataService.getPmmRunning(countries, motorType);
        value.setValue(datatypeFormatter.formatInteger(pmmRunning.size()));

        value.setDescription(widgetDescription);
    }

    @Subscribe("wrapper")
    public void onWrapperLayoutClick(LayoutClickNotifier.LayoutClickEvent event) {
        final List<Activity> installs = pmmRunning.stream()
                .map(system -> dataManager.reload(system, viewRepository.getView(System.class, "system-with-activities-view")))
                .flatMap(system -> system.getActivities().stream())
                .filter(activity -> activity instanceof ActivityInstall)
                .collect(Collectors.toList());
        screenBuilders.lookup(Activity.class, this)
                .withScreenClass(ActivityBrowse.class)
                .withOpenMode(OpenMode.DIALOG)
                .withOptions(new ActivityBrowseOptions()
                        .withLoadDelegate(activityLoadContext -> installs))
                .show();
    }
}