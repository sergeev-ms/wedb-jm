package com.borets.wedb.constraints

import javax.validation.Constraint
import javax.validation.Payload
import kotlin.reflect.KClass

@Retention(AnnotationRetention.RUNTIME)
@Constraint(validatedBy = [ActivityContractDateValidator::class])
annotation class CheckActivityContractDate(val message: String = "{msg://com.borets.wedb.entity.activities/ActivityInstall.ValidationMsg.ContractDate}",
                                           val groups: Array<KClass<*>> = [],
                                           val payload: Array<KClass<out Payload>> = [])