package com.borets.wedb.constraints;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = WellUniqueIdValidator.class)
public @interface CheckWellUniqueId {
    String message() default "Well with the same Well ID already exist";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
