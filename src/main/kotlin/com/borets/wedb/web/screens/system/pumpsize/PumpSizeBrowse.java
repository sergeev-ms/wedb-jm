package com.borets.wedb.web.screens.system.pumpsize;

import com.borets.wedb.entity.system.PumpSize;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb_PumpSize.browse")
@UiDescriptor("pump-size-browse.xml")
@LookupComponent("pumpSizesTable")
@LoadDataBeforeShow
public class PumpSizeBrowse extends StandardLookup<PumpSize> {
}