package com.borets.wedb.web.difa.ffunit;

import com.borets.wedb.entity.DifaFfUnit;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$DifaFfUnit.browse")
@UiDescriptor("difa-ff-unit-browse.xml")
@LookupComponent("difaFfUnitsTable")
@LoadDataBeforeShow
public class DifaFfUnitBrowse extends StandardLookup<DifaFfUnit> {
}