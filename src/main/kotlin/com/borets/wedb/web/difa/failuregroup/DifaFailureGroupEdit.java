package com.borets.wedb.web.difa.failuregroup;

import com.borets.wedb.entity.DifaFailureGroup;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$DifaFailureGroup.edit")
@UiDescriptor("difa-failure-group-edit.xml")
@EditedEntityContainer("difaFailureGroupDc")
@LoadDataBeforeShow
public class DifaFailureGroupEdit extends StandardEditor<DifaFailureGroup> {
}