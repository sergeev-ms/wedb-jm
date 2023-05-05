package com.borets.wedb.web.screens.system.pumpsize;

import com.borets.wedb.entity.system.PumpSize;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb_PumpSize.edit")
@UiDescriptor("pump-size-edit.xml")
@EditedEntityContainer("pumpSizeDc")
@LoadDataBeforeShow
public class PumpSizeEdit extends StandardEditor<PumpSize> {
}