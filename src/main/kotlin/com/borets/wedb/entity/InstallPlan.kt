package com.borets.wedb.entity

import com.borets.wedb.entity.activities.ActivityInstall
import com.borets.wedb.entity.enums.InstallPlanStatus
import com.borets.wedb.entity.enums.InstallTypePlan
import com.borets.wedb.entity.enums.UnitDriveType
import com.haulmont.cuba.core.entity.StandardEntity
import io.jmix.core.metamodel.annotation.DependsOnProperties
import io.jmix.core.metamodel.annotation.InstanceName
import io.jmix.core.metamodel.annotation.JmixEntity
import java.util.*
import javax.persistence.*

@JmixEntity
@Table(name = "WEDB_INSTALL_PLAN", indexes = [
    Index(name = "IDX_WEDB_INSTALL_PLAN_WELL", columnList = "WELL_ID"),
    Index(name = "IDX_WEDB_INSTALL_PLAN_OILFIELD", columnList = "OILFIELD_ID"),
    Index(name = "IDX_WEDB_INSTALL_PLAN_CUSTOMER", columnList = "CUSTOMER_ID"),
    Index(name = "IDX_WEDB_INSTALL_PLAN_INSTALL", columnList = "INSTALL_ID")])
@Entity(name = "wedb_InstallPlan")
class InstallPlan : StandardEntity() {
    @Column(name = "NAME")
    var name: String? = null

    @Column(name = "IS_ALL_DAY")
    var isAllDay: Boolean? = true

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "WELL_ID")
    var well: Well? = null

    @Column(name = "WELL_NAME")
    var wellName: String? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "OILFIELD_ID")
    var oilfield: Oilfield? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CUSTOMER_ID")
    var customer: Customer? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "START_DATE")
    var startDate: Date? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "END_DATE")
    var endDate: Date? = null

    @Column(name = "INSTALL_TYPE")
    private var installType: Int? = InstallTypePlan.DOWNHOLE.id

    @Column(name = "DRIVE_TYPE")
    private var driveType: Int? = null

    @Column(name = "STATUS")
    private var status: Int? = InstallPlanStatus.DESIGN_IN_PROGRESS.id

    @Column(name = "STYLE_NAME")
    var styleName: String? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "INSTALL_ID")
    var install: ActivityInstall? = null

    @Column(name = "HOIST")
    var hoist: String? = null
    fun getStatus(): InstallPlanStatus? = status?.let { InstallPlanStatus.fromId(status!!) }

    fun setStatus(status: InstallPlanStatus?) {
        this.status = status?.id
    }

    fun getDriveType(): UnitDriveType? = driveType?.let { UnitDriveType.fromId(driveType!!) }

    fun setDriveType(driveType: UnitDriveType?) {
        this.driveType = driveType?.id
    }

    fun getInstallType(): InstallTypePlan? = installType?.let { InstallTypePlan.fromId(installType!!) }

    fun setInstallType(installType: InstallTypePlan?) {
        this.installType = installType?.id
    }

    @InstanceName
    @DependsOnProperties("well", "startDate")
    fun getInstanceName(): String {
        return String.format("%s (%s)", well, startDate)
    }
}