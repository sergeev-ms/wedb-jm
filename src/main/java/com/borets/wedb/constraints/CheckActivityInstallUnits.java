package com.borets.wedb.constraints;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = ActivityUnitValidator.class)
public @interface CheckActivityInstallUnits {
    String message() default "{msg://com.borets.wedb.entity.activities/ActivityInstall.ValidationMsg.System}";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}