package com.borets.wedb.screen.units.gs;

import com.borets.wedb.entity.units.UnitGS;
import com.borets.wedb.screen.units.unit.UnitEdit;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$UnitGS.edit")
@UiDescriptor("unit-gs-edit.xml")
@EditedEntityContainer("unitDc")
public class UnitGSEdit extends UnitEdit<UnitGS> {
}