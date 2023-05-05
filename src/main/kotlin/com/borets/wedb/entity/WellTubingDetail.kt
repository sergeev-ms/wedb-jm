package com.borets.wedb.entity

import com.borets.wedb.entity.enums.WellTubeSize
import com.haulmont.cuba.core.entity.StandardEntity
import java.math.BigDecimal
import javax.persistence.*
import io.jmix.core.metamodel.annotation.JmixEntity
import io.jmix.core.metamodel.annotation.JmixProperty

@JmixEntity
@Table(name = "WEDB_WELL_TUBING_DETAIL")
@Entity(name = "wedb_WellTubingDetail")
open class WellTubingDetail : StandardEntity() {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "WELL_GEOLOGY_FLUID_ID")
    var wellGeologyFluid: WellGeologyFluid? = null

    @Column(name = "ORDER_")
    var order: Int? = null


    @Column(name = "TUBE_SIZE")
    private var tubeSize: String? = null

    @JmixProperty
    @Column(name = "TUBE_LENGTH", precision = 19, scale = 2)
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