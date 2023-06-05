package com.borets.wedb.screen.units.other;

import com.borets.wedb.entity.units.UnitOther;
import com.borets.wedb.screen.units.unit.UnitEdit;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$UnitOther.edit")
@UiDescriptor("unit-other-edit.xml")
@EditedEntityContainer("unitDc")
public class UnitOtherEdit extends UnitEdit<UnitOther> {
    @Override
    protected boolean isSerialNumberRequired() {
        return false;
    }
}