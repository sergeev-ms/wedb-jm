package com.borets.wedb.entity.newtech

import com.borets.addons.pna.entity.Part
import com.borets.wedb.AppBeans
import com.borets.wedb.entity.CountryExt
import com.borets.wedb.entity.User
import com.borets.wedb.entity.ft.FieldTrial
import com.borets.wedb.entity.units.Unit
import com.haulmont.cuba.core.entity.StandardEntity
import com.haulmont.cuba.core.global.UserSessionSource
import io.jmix.core.*
import io.jmix.core.metamodel.annotation.DependsOnProperties
import io.jmix.core.metamodel.annotation.InstanceName
import io.jmix.core.metamodel.annotation.JmixEntity
import io.jmix.core.metamodel.annotation.JmixProperty
import io.jmix.data.DdlGeneration
import java.time.Instant
import java.time.temporal.ChronoUnit
import java.util.*
import javax.annotation.PostConstruct
import javax.persistence.*
import javax.persistence.Entity

@DdlGeneration(unmappedConstraints = ["FK_WEDB_TRACKER_ON_PART", "IDX_WEDB_TRACKER_PART"])
@JmixEntity
@Table(name = "WEDB_TRACKER", indexes = [
    Index(name = "IDX_WEDB_TRACKER_COUNTRY", columnList = "COUNTRY_ID"),
    Index(name = "IDX_WEDB_TRACKER_TECH_TYPE", columnList = "TECH_TYPE_ID"),
    Index(name = "IDX_WEDB_TRACKER_PART", columnList = "PART_ID"),
    Index(name = "IDX_WEDB_TRACKER_UNIT", columnList = "UNIT_ID"),
    Index(name = "IDX_WEDB_TRACKER_AUTHOR", columnList = "AUTHOR_ID"),
    Index(name = "IDX_WEDB_TRACKER_FIELD_TRIAL", columnList = "FIELD_TRIAL_ID")
])
@Entity(name = "wedb_Tracker")
open class Tracker : StandardEntity() {
    @Column(name = "NUMBER_", length = 20)
    var number: String? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COUNTRY_ID")
    var country: CountryExt? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TECH_TYPE_ID")
    var techType: TechType? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PART_ID")
    var part: Part? = null

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "UNIT_ID")
    var unit: Unit? = null

    @Column(name = "RFQ_NUMBER")
    var rfqNumber: String? = null

    @Column(name = "STATUS")
    private var status : Int? = TrackerStatus.ORDERED.id

    @Column(name = "WELL_SELECTED")
    var wellSelected: Boolean? = false

    @Column(name = "WELL_ID")
    var wellId: String? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "PO_DATE")
    var poDate: Date? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "EXW_PLANNED_DATE")
    var exwPlannedDate: Date? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "EXW_ACTUAL_DATE")
    var exwActualDate: Date? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ESTIMATED_SHIP_DATE")
    var estimatedShipDate: Date? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CONFIRMED_SHIP_DATE")
    var confirmedShipDate: Date? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ESTIMATED_ARRIVAL_DATE")
    var estimatedArrivalDate: Date? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ACTUAL_ARRIVAL")
    var actualArrival: Date? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ESTIMATE_INSTALL_DATE")
    var estimateInstallDate: Date? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ACTUAL_INSTALL_DATE")
    var actualInstallDate: Date? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "INFO_UPDATED")
    var infoUpdated: Date? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "AUTHOR_ID")
    var author: User? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FIELD_TRIAL_ID")
    var fieldTrial: FieldTrial? = null

    @Column(name = "IS_HISTORICAL")
    var isHistorical : Boolean? = false

    @JmixProperty
    @DependsOnProperties("infoUpdated")
    fun getInfoUpdatedDays(): Int? {
        return getDaysBetween(infoUpdated, null, true)
    }
    @JmixProperty
    @DependsOnProperties("exwPlannedDate", "exwActualDate")
    fun getDiscrepancy(): Int? {
        return getDaysBetween(exwPlannedDate, exwActualDate)
    }

    @JmixProperty
    @DependsOnProperties("poDate", "exwActualDate")
    fun getManufacturedDays(): Int? {
        return getDaysBetween(poDate, exwActualDate, true)
    }

    @JmixProperty
    @DependsOnProperties("confirmedShipDate", "actualArrival")
    fun getShipmentDays(): Int? {
        return getDaysBetween(confirmedShipDate, actualArrival, true)
    }

    @JmixProperty
    @DependsOnProperties("estimatedArrivalDate", "actualArrival")
    fun getShipmentDiscrepancy(): Int? {
        return getDaysBetween(estimatedArrivalDate, actualArrival)
    }

    @JmixProperty
    @DependsOnProperties("actualArrival", "actualInstallDate")
    fun getShelfLife(): Int? {
        return getDaysBetween(actualArrival, actualInstallDate, true)
    }

    private fun getDaysBetween(date1: Date?, date2: Date?, calculateWithCurrentDate: Boolean): Int {
        val endDate : Date? =
                if (date2 == null && calculateWithCurrentDate)
                    AppBeans.getBean(TimeSource::class.java).currentTimestamp()
                else date2

        return if (date1 != null && endDate != null)
            ChronoUnit.DAYS
                    .between(Instant.ofEpochMilli(date1.time), Instant.ofEpochMilli(endDate.time))
                    .toInt()
        else 0
    }

    private fun getDaysBetween(date1: Date?, date2: Date?): Int {
        return getDaysBetween(date1, date2, false)
    }

    @InstanceName
    @DependsOnProperties("number")
    fun getInstanceName(): String {
        val messageTools = AppBeans.getBean(MessageTools::class.java)
        val metadata = AppBeans.getBean(Metadata::class.java)
        val isNew = AppBeans.getBean(EntityStates::class.java).isNew(this)
        val message = messageTools.getEntityCaption(metadata.getClass(this.javaClass))
        return if (isNew) message else "$message $number"
    }

    fun getStatus() : TrackerStatus? {
        return status?.let { TrackerStatus.fromId(status!!) }
    }
    fun setStatus(status: TrackerStatus?) {
        this.status = status?.id
    }
    @PostConstruct
    fun postConstruct(dataManager: DataManager, userSessionSource: UserSessionSource) {
        dataManager.load(CountryExt::class.java)
                .all()
                .optional()
                .ifPresent { country: CountryExt? -> this.country = country }
        if (userSessionSource.checkCurrentUserSession()) {
            val user = userSessionSource.userSession.user as User
            author = user
        }
    }

    companion object {
        private const val serialVersionUID = -6097486578495175676L
    }
}