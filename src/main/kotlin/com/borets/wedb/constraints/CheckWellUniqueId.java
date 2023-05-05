package com.borets.wedb.constraints;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = WellUniqueIdValidator.class)
public @interface CheckWellUniqueId {
    String message() default "Well with the same Well ID already exist";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
