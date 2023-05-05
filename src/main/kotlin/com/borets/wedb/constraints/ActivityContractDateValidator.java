package com.borets.wedb.constraints;

import com.borets.wedb.entity.Contract;
import com.borets.wedb.entity.activities.Activity;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class ActivityContractDateValidator implements ConstraintValidator<CheckActivityContractDate, Activity> {
    @Override
    public void initialize(CheckActivityContractDate constraintAnnotation) {

    }

    @Override
    public boolean isValid(Activity value, ConstraintValidatorContext context) {
        boolean result = true;

        final Contract contract = value.getContract();
        if (contract != null) {
            if (contract.getContractDate() != null) {
                result = !value.getDateAct().before(contract.getContractDate());
            }
        }
        return result;
    }
}
