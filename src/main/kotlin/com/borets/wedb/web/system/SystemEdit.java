package com.borets.wedb.web.system;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.system.System;
import com.borets.wedb.entity.system.SystemUnit;
import com.borets.wedb.entity.units.Unit;
import com.haulmont.cuba.gui.components.Action;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.model.CollectionPropertyContainer;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.Install;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;

@UiController("wedb_System.edit")
@UiDescriptor("system-edit.xml")
@EditedEntityContainer("systemDc")
@LoadDataBeforeShow
public class SystemEdit extends StandardEditor<System> {
    @Inject
    private ScreenBuilders screenBuilders;

    @Inject
    private CollectionPropertyContainer<SystemUnit> unitsDc;

    @Subscribe("unitsTable.edit")
    public void onUnitsTableEdit(Action.ActionPerformedEvent event) {
        screenBuilders.editor(Unit.class, this)
                .editEntity(unitsDc.getItem().getUnit())
                .show();
    }

    @Install(to = "countryField", subject = "optionIconProvider")
    private String countryFieldOptionIconProvider(CountryExt country) {
        return country.getPicture();
    }
}