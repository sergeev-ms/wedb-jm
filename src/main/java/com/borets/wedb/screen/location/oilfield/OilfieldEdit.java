package com.borets.wedb.screen.location.oilfield;

import com.borets.wedb.entity.Oilfield;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$Oilfield.edit")
@UiDescriptor("oilfield-edit.xml")
@EditedEntityContainer("oilfieldDc")
public class OilfieldEdit extends StandardEditor<Oilfield> {
}