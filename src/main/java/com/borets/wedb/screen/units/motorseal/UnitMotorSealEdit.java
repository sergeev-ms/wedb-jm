package com.borets.wedb.screen.units.motorseal;

import com.borets.wedb.entity.units.UnitMotorSeal;
import com.borets.wedb.screen.units.unit.UnitEdit;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$UnitMotorSeal.edit")
@UiDescriptor("unit-motorseal-edit.xml")
@EditedEntityContainer("unitDc")
public class UnitMotorSealEdit extends UnitEdit<UnitMotorSeal> {
}