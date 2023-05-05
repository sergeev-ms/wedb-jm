package com.borets.wedb.web.location.reservoir;

import com.haulmont.cuba.gui.screen.*;
import com.borets.wedb.entity.Reservoir;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$Reservoir.edit")
@UiDescriptor("reservoir-edit.xml")
@EditedEntityContainer("reservoirDc")
@LoadDataBeforeShow
public class ReservoirEdit extends StandardEditor<Reservoir> {
}