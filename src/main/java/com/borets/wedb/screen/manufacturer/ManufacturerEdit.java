package com.borets.wedb.screen.manufacturer;

import com.borets.wedb.entity.Manufacturer;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$Manufacturer.edit")
@UiDescriptor("manufacturer-edit.xml")
@EditedEntityContainer("manufacturerDc")
public class ManufacturerEdit extends StandardEditor<Manufacturer> {
}