package com.borets.wedb.web.location.pad;

import com.haulmont.cuba.gui.screen.*;
import com.borets.wedb.entity.Pad;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$Pad.edit")
@UiDescriptor("pad-edit.xml")
@EditedEntityContainer("padDc")
@LoadDataBeforeShow
public class PadEdit extends StandardEditor<Pad> {
}