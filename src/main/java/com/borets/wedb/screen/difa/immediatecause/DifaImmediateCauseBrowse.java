package com.borets.wedb.screen.difa.immediatecause;

import com.borets.wedb.entity.DifaImmediateCause;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$DifaImmediateCause.browse")
@UiDescriptor("difa-immediate-cause-browse.xml")
@LookupComponent("difaImmediateCausesTable")
public class DifaImmediateCauseBrowse extends StandardLookup<DifaImmediateCause> {
}