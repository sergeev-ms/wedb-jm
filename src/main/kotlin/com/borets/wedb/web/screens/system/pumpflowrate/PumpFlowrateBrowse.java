package com.borets.wedb.web.screens.system.pumpflowrate;

import com.borets.wedb.entity.system.PumpFlowrate;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb_PumpFlowrate.browse")
@UiDescriptor("pump-flowrate-browse.xml")
@LookupComponent("pumpFlowratesTable")
@LoadDataBeforeShow
public class PumpFlowrateBrowse extends StandardLookup<PumpFlowrate> {
}