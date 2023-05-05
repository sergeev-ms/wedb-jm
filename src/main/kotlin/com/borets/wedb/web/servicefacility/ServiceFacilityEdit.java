package com.borets.wedb.web.servicefacility;

import com.borets.wedb.entity.ServiceFacility;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$ServiceFacility.edit")
@UiDescriptor("service-facility-edit.xml")
@EditedEntityContainer("serviceFacilityDc")
@LoadDataBeforeShow
public class ServiceFacilityEdit extends StandardEditor<ServiceFacility> {
}