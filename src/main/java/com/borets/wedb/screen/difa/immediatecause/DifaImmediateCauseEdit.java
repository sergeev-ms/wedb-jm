package com.borets.wedb.screen.difa.immediatecause;

import com.borets.wedb.entity.DifaImmediateCause;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$DifaImmediateCause.edit")
@UiDescriptor("difa-immediate-cause-edit.xml")
@EditedEntityContainer("difaImmediateCauseDc")
public class DifaImmediateCauseEdit extends StandardEditor<DifaImmediateCause> {
}