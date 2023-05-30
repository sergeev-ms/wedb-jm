package com.borets.wedb.entity.system

import com.borets.wedb.entity.*
import com.borets.wedb.entity.activities.*
import com.borets.wedb.entity.enums.*
import com.haulmont.cuba.core.entity.StandardEntity
import com.haulmont.cuba.core.entity.annotation.PublishEntityChangedEvents
import io.jmix.core.DeletePolicy
import io.jmix.core.entity.annotation.Listeners
import io.jmix.core.entity.annotation.OnDelete
import io.jmix.core.metamodel.annotation.*
import io.jmix.data.impl.lazyloading.NotInstantiatedList
import java.util.*
import javax.annotation.PostConstruct
import javax.persistence.*

@JmixEntity
@PublishEntityChangedEvents
@Listeners("wedb_SystemEntityListener")
@Table(name = "WEDB_SYSTEM", indexes = [
    Index(name = "IDX_WEDB_SYSTEM_COUNTRY", columnList = "COUNTRY_ID"),
    Index(name = "IDX_WEDB_SYSTEM_PUMP_SERIES", columnList = "PUMP_SERIES_ID"),
    Index(name = "IDX_WEDB_SYSTEM_PUMP_FLOWRATE", columnList = "PUMP_FLOWRATE_ID"),
    Index(name = "IDX_WEDB_SYSTEM_PUMP_SERIES_TAPER", columnList = "PUMP_SERIES_TAPER_ID"),
    Index(name = "IDX_WEDB_SYSTEM_PUMP_FLOWRATE_TAPPER", columnList = "PUMP_FLOWRATE_TAPPER_ID"),
    Index(name = "IDX_WEDB_SYSTEM_MOTOR_SERIES", columnList = "MOTOR_SERIES_ID"),
    Index(name = "IDX_WEDB_SYSTEM_WELL", columnList = "WELL_ID"),
    Index(name = "IDX_WEDB_SYSTEM_INSTALL", columnList = "INSTALL_ID"),
    Index(name = "IDX_WEDB_SYSTEM_COMMISSIONING", columnList = "COMMISSIONING_ID"),
    Index(name = "IDX_WEDB_SYSTEM_FAILURE", columnList = "FAILURE_ID"),
    Index(name = "IDX_WEDB_SYSTEM_PULL", columnList = "PULL_ID"),
    Index(name = "IDX_WEDB_SYSTEM_OUT", columnList = "OUT_ID")
])
@Entity(name = "wedb_System")
open class System : StandardEntity() {
    @InstanceName
    @Column(name = "TITLE")
    var title: String? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COUNTRY_ID")
    var country: CountryExt? = null

    @JmixProperty
    @Column(name = "STATUS")
    private var status: Int? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DATE_INSTALL")
    var dateInstall: Date? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DATE_COMMISSIONING")
    var dateCommissioning: Date? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DATE_FAILURE")
    var dateFailure: Date? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DATE_PULL")
    var datePull: Date? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DATE_OUT")
    var dateOut: Date? = null

    @Composition
    @OnDelete(DeletePolicy.CASCADE)
    @OneToMany(mappedBy = "system")
    @OrderBy("order")
    var systemUnits: MutableList<SystemUnit> = NotInstantiatedList()

    @OneToMany(mappedBy = "system")
    var activities: MutableCollection<Activity> = NotInstantiatedList()

    @OneToMany(mappedBy = "system")
    var activityLog: MutableList<ActivityLog> = NotInstantiatedList()

    @Composition
    @OnDelete(DeletePolicy.CASCADE)
    @OneToMany(mappedBy = "system")
    var completionTools: MutableList<CompletionTool> = NotInstantiatedList()

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PUMP_SERIES_ID")
    var pumpSeries: PumpSize? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PUMP_FLOWRATE_ID")
    var pumpFlowrate: PumpFlowrate? = null

