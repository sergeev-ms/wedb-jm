package com.borets.wedb.entity

import com.borets.wedb.entity.WellGeologyFluid
import com.borets.wedb.entity.enums.WellRemovalReason
import io.jmix.core.DeletePolicy
import io.jmix.core.Metadata
import io.jmix.core.entity.annotation.JmixGeneratedValue
import io.jmix.core.entity.annotation.OnDelete
import io.jmix.core.metamodel.annotation.Composition
import io.jmix.core.metamodel.annotation.JmixEntity
import io.jmix.core.metamodel.annotation.NumberFormat
import org.springframework.data.annotation.CreatedBy
import org.springframework.data.annotation.CreatedDate
import java.math.BigDecimal
import java.util.*
import javax.annotation.PostConstruct
import javax.persistence.*

@MappedSuperclass
@JmixEntity
open class WellSC : HasGeoCoordinates {
    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    var id: UUID? = null

    @Column(name = "WELL_API", nullable = false)
    var wellID: String? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COUNTRY_ID")
    var country: CountryExt? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SERVICE_FACILITY_ID")
    var serviceFacility: ServiceFacility? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CUSTOMER_ID")
    var customer: Customer? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "AREA_ID")
    var area: Area? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DISTRICT_ID")
    var district: District? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "BASIN_ID")
    var basin: Basin? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "OILFIELD_ID")
    var oilfield: Oilfield? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "RESERVOIR_ID")
    var reservoir: Reservoir? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PAD_ID")
    var pad: Pad? = null

    @Column(name = "WELL_NAME", nullable = false)
    var wellName: String? = null

    @Column(name = "IS_GEO_APPROX")
    var isGeoApprox: Boolean? = null

    @NumberFormat(pattern = "##0.################", decimalSeparator = ".")
    @Column(name = "WELL_COORDINATE_LATITUDE", precision = 19, scale = 16)
    var wellCoordinateLatitude: BigDecimal? = null

    @NumberFormat(pattern = "##0.################", decimalSeparator = ".")
    @Column(name = "WELL_COORDINATE_LONGITUDE", precision = 19, scale = 16)
    var wellCoordinateLongitude: BigDecimal? = null

    @JoinColumn(name = "GEOLOGY_FLUID_ID")
    @OneToOne(fetch = FetchType.LAZY)
    @OnDelete(DeletePolicy.CASCADE)
    @Composition
    var geologyFluid: WellGeologyFluid? = null

    @Temporal(TemporalType.DATE)
    @Column(name = "INSTALL_DATE")
    var installDate: Date? = null

    @Temporal(TemporalType.DATE)
    @Column(name = "REMOVAL_DATE")
    var removalDate: Date? = null

    @Column(name = "REMOVAL_REASON")
    protected var removalReason: Int? = null

    @Temporal(TemporalType.TIMESTAMP)
    @CreatedDate
    @Column(name = "CREATE_TS")
    var createdDate: Date? = null
        private set

    @CreatedBy
    @Column(name = "CREATED_BY", length = 50)
    var createdBy: String? = null
        private set


    fun getRemovalReason(): WellRemovalReason? = removalReason?.let { WellRemovalReason.fromId(removalReason) }

    fun setRemovalReason(removalReason: WellRemovalReason?) {
        this.removalReason = removalReason?.id
    }


    override fun getLatitude(): BigDecimal {
        return wellCoordinateLatitude!!
    }

    override fun getLongitude(): BigDecimal {
        return wellCoordinateLongitude!!
    }

    @PostConstruct
    fun postConstruct(metadata: Metadata) {
        geologyFluid = metadata.create(WellGeologyFluid::class.java)
    }

    companion object {
        private const val serialVersionUID = -3222184997848610317L
    }
}