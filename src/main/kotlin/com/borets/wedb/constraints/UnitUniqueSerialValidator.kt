package com.borets.wedb.constraints

import com.borets.wedb.AppBeans
import com.borets.wedb.entity.units.*
import com.borets.wedb.entity.units.Unit
import io.jmix.core.DataManager
import io.jmix.core.FetchPlan
import io.jmix.core.Metadata
import javax.validation.ConstraintValidator
import javax.validation.ConstraintValidatorContext

class UnitUniqueSerialValidator : ConstraintValidator<CheckUnitUniqueSerial?, Unit> {
    override fun initialize(constraintAnnotation: CheckUnitUniqueSerial?) {}
    override fun isValid(value: Unit, context: ConstraintValidatorContext): Boolean {
        return if (isUnitWithNonUniqueSerial(value) ||
                isUnitWithNonUniqueSerialForCountry(value, "USA")) true
        else {
            val dataManager = AppBeans.getBean(DataManager::class.java)
            val metadata = AppBeans.getBean(Metadata::class.java)
            val query =  "select e from ${metadata.getClass(value.javaClass)} e where e.serialNumber = :serialNumber and e.id <> :id"
            val serialNumber = value.serialNumber
            var count = 0
            if (!serialNumber.isNullOrEmpty())
                count = dataManager.load(value.javaClass)
                        .query(query)
                        .parameter("serialNumber", serialNumber)
                        .parameter("id", value.id)
                        .fetchPlan(FetchPlan.INSTANCE_NAME)
                        .list()
                        .size
            count == 0
        }
    }

    private fun isUnitWithNonUniqueSerialForCountry(value: Unit, countryCode: String): Boolean {
        return countryCode == value.country!!.code &&
                (value is UnitBoltIntake || value is UnitMotorSeal || value is UnitMLE)
    }

    companion object {
        private fun isUnitWithNonUniqueSerial(value: Unit): Boolean {
            return value is UnitCable ||
                    value is UnitOther
        }
    }
}
