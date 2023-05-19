package com.borets.wedb.entity

import com.borets.wedb.entity.enums.WellTubeSize
import com.haulmont.cuba.core.entity.StandardEntity
import io.jmix.core.metamodel.annotation.JmixEntity
import io.jmix.core.metamodel.annotation.JmixProperty
import io.jmix.core.metamodel.annotation.PropertyDatatype
import java.math.BigDecimal
import javax.persistence.*

@JmixEntity
@Table(name = "WEDB_WELL_TUBING_DETAIL", indexes = [
    Index(name = "IDX_WEDB_WELL_TUBING_DETAIL_WELL_GEOLOGY_FLUID", columnList = "WELL_GEOLOGY_FLUID_ID")
])
@Entity(name = "wedb_WellTubingDetail")
open class WellTubingDetail : StandardEntity() {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "WELL_GEOLOGY_FLUID_ID", nullable = false)
    var wellGeologyFluid: WellGeologyFluid? = null

    @Column(name = "ORDER_")
    var order: Int? = null


    @Column(name = "TUBE_SIZE", length = 50)
    private var tubeSize: String? = null

    @PropertyDatatype("Length")
    @JmixProperty
    @Column(name = "TUBE_LENGTH")
    var tubeLength: BigDecimal? = null

    fun getTubeSize(): WellTubeSize? = tubeSize?.let { WellTubeSize.fromId(it) }

    fun setTubeSize(tubeSize: WellTubeSize?) {
        this.tubeSize = tubeSize?.id
    }

    fun equalsApplicable(other: Any?): Boolean {
        if (this === other) return true
        if (other !is WellTubingDetail) return false

        if (order != other.order) return false
        if (tubeSize != other.tubeSize) return false
        if (tubeLength != other.tubeLength) return false

        return true
    }

    companion object {
        private const val serialVersionUID = -6776266072135386406L
    }
}