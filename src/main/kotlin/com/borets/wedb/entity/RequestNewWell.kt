package com.borets.wedb.entity

import com.borets.wedb.constraints.CheckWellUniqueId
import com.borets.wedb.entity.enums.WellFieldType
import io.jmix.core.metamodel.annotation.DependsOnProperties
import io.jmix.core.metamodel.annotation.InstanceName
import io.jmix.core.metamodel.annotation.JmixEntity
import io.jmix.core.validation.group.UiCrossFieldChecks
import javax.persistence.Entity

@JmixEntity
@CheckWellUniqueId(groups = [UiCrossFieldChecks::class])
@Entity(name = "wedb\$WellRequestNew")
class RequestNewWell : RequestWell() {

    override fun init() {
        super.init()
        geologyFluid!!.setFieldType(WellFieldType.LAND)
    }

    @InstanceName
    @DependsOnProperties("wellName", "wellID")
    fun getInstanceName(): String {
        return "$wellName ($wellID)"
    }

    companion object {
        private const val serialVersionUID = 8299555089958916703L
    }
}