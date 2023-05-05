package com.borets.wedb.web.screens.newtech.nttresponsible;

import com.borets.wedb.entity.newtech.NTTResponsible;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb_NTTResponsible.browse")
@UiDescriptor("ntt-responsible-browse.xml")
@LookupComponent("nTTResponsiblesTable")
@LoadDataBeforeShow
public class NTTResponsibleBrowse extends StandardLookup<NTTResponsible> {
}