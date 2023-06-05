package com.borets.wedb.screen.system;

import com.borets.wedb.entity.system.System;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb_System.browse")
@UiDescriptor("system-browse.xml")
@LookupComponent("systemsTable")
public class SystemBrowse extends StandardLookup<System> {

}