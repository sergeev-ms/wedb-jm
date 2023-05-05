package com.borets.wedb.constraints;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = ActivityUnitVisualCheckValidator.class)
public @interface CheckTrialUnitsVisualCheck {
    String message() default "{msg://com.borets.wedb.entity.activities/ActivityPull.ValidationMsg.VisualCheck}";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
