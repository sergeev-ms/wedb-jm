package com.borets.wedb.constraints;

import com.borets.wedb.entity.RequestNewWell;
import com.google.common.base.Strings;
import com.haulmont.cuba.core.global.AppBeans;
import com.haulmont.cuba.core.global.DataManager;
import com.haulmont.cuba.core.global.View;
import io.jmix.core.common.util.ParamsMap;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class WellUniqueIdValidator implements ConstraintValidator<CheckWellUniqueId, RequestNewWell> {
    @Override
    public void initialize(CheckWellUniqueId constraintAnnotation) {

    }

    @Override
    public boolean isValid(RequestNewWell value, ConstraintValidatorContext context) {

        final DataManager dataManager = AppBeans.get(DataManager.class);
        String query = "select e from wedb$Well e where e.wellID = :wellId";

        final String wellId = value.getWellID();
        int count = 0;
        if (!Strings.isNullOrEmpty(wellId))
            count = dataManager.load(value.getClass())
                    .query(query)
                    .setParameters(ParamsMap.of("wellId", wellId))
                    .view(View.MINIMAL)
                    .list()
                    .size();

        return count == 0;
    }
}
