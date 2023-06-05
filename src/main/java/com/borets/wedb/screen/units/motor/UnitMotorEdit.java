package com.borets.wedb.screen.units.motor;

import com.borets.wedb.entity.units.UnitMotor;
import com.borets.wedb.screen.units.unit.UnitEdit;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$UnitMotor.edit")
@UiDescriptor("unit-motor-edit.xml")
@EditedEntityContainer("unitDc")
public class UnitMotorEdit extends UnitEdit<UnitMotor> {
}