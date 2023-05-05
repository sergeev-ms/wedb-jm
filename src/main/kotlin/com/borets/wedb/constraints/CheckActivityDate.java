package com.borets.wedb.constraints;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = ActivityDateValidator.class)
public @interface CheckActivityDate {
    String message() default "{msg://com.borets.wedb.entity.activities/ActivityInstall.ValidationMsg.Date}";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}