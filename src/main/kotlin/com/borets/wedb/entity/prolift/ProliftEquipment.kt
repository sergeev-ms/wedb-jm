package com.borets.wedb.entity.prolift

import com.haulmont.chile.core.annotations.NamePattern
import com.haulmont.cuba.core.entity.BaseUuidEntity
import java.math.BigDecimal
import io.jmix.core.metamodel.annotation.JmixEntity
import io.jmix.core.metamodel.annotation.InstanceName
import io.jmix.core.metamodel.annotation.JmixProperty

@JmixEntity(name = "wedb_ProliftEquipment")
open class ProliftEquipment : BaseUuidEntity() {
    @JmixProperty
    var number: Int? = null

    @JmixProperty
    @InstanceName
    var description: String? = null

    @JmixProperty
    var partNumber: String? = null

    @JmixProperty
    var qty: Int? = null

    @JmixProperty
    var od: String? = null

    @JmixProperty
    var length: BigDecimal? = null

    @JmixProperty
    var mass: BigDecimal? = null

    companion object {
        private const val serialVersionUID = 3406584885705920328L
    }
}