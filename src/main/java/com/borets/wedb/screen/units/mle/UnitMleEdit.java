package com.borets.wedb.screen.units.mle;

import com.borets.wedb.entity.units.UnitMLE;
import com.borets.wedb.screen.units.unit.UnitEdit;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$UnitMLE.edit")
@UiDescriptor("unit-mle-edit.xml")
@EditedEntityContainer("unitDc")
public class UnitMleEdit extends UnitEdit<UnitMLE> {
}