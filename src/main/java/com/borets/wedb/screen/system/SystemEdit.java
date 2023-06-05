package com.borets.wedb.screen.system;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.system.System;
import com.borets.wedb.entity.system.SystemUnit;
import com.borets.wedb.entity.units.Unit;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.action.Action;
import io.jmix.ui.model.CollectionPropertyContainer;
import io.jmix.ui.screen.*;

import javax.inject.Inject;

@UiController("wedb_System.edit")
@UiDescriptor("system-edit.xml")
@EditedEntityContainer("systemDc")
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

    @Install(to = "countryField", subject = "fieldIconProvider")
    private String countryFieldIconProvider(CountryExt country) {
        if (country == null) {
            return null;
        }
        return country.getPicture();
    }
}