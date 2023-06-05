package com.borets.wedb.screen.screens.system.pumpflowrate;

import com.borets.wedb.entity.system.PumpFlowrate;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb_PumpFlowrate.edit")
@UiDescriptor("pump-flowrate-edit.xml")
@EditedEntityContainer("pumpFlowrateDc")
public class PumpFlowrateEdit extends StandardEditor<PumpFlowrate> {
}