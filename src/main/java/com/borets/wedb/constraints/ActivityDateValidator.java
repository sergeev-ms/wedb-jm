package com.borets.wedb.constraints;

import com.borets.wedb.entity.activities.Activity;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class ActivityDateValidator implements ConstraintValidator<CheckActivityDate, Activity> {
    @Override
    public void initialize(CheckActivityDate constraintAnnotation) {

    }

    @Override
    public boolean isValid(Activity value, ConstraintValidatorContext context) {
        boolean result = true;
        final Activity prevActivity = value.getPrevActivity();
        if (prevActivity != null)
            result = !value.getDateAct().before(prevActivity.getDateAct());
        return result;
    }
}
