package com.borets.wedb.screen.difa.failuregroup;

import com.borets.wedb.entity.DifaFailureGroup;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$DifaFailureGroup.edit")
@UiDescriptor("difa-failure-group-edit.xml")
@EditedEntityContainer("difaFailureGroupDc")
public class DifaFailureGroupEdit extends StandardEditor<DifaFailureGroup> {
}