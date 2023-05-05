package com.borets.wedb.web.screens;

import com.borets.wedb.screen.login.LoginScreen;
import com.haulmont.cuba.gui.components.Action;
import com.vaadin.ui.Dependency;
import io.jmix.ui.component.HBoxLayout;
import io.jmix.ui.navigation.Route;
import io.jmix.ui.screen.ScreenDependencyUtils;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;


@Route(path = "login", root = true)
@UiController("login")
@UiDescriptor("app-login-screen.xml")
public class AppLoginScreen extends LoginScreen {

    @Inject
    protected HBoxLayout bottomPanel;

    @Subscribe
    public void onAppLoginScreenInit(InitEvent event) {
        loadStyles();

        initBottomPanel();
    }

    @Subscribe("submit")
    public void onSubmit(Action.ActionPerformedEvent event) {
        login();
    }

    protected void loadStyles() {
        ScreenDependencyUtils.addScreenDependency(this,
                "vaadin://brand-login-screen/login.css", Dependency.Type.STYLESHEET);
    }

    protected void initBottomPanel() {
        if (!globalConfig.getLocaleSelectVisible()) {
            if (!webConfig.getLoginDialogPoweredByLinkVisible()) {
                bottomPanel.setVisible(false);
            }
        }
    }

//    @Override
//    protected void initLogoImage() {
////        logoImage.setSource(RelativePathResource.class)
////                .setPath("VAADIN/brand-login-screen/9380.jpg");
//    }
}