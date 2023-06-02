package com.borets.wedb.entity

import com.haulmont.cuba.core.entity.BaseUuidEntity
import io.jmix.core.annotation.DeletedBy
import io.jmix.core.annotation.DeletedDate
import io.jmix.core.metamodel.annotation.*
import io.jmix.maps.Geometry
import io.jmix.maps.utils.GeometryUtils
import org.locationtech.jts.geom.Point
import org.springframework.data.annotation.CreatedBy
import org.springframework.data.annotation.CreatedDate
import java.math.BigDecimal
import java.util.*
import javax.persistence.*
import javax.validation.constraints.DecimalMax
import javax.validation.constraints.DecimalMin

@JmixEntity
@Table(name = "WEDB_SERVICE_FACILITY")
@Entity(name = "wedb\$ServiceFacility")
open class ServiceFacility : BaseUuidEntity(), HasGeoCoordinates {
    @InstanceName
    @Column(name = "NAME")
    var name: String? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COUNTRY_ID")
    var country: CountryExt? = null

    @NumberFormat(pattern = "##0.################", decimalSeparator = ".")
    @Column(name = "COORDINATE_LATITUDE", precision = 19, scale = 16)
    @DecimalMax(message = "Latitude can`t be grater then 90.", value = "90")
    @DecimalMin(message = "Latitude can`t be less then -90.", value = "-90")
    var coordinateLatitude: BigDecimal? = null

    @NumberFormat(pattern = "##0.################", decimalSeparator = ".")
    @Column(name = "COORDINATE_LONGITUDE", precision = 19, scale = 16)
    @DecimalMax(message = "Longitude can`t be grater then 180.", value = "180")
    @DecimalMin(message = "Longitude can`t be less then -180.", value = "-180")
    var coordinateLongitude: BigDecimal? = null

    @Column(name = "SHOW_ON_MAP")
    var showOnMap: Boolean? = false

    @CreatedDate
    @Column(name = "CREATE_TS")
    var createTs: Date? = null

    @CreatedBy
    @Column(name = "CREATED_BY", length = 50)
    var createdBy: String? = null

    @DeletedDate
    @Column(name = "DELETE_TS")
    var deleteTs: Date? = null

    @DeletedBy
    @Column(name = "DELETED_BY", length = 50)
    var deletedBy: String? = null


    override fun getLatitude(): BigDecimal? {
        return coordinateLatitude
    }

    override fun getLongitude(): BigDecimal? {
        return coordinateLongitude
    }

    override fun getGeoMarkerPath(): String? {
        return GEO_MARKER_PATH
    }

    @JmixProperty
    @Transient
    @DependsOnProperties("coordinateLatitude", "coordinateLongitude")
    @Geometry
    @PropertyDatatype("geoPoint")
    var location: Point? = null
        get() {
            return if (coordinateLatitude != null && coordinateLongitude != null) {
                GeometryUtils.createPoint(coordinateLongitude!!.toDouble(), coordinateLatitude!!.toDouble())
            } else null
        }
        private set

    companion object {
        private const val serialVersionUID = 104333885381295269L
        const val GEO_MARKER_PATH = "VAADIN/images/spanner2.png"
    }
}