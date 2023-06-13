package com.borets.wedb.constraints

import javax.validation.Constraint
import javax.validation.Payload
import kotlin.reflect.KClass

@Target(AnnotationTarget.CLASS)
@Retention(AnnotationRetention.RUNTIME)
@Constraint(validatedBy = [WellUniqueIdValidator::class])
annotation class CheckWellUniqueId(val message: String = "Well with the same Well ID already exist",
                                   val groups: Array<KClass<*>> = [],
                                   val payload: Array<KClass<out Payload>> = [])
