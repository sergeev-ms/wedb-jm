package com.borets.wedb.entity.activities

import com.borets.wedb.constraints.CheckActivityContractDate
import com.borets.wedb.constraints.CheckActivityInstallUnits
import com.borets.wedb.entity.Employee
import com.borets.wedb.entity.WellGeologyFluid
import com.borets.wedb.entity.enums.*
import com.borets.wedb.entity.system.System
import com.haulmont.cuba.core.global.UserSessionSource
import io.jmix.core.DataManager
import io.jmix.core.DeletePolicy
import io.jmix.core.entity.annotation.OnDelete
import io.jmix.core.metamodel.annotation.*
import io.jmix.core.security.UserRepository
import io.jmix.core.validation.group.UiCrossFieldChecks
import io.jmix.data.impl.lazyloading.NotInstantiatedList
import java.math.BigDecimal
import javax.persistence.*

@JmixEntity
@CheckActivityInstallUnits(groups = [UiCrossFieldChecks::class])
@CheckActivityContractDate(groups = [UiCrossFieldChecks::class])
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_ACTIVITY_INSTALL", indexes = [
    Index(name = "IDX_WEDB_ACTIVITY_INSTALL_FS_TECHNICIAN", columnList = "FS_TECHNICIAN_ID"),
    Index(name = "IDX_WEDB_ACTIVITY_INSTALL_SPOOLER_TECHNICIAN", columnList = "SPOOLER_TECHNICIAN_ID"),
    Index(name = "IDX_WEDB_ACTIVITY_INSTALL_APP_ENGINEER", columnList = "APP_ENGINEER_ID"),
    Index(name = "IDX_WEDB_ACTIVITY_INSTALL_GEOLOGY_FLUID", columnList = "GEOLOGY_FLUID_ID")
])
@Entity(name = "wedb\$ActivityInstall")
open class ActivityInstall : Activity() {
    @JmixProperty
    @PropertyDatatype("Length")
    @Column(name = "SETTING_DEPTH")
    var settingDepth: BigDecimal? = null

    @Column(name = "DEVIATION_SETTING_DEPTH")
    var deviationSettingDepth: String? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FS_TECHNICIAN_ID")
    var fsTechnician: Employee? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SPOOLER_TECHNICIAN_ID")
    var spoolerTechnician: Employee? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "APP_ENGINEER_ID")
    var appEngineer: Employee? = null

    @NumberFormat(pattern = "######################")
    @Column(name = "TARGET_RUNLIFE")
    var targetRunLife: Int? = null

    @Column(name = "SYSTEM_TYPE")
    private var systemType: Int? = null

    @Column(name = "COMPLETION")
    private var completion: Int? = null

    @NumberFormat(pattern = "0.##", decimalSeparator = ".")
    @Column(name = "NPT", precision = 19, scale = 2)
    var npt: BigDecimal? = null

    @JoinColumn(name = "GEOLOGY_FLUID_ID")
    @OneToOne(fetch = FetchType.LAZY)
    @OnDelete(DeletePolicy.CASCADE)
    @Composition
    var geologyFluid: WellGeologyFluid? = null

    @NumberFormat(pattern = "0")
    @Column(name = "CURRENT_RUNLIFE")
    var currentRunlife: Int? = null

    @Column(name = "IS_RUNNING")
    var isRunning : Boolean? = false

//    @OneToMany(mappedBy = "rootActivity")
//    var commissionings: MutableList<ActivityCommissioning> = NotInstantiatedList()
//
//    @OneToMany(mappedBy = "rootActivity")
//    var failures: MutableList<ActivityFailure> = NotInstantiatedList()
//
//    @OneToMany(mappedBy = "rootActivity")
//    var pulls: MutableList<ActivityPull> = NotInstantiatedList()

    @Column(name = "INSTALL_TYPE")
    private var installType: Int? = null

    fun getInstallType(): InstallType? = installType?.let { InstallType.fromId(installType!!) }

    fun setInstallType(installType: InstallType?) {
         this.installType = installType?.id
    }

    fun getSystemType(): ActivityInstallSystemType? = systemType?.let { ActivityInstallSystemType.fromId(systemType!!) }

    fun setSystemType(systemType: ActivityInstallSystemType?) {
        this.systemType = systemType?.id
    }

    fun getCompletion(): ActivityInstallCompletionType? = completion?.let { ActivityInstallCompletionType.fromId(completion!!) }

    fun setCompletion(completion: ActivityInstallCompletionType?) {
        this.completion = completion?.id
    }

    override fun initItem(userSessionSource: UserSessionSource, dataManager: DataManager, userRepository: UserRepository) {
        super.initItem(userSessionSource, dataManager, userRepository)
        geologyFluid = dataManager.create(WellGeologyFluid::class.java).apply {
            this.setEnergySource(WellEnergySource.GRID)
            this.setFieldType(WellFieldType.LAND)
        }
        super.system = dataManager.create(System::class.java)
    }

    override fun getActivityType(): ActivityType {
        return ActivityType.INSTALL
    }

}