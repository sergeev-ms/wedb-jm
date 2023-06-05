package com.borets.wedb.screen.units.drive;

import com.borets.wedb.entity.units.UnitDrive;
import com.borets.wedb.screen.units.unit.UnitEdit;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$UnitDrive.edit")
@UiDescriptor("unit-drive-edit.xml")
@EditedEntityContainer("unitDc")
public class UnitDriveEdit extends UnitEdit<UnitDrive> {
}