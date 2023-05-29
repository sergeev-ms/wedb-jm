package com.borets.wedb.constraints;

import com.borets.wedb.entity.units.*;
import com.google.common.base.Strings;
import com.haulmont.cuba.core.global.AppBeans;
import com.haulmont.cuba.core.global.DataManager;
import com.haulmont.cuba.core.global.View;
import io.jmix.core.Metadata;
import io.jmix.core.common.util.ParamsMap;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class UnitUniqueSerialValidator implements ConstraintValidator<CheckUnitUniqueSerial, Unit> {
    @Override
    public void initialize(CheckUnitUniqueSerial constraintAnnotation) {

    }

    @Override
    public boolean isValid(Unit value, ConstraintValidatorContext context) {

        if (isUnitWithNonUniqueSerial(value) || isUnitWithNonUniqueSerialForCountry(value, "USA"))
            return true;
        else {
            final DataManager dataManager = AppBeans.get(DataManager.class);
            final Metadata metadata = AppBeans.get(Metadata.class);
            String queryTemplate = "select e from %s e where e.serialNumber = :serialNumber and e.id <> :id";
            final String query = String.format(queryTemplate, metadata.getClass(value.getClass()));
            final String serialNumber = value.getSerialNumber();
            int count = 0;
            if (!Strings.isNullOrEmpty(serialNumber))
                count = dataManager.load(value.getClass())
                        .query(query)
                        .setParameters(ParamsMap.of("serialNumber", serialNumber, "id", value.getId()))
                        .view(View.MINIMAL)
                        .list()
                        .size();

            return count == 0;
        }
    }

    private static boolean isUnitWithNonUniqueSerial(Unit value) {
        return value instanceof UnitCable ||
                value instanceof UnitOther;
    }

    private boolean isUnitWithNonUniqueSerialForCountry(Unit value, String countryCode) {
        return countryCode.equals(value.getCountry().getCode()) &&
                (value instanceof UnitBoltIntake ||
                        value instanceof UnitMotorSeal ||
                        value instanceof UnitMLE);
    }
}
