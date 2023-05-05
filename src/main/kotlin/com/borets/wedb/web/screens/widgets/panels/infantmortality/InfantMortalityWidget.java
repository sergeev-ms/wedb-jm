package com.borets.wedb.web.screens.widgets.panels.infantmortality;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.activities.Activity;
import com.borets.wedb.screenoptions.ActivityBrowseOptions;
import com.borets.wedb.service.WidgetDataService;
import com.borets.wedb.web.activities.activity.ActivityBrowse;
import com.haulmont.addon.dashboard.web.annotation.DashboardWidget;
import com.haulmont.addon.dashboard.web.annotation.WidgetParam;
import com.haulmont.cuba.core.global.DataManager;
import io.jmix.core.metamodel.datatype.DatatypeFormatter;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.WindowParam;
import io.jmix.ui.component.CssLayout;
import io.jmix.ui.component.Label;
import io.jmix.ui.screen.OpenMode;
import io.jmix.ui.screen.ScreenFragment;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

import static com.borets.wedb.web.screens.widgets.panels.infantmortality.InfantMortalityWidget.NAME;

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
                            .withLoadDelegate(activityLoadContext -> dataManager.load(Activity.class)
                                    .ids(collect)
                                    .view("activity-browse-view")
                                    .list()))
                    .show();
        });

    }
}