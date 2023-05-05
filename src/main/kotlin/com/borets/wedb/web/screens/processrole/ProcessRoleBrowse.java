package com.borets.wedb.web.screens.processrole;

import com.borets.wedb.entity.ProcessRole;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb_ProcessRole.browse")
@UiDescriptor("process-role-browse.xml")
@LookupComponent("processRolesTable")
@LoadDataBeforeShow
public class ProcessRoleBrowse extends StandardLookup<ProcessRole> {
}