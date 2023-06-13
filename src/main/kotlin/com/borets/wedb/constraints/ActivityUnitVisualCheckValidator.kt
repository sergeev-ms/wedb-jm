package com.borets.wedb.constraints

import com.borets.wedb.entity.activities.ActivityPull
import com.borets.wedb.entity.system.SystemUnit
import javax.validation.ConstraintValidator
import javax.validation.ConstraintValidatorContext

class ActivityUnitVisualCheckValidator : ConstraintValidator<CheckTrialUnitsVisualCheck, ActivityPull> {
    override fun isValid(value: ActivityPull, context: ConstraintValidatorContext): Boolean {
        var isValid = true
        val systemUnits: List<SystemUnit> = value.system!!.systemUnits
        for (systemUnit in systemUnits) {
            if (systemUnit.trial!! && systemUnit.getVisualCheck() == null) {
                isValid = false
            }
        }
        return isValid
    }
}
