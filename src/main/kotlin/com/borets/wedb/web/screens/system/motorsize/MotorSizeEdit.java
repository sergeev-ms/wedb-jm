package com.borets.wedb.web.screens.system.motorsize;

import com.borets.wedb.entity.system.MotorSize;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb_MotorSize.edit")
@UiDescriptor("motor-size-edit.xml")
@EditedEntityContainer("motorSizeDc")
@LoadDataBeforeShow
public class MotorSizeEdit extends StandardEditor<MotorSize> {
}