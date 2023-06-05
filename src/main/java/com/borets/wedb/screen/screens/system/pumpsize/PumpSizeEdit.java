package com.borets.wedb.screen.screens.system.pumpsize;

import com.borets.wedb.entity.system.PumpSize;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb_PumpSize.edit")
@UiDescriptor("pump-size-edit.xml")
@EditedEntityContainer("pumpSizeDc")
public class PumpSizeEdit extends StandardEditor<PumpSize> {
}