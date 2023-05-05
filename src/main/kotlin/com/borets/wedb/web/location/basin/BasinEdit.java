package com.borets.wedb.web.location.basin;

import com.borets.wedb.entity.Basin;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$Basin.edit")
@UiDescriptor("basin-edit.xml")
@EditedEntityContainer("basinDc")
@LoadDataBeforeShow
public class BasinEdit extends StandardEditor<Basin> {

}