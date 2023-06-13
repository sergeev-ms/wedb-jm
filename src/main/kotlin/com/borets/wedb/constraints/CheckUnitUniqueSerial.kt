package com.borets.wedb.constraints

import javax.validation.Constraint
import javax.validation.Payload
import kotlin.reflect.KClass

@Retention(AnnotationRetention.RUNTIME)
@Constraint(validatedBy = [UnitUniqueSerialValidator::class])
annotation class CheckUnitUniqueSerial(val message: String = "Serial must be unique for Unit type",
                                       val groups: Array<KClass<*>> = [],
                                       val payload: Array<KClass<out Payload>> = [])
