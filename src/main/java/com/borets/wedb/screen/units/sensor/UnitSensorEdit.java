package com.borets.wedb.screen.units.sensor;

import com.borets.wedb.entity.units.UnitSensor;
import com.borets.wedb.screen.units.unit.UnitEdit;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$UnitSensor.edit")
@UiDescriptor("unit-sensor-edit.xml")
@EditedEntityContainer("unitDc")
public class UnitSensorEdit extends UnitEdit<UnitSensor> {
}