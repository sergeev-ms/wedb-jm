package com.borets.wedb.screen.screens.newtech.nttresponsible;

import com.borets.wedb.entity.newtech.NTTResponsible;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb_NTTResponsible.browse")
@UiDescriptor("ntt-responsible-browse.xml")
@LookupComponent("nTTResponsiblesTable")
public class NTTResponsibleBrowse extends StandardLookup<NTTResponsible> {
}