package com.borets.wedb.constraints

import javax.validation.Constraint
import javax.validation.Payload
import kotlin.reflect.KClass

@Retention(AnnotationRetention.RUNTIME)
@Constraint(validatedBy = [ActivityUnitVisualCheckValidator::class])
annotation class CheckTrialUnitsVisualCheck(val message: String = "{msg://com.borets.wedb.entity.activities/ActivityPull.ValidationMsg.VisualCheck}",
                                            val groups: Array<KClass<*>> = [],
                                            val payload: Array<KClass<out Payload>> = [])
