package com.borets.wedb.constraints

import com.borets.wedb.entity.activities.Activity
import javax.validation.ConstraintValidator
import javax.validation.ConstraintValidatorContext

class ActivityContractDateValidator : ConstraintValidator<CheckActivityContractDate, Activity> {
    override fun initialize(constraintAnnotation: CheckActivityContractDate) {}
    override fun isValid(value: Activity, context: ConstraintValidatorContext): Boolean {
        var result = true
        val contract = value.contract
        if (contract != null) {
            if (contract.contractDate != null) {
                result = !value.dateAct!!.before(contract.contractDate)
            }
        }
        return result
    }
}
