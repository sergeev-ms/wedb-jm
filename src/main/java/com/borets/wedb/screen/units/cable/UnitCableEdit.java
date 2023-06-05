package com.borets.wedb.screen.units.cable;

import com.borets.addon.mu.app.MeasurementUnitsBean;
import com.borets.addon.mu.entity.MeasurementUnit;
import com.borets.addon.mu.entity.MuType;
import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.units.UnitCable;
import com.borets.wedb.screen.units.unit.UnitEdit;
import io.jmix.ui.component.HasValue;
import io.jmix.ui.component.TextField;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;
import org.springframework.beans.factory.annotation.Autowired;

import javax.inject.Inject;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

@UiController("wedb$UnitCable.edit")
@UiDescriptor("unit-cable-edit.xml")
@EditedEntityContainer("unitDc")
public class UnitCableEdit extends UnitEdit<UnitCable> {
    @Autowired
    private MeasurementUnitsBean measurementUnitsBean;

    @Inject
    private TextField<BigDecimal> cableLengthField;

    @Subscribe
    private void onAfterInit(AfterInitEvent event) {
        setFieldCaption(Collections.singletonList(cableLengthField), MuType.LENGTH);
    }

    @Subscribe("countryField")
    private void onCountryFieldValueChange(HasValue.ValueChangeEvent<CountryExt> event) {
        final CountryExt value = event.getValue();
        if (value != null)
            serialNumberField.setRequired(!"USA".equals(value.getCode()));
    }

    private void setFieldCaption(List<TextField<?>> fields, MuType type) {
        MeasurementUnit measurementUnit = measurementUnitsBean.getMeasurementUnit(type);
        if (measurementUnit == null)
            return;
        fields.forEach(field -> {
            if (field != null) {
                String caption = field.getCaption();
                field.setCaption(String.format(caption, measurementUnit.getName()));
            }
        });
    }

}
