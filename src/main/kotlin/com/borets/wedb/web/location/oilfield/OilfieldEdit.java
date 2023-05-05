package com.borets.wedb.web.location.oilfield;

import com.haulmont.cuba.gui.screen.*;
import com.borets.wedb.entity.Oilfield;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$Oilfield.edit")
@UiDescriptor("oilfield-edit.xml")
@EditedEntityContainer("oilfieldDc")
@LoadDataBeforeShow
public class OilfieldEdit extends StandardEditor<Oilfield> {
}