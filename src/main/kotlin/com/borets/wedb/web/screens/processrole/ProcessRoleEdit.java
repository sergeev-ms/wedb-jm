package com.borets.wedb.web.screens.processrole;

import com.borets.wedb.entity.ProcessRole;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb_ProcessRole.edit")
@UiDescriptor("process-role-edit.xml")
@EditedEntityContainer("processRoleDc")
@LoadDataBeforeShow
public class ProcessRoleEdit extends StandardEditor<ProcessRole> {
}