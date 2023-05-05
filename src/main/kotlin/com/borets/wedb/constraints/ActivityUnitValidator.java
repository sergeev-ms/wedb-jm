package com.borets.wedb.constraints;

import com.borets.wedb.entity.activities.ActivityInstall;
import com.borets.wedb.entity.system.SystemUnit;
import com.borets.wedb.entity.units.*;
import org.apache.commons.collections4.CollectionUtils;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.util.List;

import static com.borets.wedb.entity.enums.ActivityInstallSystemType.ESP;
import static com.borets.wedb.entity.enums.ActivityInstallSystemType.HSESP;

public class ActivityUnitValidator implements ConstraintValidator<CheckActivityInstallUnits, ActivityInstall> {
    @Override
    public void initialize(CheckActivityInstallUnits constraintAnnotation) {

    }

    @Override
    public boolean isValid(ActivityInstall value, ConstraintValidatorContext context) {
        boolean result = false;
        final List<SystemUnit> systemUnits = value.getSystem().getSystemUnits();

        if (!CollectionUtils.isEmpty(systemUnits)) {
            final boolean isPresentMotor = findUnit(systemUnits, UnitMotor.class);
            final boolean isPresentMle = findUnit(systemUnits, UnitMLE.class);
            final boolean isPresentSeal = findUnit(systemUnits, UnitMotorSeal.class);
            final boolean isPresentPump = findUnit(systemUnits, UnitPump.class);

            if (value.getSystemType() == ESP || value.getSystemType() == HSESP) {
                result = (isPresentMotor && isPresentMle && isPresentSeal && isPresentPump);
            } else {
                result = (isPresentPump & isPresentSeal && isPresentMotor);
            }
        }
        return result;
    }

    private boolean findUnit(List<SystemUnit> systemUnits, Class<? extends Unit> aClass) {
        return systemUnits.stream()
                .map(SystemUnit::getUnit)
                .anyMatch(aClass::isInstance);
    }
}
