package com.borets.wedb.web.screens.dashboards;

import com.borets.wedb.entity.CountryExt;
import com.haulmont.cuba.core.global.View;
import com.haulmont.cuba.gui.components.TokenList;
import io.jmix.core.Metadata;
import io.jmix.dashboards.model.parameter.Parameter;
import io.jmix.dashboards.model.parameter.type.EntityListParameterValue;
import io.jmix.dashboards.model.parameter.type.EntityParameterValue;
import io.jmix.dashboardsui.component.Dashboard;
import io.jmix.ui.Notifications;
import io.jmix.ui.component.Accordion;
import io.jmix.ui.component.Button;
import io.jmix.ui.model.CollectionContainer;
import io.jmix.ui.model.CollectionLoader;
import io.jmix.ui.screen.*;
import org.apache.commons.collections4.CollectionUtils;

import javax.inject.Inject;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@UiController("wedb_DashboardScreen")
@UiDescriptor("dashboard-screen.xml")
public class DashboardScreen extends Screen {
    @Inject
    private MessageBundle messageBundle;
    @Inject
    private Notifications notifications;
    @Inject
    private Metadata metadata;

    @Inject
    private CollectionLoader<CountryExt> countriesDl;
    @Inject
    private CollectionContainer<CountryExt> countriesDc;

    @Inject
    private Accordion accordionLayout;
    @Inject
    private TokenList<CountryExt> countryMultiFiled;
    @Inject
    private Dashboard dash;

    @Subscribe
    public void onInit(InitEvent event) {
        final ScreenOptions options = event.getOptions();
        if (options instanceof MapScreenOptions) {
            final Map<String, Object> params = ((MapScreenOptions) options).getParams();
            final String code = params.getOrDefault("code", "equipment-dashboard").toString();
            final String windowCaptionCode = params
                    .getOrDefault("windowCaption", "equipmentDashboardWindowCaption").toString();

            this.getWindow().setCaption(messageBundle.getMessage(windowCaptionCode));
            dash.setCode(code);
        }

        countriesDl.load();
        initCountryMultiField();
        setDashboardParameters();
        accordionLayout.setSelectedTab("dashTab");
    }

    @Subscribe("searchBtn")
    private void onSearchBtnClick(Button.ClickEvent event) {
        if (setDashboardParameters()) {
            dash.refresh();
            accordionLayout.setSelectedTab("dashTab");
        }
    }

    private void initCountryMultiField() {
        countryMultiFiled.setValue(countriesDc.getItems());
    }

    private boolean setDashboardParameters() {
        final Collection<CountryExt> countries = countryMultiFiled.getValue();
        if (CollectionUtils.isEmpty(countries)) {
            notifications.create(Notifications.NotificationType.WARNING).withCaption(messageBundle.getMessage("countryMultiFiled.required")).show();
            return false;
        }
//        When dashboard add-on bug fix, then uncomment this and remove all other
//        dash.refresh(ParamsMap.of("countries", countries));

        final Parameter parameter = metadata.create(Parameter.class);
        parameter.setAlias("countries");
        parameter.setName("Countries");
        final List<EntityParameterValue> entityParameterValues = countries.stream()
                .map(country -> new EntityParameterValue(metadata.getClass(country.getClass()).getName(), country.getId().toString(), View.MINIMAL))
                .collect(Collectors.toList());

        final EntityListParameterValue listEntitiesParameterValue = new EntityListParameterValue(entityParameterValues);
        parameter.setValue(listEntitiesParameterValue);

        dash.setXmlParameters(Collections.singletonList(parameter));
        return true;
    }
}