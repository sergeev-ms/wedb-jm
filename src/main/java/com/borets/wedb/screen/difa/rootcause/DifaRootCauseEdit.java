package com.borets.wedb.screen.difa.rootcause;

import com.borets.wedb.entity.DifaRootCause;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$DifaRootCause.edit")
@UiDescriptor("difa-root-cause-edit.xml")
@EditedEntityContainer("difaRootCauseDc")
public class DifaRootCauseEdit extends StandardEditor<DifaRootCause> {
}