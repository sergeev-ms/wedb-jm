package com.borets.wedb.screen.screens.system.motorsize;

import com.borets.wedb.entity.system.MotorSize;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb_MotorSize.browse")
@UiDescriptor("motor-size-browse.xml")
@LookupComponent("motorSizesTable")
public class MotorSizeBrowse extends StandardLookup<MotorSize> {
}