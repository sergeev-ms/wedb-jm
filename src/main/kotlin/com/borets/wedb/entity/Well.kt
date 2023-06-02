package com.borets.wedb.entity

import com.borets.wedb.entity.activities.ActivityInstall
import com.borets.wedb.entity.enums.WellStatus
import com.borets.wedb.entity.system.System
import io.jmix.core.annotation.DeletedBy
import io.jmix.core.annotation.DeletedDate
import io.jmix.core.metamodel.annotation.*
import io.jmix.data.impl.lazyloading.NotInstantiatedList
import io.jmix.maps.Geometry
import io.jmix.maps.utils.GeometryUtils
import org.locationtech.jts.geom.Point
import org.springframework.data.annotation.LastModifiedBy
import org.springframework.data.annotation.LastModifiedDate
import java.util.*
import javax.annotation.PostConstruct
import javax.persistence.*

@JmixEntity
@Table(name = "WEDB_WELL", indexes = [
    Index(name = "IDX_WEDB_WELL_COUNTRY", columnList = "COUNTRY_ID"),
    Index(name = "IDX_WEDB_WELL_CUSTOMER", columnList = "CUSTOMER_ID"),
    Index(name = "IDX_WEDB_WELL_ON_AREA", columnList = "AREA_ID"),
    Index(name = "IDX_WEDB_WELL_ON_BASIN", columnList = "BASIN_ID"),
    Index(name = "IDX_WEDB_WELL_ON_DISTRICT", columnList = "DISTRICT_ID"),
    Index(name = "IDX_WEDB_WELL_ON_OILFIELD", columnList = "OILFIELD_ID"),
    Index(name = "IDX_WEDB_WELL_ON_PAD", columnList = "PAD_ID"),
    Index(name = "IDX_WEDB_WELL_ON_RESERVOIR", columnList = "RESERVOIR_ID"),
    Index(name = "IDX_WEDB_WELL_SERVICE_FACILITY", columnList = "SERVICE_FACILITY_ID")
])
@Entity(name = "wedb\$Well")
open class Well : WellSC() {

    @OrderBy("activityDate DESC, createTs DESC")
    @OneToMany(mappedBy = "well")
    var activityLog: MutableList<ActivityLog>? = NotInstantiatedList()

    @OneToMany(mappedBy = "well")
    var installs: MutableList<ActivityInstall>? = NotInstantiatedList()

    @Column(name = "STATUS")
    private var status: Int? = null

    @Column(name = "EXTERNAL_ID")
    var externalId: String? = null

    @Version
    @Column(name = "VERSION", nullable = false)
    var version: Int? = null

    @LastModifiedDate
    @Column(name = "UPDATE_TS")
    var updateTs: Date? = null

    @LastModifiedBy
    @Column(name = "UPDATED_BY", length = 50)
    var updatedBy: String? = null

    @DeletedDate
    @Column(name = "DELETE_TS")
    var deleteTs: Date? = null

    @DeletedBy
    @Column(name = "DELETED_BY", length = 50)
    var deletedBy: String? = null

    @OneToMany(mappedBy = "well")
    var systems: MutableList<System> = NotInstantiatedList()

    @JmixProperty
    @Transient
    @DependsOnProperties("wellCoordinateLatitude", "wellCoordinateLongitude")
    @Geometry
    @PropertyDatatype("geoPoint")
    var location: Point? = null
        get() {
            return if (wellCoordinateLatitude != null && wellCoordinateLongitude != null) {
                GeometryUtils.createPoint(wellCoordinateLongitude!!.toDouble(), wellCoordinateLatitude!!.toDouble())
            } else null
        }
        private set

    @InstanceName
    @DependsOnProperties("wellName", "wellID")
    fun getInstanceName(): String {
        return "$wellName ($wellID)"
    }

    @PostConstruct
    protected fun init() {
        setStatus(WellStatus.READY)
    }

    override fun getGeoMarkerPath(): String {
        return wellStatusMarkerMap[getStatus()]!!
    }

    fun setStatus(status: WellStatus?) {
        this.status = status?.id
    }

    fun getStatus(): WellStatus? = status?.let { WellStatus.fromId(it) }

    companion object {
        private const val serialVersionUID = -8502437265782840040L
        private val wellStatusMarkerMap = mapOf(
                WellStatus.READY to "VAADIN/images/marker-dot-grey-25.png",
                WellStatus.INSTALLED to "VAADIN/images/marker-dot-yellow-25.png",
                WellStatus.RUNNING to "VAADIN/images/marker-dot-green-25.png",
                WellStatus.OUT to "VAADIN/images/marker-dot-purple-25.png")
        val attributeNamesToCopy: List<String>
            get() = listOf("wellID", "country", "customer", "serviceFacility", "area", "district",
                    "basin", "oilfield", "reservoir", "pad", "wellName", "wellCoordinateLatitude",
                    "wellCoordinateLongitude", "isGeoApprox", "removalDate", "removalReason")
    }
}