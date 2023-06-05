package com.borets.wedb.screen.location.reservoir;

import com.borets.wedb.entity.Reservoir;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$Reservoir.edit")
@UiDescriptor("reservoir-edit.xml")
@EditedEntityContainer("reservoirDc")
public class ReservoirEdit extends StandardEditor<Reservoir> {
}