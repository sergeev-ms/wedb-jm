package com.borets.wedb.screen.location.district;

import com.borets.wedb.entity.District;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$District.edit")
@UiDescriptor("district-edit.xml")
@EditedEntityContainer("districtDc")
public class DistrictEdit extends StandardEditor<District> {

}