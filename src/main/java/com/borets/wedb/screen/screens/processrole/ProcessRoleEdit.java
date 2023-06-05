package com.borets.wedb.screen.screens.processrole;

import com.borets.wedb.entity.ProcessRole;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb_ProcessRole.edit")
@UiDescriptor("process-role-edit.xml")
@EditedEntityContainer("processRoleDc")
public class ProcessRoleEdit extends StandardEditor<ProcessRole> {
}