package com.borets.wedb.constraints;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = UnitUniqueSerialValidator.class)
public @interface CheckUnitUniqueSerial {
    String message() default "Serial must be unique for Unit type";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
