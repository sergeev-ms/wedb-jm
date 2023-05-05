package com.borets.wedb.web.location.area;

import com.borets.wedb.entity.Area;
import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.ServiceFacility;
import com.borets.wedb.entity.enums.AreaBranchUS;
import com.haulmont.cuba.gui.components.Action;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.component.ComboBox;
import io.jmix.ui.component.EntityPicker;
import io.jmix.ui.component.HasValue;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.MapScreenOptions;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;
import java.util.HashMap;
import java.util.Map;

@UiController("wedb$Area.edit")
@UiDescriptor("area-edit.xml")
@EditedEntityContainer("areaDc")
@LoadDataBeforeShow
public class AreaEdit extends StandardEditor<Area> {
    @Inject
    private ComboBox<AreaBranchUS> branchField;
    @Inject
    private EntityPicker<ServiceFacility> serviceFacilityField;
    @Inject
    private ScreenBuilders screenBuilders;

    @Subscribe("countryField")
    private void onCountryFieldValueChange(HasValue.ValueChangeEvent<CountryExt> event) {
        final CountryExt country = event.getValue();
        if (country != null) {
            branchField.setVisible("USA".equals(country.getCode()));
        }
    }

    @Subscribe("serviceFacilityField.lookup")
    public void onServiceFacilityFieldLookup(Action.ActionPerformedEvent event) {
        final Map<String, Object> optionsMap = new HashMap<>();
        optionsMap.put("country", getEditedEntity().getCountry());

        screenBuilders.lookup(serviceFacilityField)
                .withOptions(new MapScreenOptions(optionsMap))
                .show();
    }
}