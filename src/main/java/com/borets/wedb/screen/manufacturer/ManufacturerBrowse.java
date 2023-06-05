package com.borets.wedb.screen.manufacturer;

import com.borets.wedb.entity.Manufacturer;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$Manufacturer.browse")
@UiDescriptor("manufacturer-browse.xml")
@LookupComponent("manufacturersTable")
public class ManufacturerBrowse extends StandardLookup<Manufacturer> {
}