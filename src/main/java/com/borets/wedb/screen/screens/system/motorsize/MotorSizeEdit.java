package com.borets.wedb.screen.screens.system.motorsize;

import com.borets.wedb.entity.system.MotorSize;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb_MotorSize.edit")
@UiDescriptor("motor-size-edit.xml")
@EditedEntityContainer("motorSizeDc")
public class MotorSizeEdit extends StandardEditor<MotorSize> {
}