    @Column(name = "STAGE_QNTY")
    var stageQnty: Int? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PUMP_SERIES_TAPER_ID")
    var pumpSeriesTaper: PumpSize? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PUMP_FLOWRATE_TAPPER_ID")
    var pumpFlowrateTapper: PumpFlowrate? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MOTOR_SERIES_ID")
    var motorSeries: MotorSize? = null

    @Column(name = "MOTOR_TYPE", length = 10)
    protected var motorType: String? = null

    @Column(name = "TOTAL_MOTOR_POWER")
    var totalMotorPower: Int? = null

    @Column(name = "TOTAL_SEPARATOR_COUNT")
    var totalSeparatorCount: Int? = null

    @Column(name = "TOTAL_SEAL_COUNT")
    var totalSealCount: Int? = null

    @Column(name = "CABLE_NUM_SPLICES")
    var cableNumSplices: Int? = null

    @Column(name = "TYPE_")
    protected var type: String? = null

    @Column(name = "PUMP_ASSEMBLY_TYPE")
    protected var pumpAssemblyType: String? = null

    @Column(name = "SEAL_LOADING_CAPABILITY", length = 50)
    protected var sealLoadingCapability: String? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "WELL_ID")
    var well: Well? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "INSTALL_ID")
    var install: ActivityInstall? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COMMISSIONING_ID")
    var commissioning: ActivityCommissioning? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FAILURE_ID")
    var failure: ActivityFailure? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PULL_ID")
    var pull: ActivityPull? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "OUT_ID")
    var out: ActivityOut? = null

    @Column(name = "FAIL_REASON")
    private var failReason: Int? = null

    @Column(name = "PULL_REASON")
    private var pullReason: Int? = null

    @Column(name = "TEST_WELL")
    var testWell: Boolean? = false

//    @DependsOnProperties("dateInstall", "dateCommissioning", "dateFailure", "datePull", "dateOut")
    @JmixProperty
    @Transient
    var rl: SystemRunlife? = null

    @DependsOnProperties("dateInstall", "dateCommissioning", "dateFailure", "datePull")
    @JmixProperty
    @Transient
    var crl: Int? = null

    @DependsOnProperties("dateFailure", "datePull")
    @Temporal(TemporalType.DATE)
    @JmixProperty
    fun getDateStop(): Date? {
        return dateFailure ?: datePull
    }

    fun getType(): SystemType? = type?.let{ SystemType.fromId(type!!) }
    fun setType(type: SystemType?) {
        this.type = type?.id
    }

    fun getSealLoadingCapability(): MotorSealLoadCapability? =
            sealLoadingCapability?.let { MotorSealLoadCapability.fromId(sealLoadingCapability!!) }

    fun setSealLoadingCapability(sealLoadingCapability: MotorSealLoadCapability?) {
        this.sealLoadingCapability = sealLoadingCapability?.id
    }

    fun getMotorType(): MotorType? = motorType?.let { MotorType.fromId(motorType!!) }

    fun setMotorType(motorType: MotorType?) {
        this.motorType = motorType?.id
    }

    fun getPumpAssemblyType(): PumpAssemblyType? =
            pumpAssemblyType?.let { PumpAssemblyType.fromId(pumpAssemblyType!!) }

    fun setPumpAssemblyType(pumpAssemblyType: PumpAssemblyType?) {
        this.pumpAssemblyType = pumpAssemblyType?.id
    }

    fun setStatus(status: SystemStatus?) {
        this.status = status?.id
    }

    fun getStatus(): SystemStatus? = status?.let { SystemStatus.fromId(it) }

    fun setFailReason(failReason: ActivityFailureReason?) {
        this.failReason = failReason?.id
    }

    fun getFailReason(): ActivityFailureReason? = failReason?.let { ActivityFailureReason.fromId(it) }

    fun setPullReason(pullReason: ActivityPullReason?) {
        this.pullReason = pullReason?.id
    }

    fun getPullReason(): ActivityPullReason? = pullReason?.let { ActivityPullReason.fromId(it) }

    @PostConstruct
    fun init() {
        totalSealCount = 0
        totalSeparatorCount = 0
        cableNumSplices = 0
        setStatus(SystemStatus.READY)
    }
}