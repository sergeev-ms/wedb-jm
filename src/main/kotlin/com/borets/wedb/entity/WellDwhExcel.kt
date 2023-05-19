package com.borets.wedb.entity

import io.jmix.core.metamodel.annotation.JmixEntity
import io.jmix.core.metamodel.annotation.Store
import io.jmix.data.DbView
import java.util.*
import javax.persistence.*

@DbView
@JmixEntity
@Store(name = "wedb_utility")
@Table(name = "WELL_DWH_EXCEL")
@Entity(name = "wedb_WellDwhExcel")
open class WellDwhExcel {
    @Column(name = "API_NUMBER", length = 30)
    @Id
    var apiNumber: String? = null

    @Column(name = "API_WO_DASHES", length = 50)
    var apiWoDashes: String? = null

    @Column(name = "APPLICATION_TYPE", length = 50)
    var applicationType: String? = null

    @Column(name = "AREA", length = 50)
    var area: String? = null

    @Column(name = "BASIN_NAME", length = 50)
    var basinName: String? = null

    @Column(name = "CASING_SIZE", length = 10)
    var casingSize: String? = null

    @Column(name = "CASING_WEIGHT", length = 10)
    var casingWeight: String? = null

    @Column(name = "COUNTRY", length = 50)
    var country: String? = null

    @Column(name = "CUSTOMER", length = 50)
    var customer: String? = null

    @Column(name = "CUSTOMER_NAME", length = 30)
    var customerName: String? = null

    @Column(name = "DEPTH_GROUP", length = 10)
    var depthGroup: String? = null

    @Column(name = "DISTRICT", length = 50)
    var district: String? = null

    @Column(name = "FIELD_TYPE", length = 50)
    var fieldType: String? = null

    @Column(name = "GEOMETRY", length = 15)
    var geometry: String? = null

    @Column(name = "LATITUDE", length = 60)
    var latitude: String? = null

    @Column(name = "LENGTH")
    var length: Int? = null

    @Column(name = "LONGITUDE", length = 60)
    var longitude: String? = null

    @Column(name = "MD")
    var md: Int? = null

    @Column(name = "OILFIELD_NAME", length = 50)
    var oilfieldName: String? = null

    @Column(name = "OPEN_DATE")
    @Temporal(TemporalType.DATE)
    var openDate: Date? = null

    @Column(name = "PAD_NAME", length = 50)
    var padName: String? = null

    @Column(name = "RESERVOIR_NAME", length = 50)
    var reservoirName: String? = null

    @Column(name = "TOP_PERFS")
    var topPerfs: Int? = null

    @Column(name = "TUBE_SIZE", length = 10)
    var tubeSize: String? = null

    @Column(name = "TVD")
    var tvd: Int? = null

    @Column(name = "WELL_CLASS", length = 50)
    var wellClass: String? = null

    @Column(name = "WELL_NAME", length = 45)
    var wellName: String? = null
}