package com.borets.wedb.screen.dashboards;

import com.borets.wedb.entity.CountryExt;
import io.jmix.dashboardsui.component.Dashboard;
import io.jmix.ui.UiComponents;
import io.jmix.ui.component.Accordion;
import io.jmix.ui.component.Button;
import io.jmix.ui.component.TagPicker;
import io.jmix.ui.model.CollectionContainer;
import io.jmix.ui.model.CollectionLoader;
import io.jmix.ui.screen.*;
import org.springframework.beans.factory.annotation.Autowired;

import javax.inject.Inject;
import java.util.Map;

@UiController("wedb_DashboardScreen")
@UiDescriptor("dashboard-screen.xml")
public class DashboardScreen extends Screen {
    @Inject
    private MessageBundle messageBundle;
    @Autowired
    private UiComponents uiComponents;

    @Inject
    private CollectionLoader<CountryExt> countriesDl;
    @Inject
    private CollectionContainer<CountryExt> countriesDc;

    @Inject
    private Accordion accordionLayout;
    @Inject
    private TagPicker<CountryExt> countryMultiFiled;

    private Dashboard dashboard;

    @Subscribe
    public void onInit(InitEvent event) {
        final ScreenOptions options = event.getOptions();
        String code = "equipment-dashboard";
        if (options instanceof MapScreenOptions) {
            final Map<String, Object> params = ((MapScreenOptions) options).getParams();
            code = params.getOrDefault("code", "equipment-dashboard").toString();
            final String windowCaptionCode = params
                    .getOrDefault("windowCaption", "equipmentDashboardWindowCaption").toString();

            this.getWindow().setCaption(messageBundle.getMessage(windowCaptionCode));
        }
        countriesDl.load();
        initCountryMultiField();


        dashboard = uiComponents.create(Dashboard.class);
        dashboard.setCode(code);
        final Accordion.Tab dashTab = accordionLayout.addTab("dashTab", dashboard);
        dashTab.setCaption(messageBundle.getMessage("equipmentDashboardCaption"));
        accordionLayout.setSelectedTab("dashTab");
        dashboard.init(Map.of("countries", countryMultiFiled.getValue()));
    }

    @Subscribe("searchBtn")
    private void onSearchBtnClick(Button.ClickEvent event) {
        dashboard.refresh(Map.of("countries", countryMultiFiled.getValue()));
        accordionLayout.setSelectedTab("dashTab");
    }

    private void initCountryMultiField() {
        countryMultiFiled.setValue(countriesDc.getItems());
    }

}