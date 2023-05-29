package com.borets.wedb.web.units.gc;

import com.borets.wedb.entity.units.UnitGC;
import com.borets.wedb.web.units.unit.UnitEdit;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$UnitGC.edit")
@UiDescriptor("unit-gc-edit.xml")
@EditedEntityContainer("unitDc")
public class UnitGCEdit extends UnitEdit<UnitGC> {
}