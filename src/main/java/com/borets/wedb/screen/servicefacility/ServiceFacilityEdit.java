package com.borets.wedb.screen.servicefacility;

import com.borets.wedb.entity.ServiceFacility;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$ServiceFacility.edit")
@UiDescriptor("service-facility-edit.xml")
@EditedEntityContainer("serviceFacilityDc")
public class ServiceFacilityEdit extends StandardEditor<ServiceFacility> {
}