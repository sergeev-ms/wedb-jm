package com.borets.wedb.web.screens.system.pumpflowrate;

import com.borets.wedb.entity.system.PumpFlowrate;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb_PumpFlowrate.edit")
@UiDescriptor("pump-flowrate-edit.xml")
@EditedEntityContainer("pumpFlowrateDc")
@LoadDataBeforeShow
public class PumpFlowrateEdit extends StandardEditor<PumpFlowrate> {
}