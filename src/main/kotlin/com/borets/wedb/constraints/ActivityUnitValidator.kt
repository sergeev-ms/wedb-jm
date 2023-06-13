package com.borets.wedb.constraints

import com.borets.wedb.entity.activities.ActivityInstall
import com.borets.wedb.entity.enums.ActivityInstallSystemType
import com.borets.wedb.entity.system.SystemUnit
import com.borets.wedb.entity.units.*
import com.borets.wedb.entity.units.Unit
import org.apache.commons.collections4.CollectionUtils
import javax.validation.ConstraintValidator
import javax.validation.ConstraintValidatorContext

class ActivityUnitValidator : ConstraintValidator<CheckActivityInstallUnits, ActivityInstall> {
    override fun isValid(value: ActivityInstall, context: ConstraintValidatorContext): Boolean {
        var result = false
        val systemUnits: List<SystemUnit> = value.system!!.systemUnits
        if (!CollectionUtils.isEmpty(systemUnits)) {
            val isPresentMotor = findUnit(systemUnits, UnitMotor::class.java)
            val isPresentMle = findUnit(systemUnits, UnitMLE::class.java)
            val isPresentSeal = findUnit(systemUnits, UnitMotorSeal::class.java)
            val isPresentPump = findUnit(systemUnits, UnitPump::class.java)
            result = if (value.getSystemType() === ActivityInstallSystemType.ESP || value.getSystemType() === ActivityInstallSystemType.HSESP) {
                isPresentMotor && isPresentMle && isPresentSeal && isPresentPump
            } else {
                isPresentPump and isPresentSeal && isPresentMotor
            }
        }
        return result
    }

    private fun findUnit(systemUnits: List<SystemUnit>, aClass: Class<out Unit>): Boolean {
        return systemUnits.stream()
                .map<Unit>(SystemUnit::unit)
                .anyMatch { obj: Unit? -> aClass.isInstance(obj) }
    }
}
