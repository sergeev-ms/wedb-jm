package com.borets.wedb.entity

import com.borets.wedb.entity.enums.WellCasingSize
import com.borets.wedb.entity.enums.WellCasingWeight
import com.haulmont.cuba.core.entity.StandardEntity
import io.jmix.core.metamodel.annotation.JmixEntity
import io.jmix.core.metamodel.annotation.PropertyDatatype
import java.math.BigDecimal
import javax.persistence.*

@JmixEntity
@Table(name = "WEDB_WELL_CASING_DETAIL", indexes = [
    Index(name = "IDX_WEDB_WELL_CASING_DETAIL_WELL_GEOLOGY_FLUID", columnList = "WELL_GEOLOGY_FLUID_ID")
])
@Entity(name = "wedb_WellCasingDetail")
open class WellCasingDetail : StandardEntity() {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "WELL_GEOLOGY_FLUID_ID", nullable = false)
    var wellGeologyFluid: WellGeologyFluid? = null

    @Column(name = "ORDER_")
    var order: Int? = null

    @Column(name = "CASING_SIZE", length = 50)
    private var casingSize: String? = null

    @Column(name = "CASING_WEIGHT", length = 50)
    private var casingWeight: String? = null

    @PropertyDatatype("Length")
    @Column(name = "CASING_LENGTH")
    var casingLength: BigDecimal? = null


    fun getCasingWeight(): WellCasingWeight? = casingWeight?.let { WellCasingWeight.fromId(it) }

    fun setCasingWeight(casingWeight: WellCasingWeight?) {
        this.casingWeight = casingWeight?.id
    }

    fun getCasingSize(): WellCasingSize? = casingSize?.let { WellCasingSize.fromId(it) }

    fun setCasingSize(casingSize: WellCasingSize?) {
        this.casingSize = casingSize?.id
    }

    fun equalsApplicable(other: Any?): Boolean {
        if (this === other) return true
        if (other !is WellCasingDetail) return false

        if (order != other.order) return false
        if (casingSize != other.casingSize) return false
        if (casingWeight != other.casingWeight) return false
        if (casingLength != other.casingLength) return false

        return true
    }

    companion object {
        private const val serialVersionUID = -6776266072135386406L
    }
}