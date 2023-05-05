package com.borets.wedb.web.difa.rootcause;

import com.borets.wedb.entity.DifaRootCause;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$DifaRootCause.edit")
@UiDescriptor("difa-root-cause-edit.xml")
@EditedEntityContainer("difaRootCauseDc")
@LoadDataBeforeShow
public class DifaRootCauseEdit extends StandardEditor<DifaRootCause> {
}