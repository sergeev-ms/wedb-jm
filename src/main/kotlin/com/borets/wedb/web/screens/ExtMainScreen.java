package com.borets.wedb.web.screens;

import com.borets.wedb.config.WedbWebConfig;
import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.User;
import com.borets.wedb.screen.main.MainScreen;
import com.haulmont.addon.dashboard.gui.components.DashboardFrame;
import com.haulmont.addon.dashboard.model.Parameter;
import com.haulmont.addon.dashboard.model.paramtypes.EntityParameterValue;
import com.haulmont.addon.dashboard.model.paramtypes.ListEntitiesParameterValue;
import com.haulmont.cuba.core.global.Security;
import com.haulmont.cuba.core.global.View;
import com.haulmont.cuba.gui.components.TokenList;
import com.haulmont.cuba.web.AppUI;
import com.vaadin.ui.Component;
import io.jmix.core.Metadata;
import io.jmix.ui.Notifications;
import io.jmix.ui.component.Button;
import io.jmix.ui.component.Label;
import io.jmix.ui.component.VBoxLayout;
import io.jmix.ui.component.mainwindow.UserIndicator;
import io.jmix.ui.model.CollectionContainer;
import io.jmix.ui.model.CollectionLoader;
import io.jmix.ui.screen.MessageBundle;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;
import org.apache.commons.collections4.CollectionUtils;

import javax.inject.Inject;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;


@UiController("extMainScreen")
@UiDescriptor("ext-main-screen.xml")
public class ExtMainScreen extends MainScreen {
    @Inject
    private Metadata metadata;
    @Inject
    private Notifications notifications;
    @Inject
    private MessageBundle messageBundle;
    @Inject
    private WedbWebConfig wedbWebConfig;
    @Inject
    private Security security;

    @Inject
    private CollectionLoader<CountryExt> countriesDl;
    @Inject
    private CollectionContainer<CountryExt> countriesDc;

    @Inject
    private DashboardFrame mainDash;
    @Inject
    private UserIndicator userIndicator;
    @Inject
    private TokenList<CountryExt> countryMultiFiled;
    @Inject
    private Button refreshButtonDash;
    @Inject
    private VBoxLayout contentLayout;
    @Inject
    private Label<String> welcomeLabel;


    @Subscribe
    public void onInit(InitEvent event) {
        userIndicator.setUserNameFormatter(User::getName);
        final boolean dashPermitted = security.isSpecificPermitted("wedb.mainDashboardAvailable");
        if (dashPermitted) {
            mainDash.setCode(wedbWebConfig.getMainDashboardId());
            countriesDl.load();
            initCountryMultiField();
            setDashboardParameters();
        } else {
            mainDash.setCode(wedbWebConfig.getEmptyDashboardId());
            welcomeLabel.setValue("");
            refreshButtonDash.setEnabled(false);
            contentLayout.setVisible(false);
        }
    }

    @Subscribe("searchBtn")
    private void onSearchBtnClick(Button.ClickEvent event) {
        if (!setDashboardParameters()) return;
        mainDash.refresh();
    }

    @Subscribe("refreshButtonDash")
    private void onRefreshButtonDashClick(Button.ClickEvent event) {
        onSearchBtnClick(null);
    }

    @Subscribe("logoutButtonDash")
    public void onLogoutButtonDashClick(Button.ClickEvent event) {
        AppUI ui = ((AppUI) event.getSource().unwrap(Component.class).getUI());
        if (ui == null) {
            throw new IllegalStateException("Logout button is not attached to UI");
        }
        ui.getApp().logout();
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
//        mainDash.refresh(ParamsMap.of("countries", countries));

        final Parameter parameter = metadata.create(Parameter.class);
        parameter.setAlias("countries");
        parameter.setName("Countries");
        final List<EntityParameterValue> entityParameterValues = countries.stream()
                .map(country -> new EntityParameterValue(metadata.getClassNN(country.getClass()).getName(), country.getId().toString(), View.MINIMAL))
                .collect(Collectors.toList());
        final ListEntitiesParameterValue listEntitiesParameterValue = new ListEntitiesParameterValue(entityParameterValues);
        parameter.setParameterValue(listEntitiesParameterValue);
        mainDash.setXmlParameters(Collections.singletonList(parameter));
        return true;
    }
}