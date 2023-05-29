package com.borets.wedb.constraints;

import com.borets.wedb.AppBeans;
import com.borets.wedb.entity.RequestNewWell;
import com.google.common.base.Strings;
import io.jmix.core.DataManager;
import io.jmix.core.FetchPlan;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class WellUniqueIdValidator implements ConstraintValidator<CheckWellUniqueId, RequestNewWell> {

    @Override
    public boolean isValid(RequestNewWell value, ConstraintValidatorContext context) {

        final DataManager dataManager = AppBeans.getBean(DataManager.class);
        String query = "select e from wedb$Well e where e.wellID = :wellId";

        final String wellId = value.getWellID();
        int count = 0;
        if (!Strings.isNullOrEmpty(wellId))
            count = dataManager.load(value.getClass())
                    .query(query)
                    .parameter("wellId", wellId)
                    .fetchPlan(FetchPlan.INSTANCE_NAME)
                    .list()
                    .size();

        return count == 0;
    }
}
