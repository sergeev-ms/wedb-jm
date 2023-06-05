package com.borets.wedb.screen.difa.ffunit;

import com.borets.wedb.entity.DifaFfUnit;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$DifaFfUnit.edit")
@UiDescriptor("difa-ff-unit-edit.xml")
@EditedEntityContainer("difaFfUnitDc")
public class DifaFfUnitEdit extends StandardEditor<DifaFfUnit> {
}