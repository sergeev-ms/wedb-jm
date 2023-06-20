package com.borets.wedb.constraints

import com.borets.wedb.AppBeans.Companion.getBean
import com.borets.wedb.entity.RequestNewWell
import com.borets.wedb.entity.Well
import io.jmix.core.DataManager
import io.jmix.core.FetchPlan
import javax.validation.ConstraintValidator
import javax.validation.ConstraintValidatorContext

class WellUniqueIdValidator : ConstraintValidator<CheckWellUniqueId, RequestNewWell> {
    override fun isValid(value: RequestNewWell, context: ConstraintValidatorContext): Boolean {
        val dataManager = getBean(DataManager::class.java)
        val query = "select e from wedb\$Well e where e.wellID = :wellId"
        val wellId = value.wellID
        var count = 0
        if (!wellId.isNullOrEmpty())
            count = dataManager.load(Well::class.java)
                .query(query)
                .parameter("wellId", wellId)
                .fetchPlan(FetchPlan.INSTANCE_NAME)
                .list()
                .size
        return count == 0
    }
}
