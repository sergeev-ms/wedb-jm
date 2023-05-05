package com.borets.wedb.web.screens.newtech.techtype;

import com.borets.wedb.entity.newtech.TechType;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb_TechType.edit")
@UiDescriptor("tech-type-edit.xml")
@EditedEntityContainer("techTypeDc")
@LoadDataBeforeShow
public class TechTypeEdit extends StandardEditor<TechType> {
}