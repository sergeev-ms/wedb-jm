package com.borets.wedb.web.difa.rootcause;

import com.borets.wedb.entity.DifaRootCause;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$DifaRootCause.browse")
@UiDescriptor("difa-root-cause-browse.xml")
@LookupComponent("difaRootCausesTable")
@LoadDataBeforeShow
public class DifaRootCauseBrowse extends StandardLookup<DifaRootCause> {
}