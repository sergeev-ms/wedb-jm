package com.borets.wedb.screen.units.pump;

import com.borets.wedb.entity.units.UnitPump;
import com.borets.wedb.screen.units.unit.UnitEdit;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$UnitPump.edit")
@UiDescriptor("unit-pump-edit.xml")
@EditedEntityContainer("unitDc")
public class UnitPumpEdit extends UnitEdit<UnitPump> {
}