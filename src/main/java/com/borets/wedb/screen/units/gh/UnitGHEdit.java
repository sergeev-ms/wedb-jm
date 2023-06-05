package com.borets.wedb.screen.units.gh;

import com.borets.wedb.entity.units.UnitGH;
import com.borets.wedb.screen.units.unit.UnitEdit;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$UnitGH.edit")
@UiDescriptor("unit-gh-edit.xml")
@EditedEntityContainer("unitDc")
public class UnitGHEdit extends UnitEdit<UnitGH> {
}