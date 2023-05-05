package com.borets.wedb.web.system;

import com.borets.wedb.entity.system.System;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb_System.browse")
@UiDescriptor("system-browse.xml")
@LookupComponent("systemsTable")
@LoadDataBeforeShow
public class SystemBrowse extends StandardLookup<System> {

}