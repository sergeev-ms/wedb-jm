package com.borets.wedb.screen.screens.widgets.panels.infantmortality;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.activities.Activity;
import com.borets.wedb.screenoptions.ActivityBrowseOptions;
import com.borets.wedb.service.WidgetDataService;
import com.borets.wedb.screen.activities.activity.ActivityBrowse;
import io.jmix.core.DataManager;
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
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

import static com.borets.wedb.screen.screens.widgets.panels.infantmortality.InfantMortalityWidget.NAME;

@DashboardWidget(name = NAME)
@UiController("wedb_InfantMortalityWidget")
@UiDescriptor("infant-mortality-widget.xml")
public class InfantMortalityWidget extends ScreenFragment {
    static final String NAME = "Panel. Infant Mortality";
    static final String CAPTION = "Infant Mortality";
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
    public Integer rate;

    @Inject
    private Label<String> value;
    @Inject
    private Label<String> caption;
    @Inject
    private CssLayout wrapper;
    @Inject
    private ScreenBuilders screenBuilders;
    @Inject
    private DataManager dataManager;

    @Subscribe
    private void onAfterInit(AfterInitEvent event) {
        caption.setValue(Objects.isNull(widgetCaption) ? CAPTION : widgetCaption);
        final List<Object> failIds = widgetDataService.getInfantMortality(countries, rate);
        value.setValue(datatypeFormatter.formatInteger(failIds.size()));

        wrapper.addLayoutClickListener(layoutClickEvent -> {
            final List<UUID> collect = failIds.stream()
                    .map(o -> (UUID.fromString(o.toString())))
                    .collect(Collectors.toList());
            screenBuilders.lookup(Activity.class, this)
                    .withScreenClass(ActivityBrowse.class)
                    .withOpenMode(OpenMode.DIALOG)
                    .withOptions(new ActivityBrowseOptions()
                            .withLoadDelegate(activityLoadContext ->
                                    dataManager.load(Activity.class)
                                            .ids(collect)
                                            .fetchPlan("activity-browse-view")
                                            .list()))
                    .show();
        });

    }
}