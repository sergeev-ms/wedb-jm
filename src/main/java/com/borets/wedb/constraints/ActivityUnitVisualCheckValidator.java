package com.borets.wedb.constraints;

import com.borets.wedb.entity.activities.ActivityPull;
import com.borets.wedb.entity.system.SystemUnit;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.util.List;

public class ActivityUnitVisualCheckValidator implements ConstraintValidator<CheckTrialUnitsVisualCheck, ActivityPull> {
    @Override
    public void initialize(CheckTrialUnitsVisualCheck constraintAnnotation) {

    }

    @Override
    public boolean isValid(ActivityPull value, ConstraintValidatorContext context) {
        boolean isValid = true;
        final List<SystemUnit> systemUnits = value.getSystem().getSystemUnits();

        for (SystemUnit systemUnit : systemUnits) {
            if (systemUnit.getTrial() && systemUnit.getVisualCheck() == null) {
                isValid = false;
            }
        }
        return isValid;
    }
}
