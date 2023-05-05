package com.borets.wedb.web.difa.immediatecause;

import com.borets.wedb.entity.DifaImmediateCause;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$DifaImmediateCause.browse")
@UiDescriptor("difa-immediate-cause-browse.xml")
@LookupComponent("difaImmediateCausesTable")
@LoadDataBeforeShow
public class DifaImmediateCauseBrowse extends StandardLookup<DifaImmediateCause> {
}