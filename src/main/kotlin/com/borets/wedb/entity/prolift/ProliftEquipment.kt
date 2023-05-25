package com.borets.wedb.entity.prolift

import com.haulmont.cuba.core.entity.BaseUuidEntity
import io.jmix.core.metamodel.annotation.InstanceName
import io.jmix.core.metamodel.annotation.JmixEntity
import java.math.BigDecimal

@JmixEntity(name = "wedb_ProliftEquipment")
open class ProliftEquipment : BaseUuidEntity() {
    var number: Int? = null

    @InstanceName
    var description: String? = null

    var partNumber: String? = null

    var qty: Int? = null

    var od: String? = null

    var length: BigDecimal? = null

    var mass: BigDecimal? = null


}