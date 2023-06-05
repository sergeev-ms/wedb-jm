package com.borets.wedb.screen.units.boltdischargehead;

import com.borets.wedb.entity.units.UnitBoltDischargeHead;
import com.borets.wedb.screen.units.unit.UnitEdit;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$UnitBoltDischargeHead.edit")
@UiDescriptor("unit-bolt-dh-edit.xml")
@EditedEntityContainer("unitDc")
public class UnitBoltDhEdit extends UnitEdit<UnitBoltDischargeHead> {
    @Override
    protected boolean isSerialNumberRequired() {
        return false;
    }
}