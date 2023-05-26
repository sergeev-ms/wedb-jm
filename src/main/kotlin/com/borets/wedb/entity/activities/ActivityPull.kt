package com.borets.wedb.entity.activities

import com.borets.wedb.constraints.CheckTrialUnitsVisualCheck
import com.borets.wedb.entity.Employee
import com.borets.wedb.entity.enums.ActivityPullReason
import com.borets.wedb.entity.enums.ActivityType
import io.jmix.core.metamodel.annotation.JmixEntity
import io.jmix.core.validation.group.UiCrossFieldChecks
import java.util.*
import javax.persistence.*

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_ACTIVITY_PULL", indexes = [Index(name = "IDX_WEDB_ACTIVITY_PULL_FS_TECHNICIAN", columnList = "FS_TECHNICIAN_ID")])
@Entity(name = "wedb\$ActivityPull")
@CheckTrialUnitsVisualCheck(groups = [UiCrossFieldChecks::class])
class ActivityPull : Activity() {
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "SENSOR_STOP_DATE")
    var sensorStopDate: Date? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "FAILURE_DATE")
    var failureDate: Date? = null

    @Column(name = "PULL_REASON")
    private var pullReason: Int? = null

    @Lob
    @Column(name = "PULL_COMMENT")
    var pullComment: String? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FS_TECHNICIAN_ID")
    var fsTechnician: Employee? = null

    fun getPullReason(): ActivityPullReason? = pullReason?.let { ActivityPullReason.fromId(pullReason!!) }

    fun setPullReason(pullReason: ActivityPullReason?) {
        this.pullReason = pullReason?.id
    }

    override fun getActivityType(): ActivityType {
        return ActivityType.PULL
    }
}