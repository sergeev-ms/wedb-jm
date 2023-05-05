package com.borets.wedb.web.difa.ffunit;

import com.borets.wedb.entity.DifaFfUnit;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$DifaFfUnit.edit")
@UiDescriptor("difa-ff-unit-edit.xml")
@EditedEntityContainer("difaFfUnitDc")
@LoadDataBeforeShow
public class DifaFfUnitEdit extends StandardEditor<DifaFfUnit> {
}