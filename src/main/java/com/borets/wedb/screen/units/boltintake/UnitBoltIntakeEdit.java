package com.borets.wedb.screen.units.boltintake;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.units.UnitBoltIntake;
import com.borets.wedb.screen.units.unit.UnitEdit;
import io.jmix.ui.component.HasValue;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$UnitBoltIntake.edit")
@UiDescriptor("unit-bolt-intake-edit.xml")
@EditedEntityContainer("unitDc")
public class UnitBoltIntakeEdit extends UnitEdit<UnitBoltIntake> {

    @Subscribe("countryField")
    private void onCountryFieldValueChange(HasValue.ValueChangeEvent<CountryExt> event) {
        final CountryExt value = event.getValue();
        if (value != null)
            serialNumberField.setRequired(!"USA".equals(value.getCode()));
    }
}