package com.borets.wedb.constraints

import javax.validation.Constraint
import javax.validation.Payload
import kotlin.reflect.KClass

@Retention(AnnotationRetention.RUNTIME)
@Constraint(validatedBy = [ActivityDateValidator::class])
annotation class CheckActivityDate(val message: String = "{msg://com.borets.wedb.entity.activities/ActivityInstall.ValidationMsg.Date}",
                                   val groups: Array<KClass<*>> = [],
                                   val payload: Array<KClass<out Payload>> = [])