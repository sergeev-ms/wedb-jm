package com.borets.wedb.constraints

import com.borets.wedb.entity.activities.Activity
import javax.validation.ConstraintValidator
import javax.validation.ConstraintValidatorContext

class ActivityDateValidator : ConstraintValidator<CheckActivityDate, Activity> {
    override fun isValid(value: Activity, context: ConstraintValidatorContext): Boolean {
        var result = true
        val prevActivity = value.prevActivity
        if (prevActivity != null)
            result = !value.dateAct!!.before(prevActivity.dateAct)
        return result
    }
}
