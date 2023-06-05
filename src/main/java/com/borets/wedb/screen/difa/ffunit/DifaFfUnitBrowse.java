package com.borets.wedb.screen.difa.ffunit;

import com.borets.wedb.entity.DifaFfUnit;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$DifaFfUnit.browse")
@UiDescriptor("difa-ff-unit-browse.xml")
@LookupComponent("difaFfUnitsTable")
public class DifaFfUnitBrowse extends StandardLookup<DifaFfUnit> {
}