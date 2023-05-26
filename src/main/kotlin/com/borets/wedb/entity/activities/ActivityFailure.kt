package com.borets.wedb.entity.activities

import com.borets.wedb.entity.Employee
import com.borets.wedb.entity.enums.ActivityFailureReason
import com.borets.wedb.entity.enums.ActivityFailureType
import com.borets.wedb.entity.enums.ActivityType
import io.jmix.core.metamodel.annotation.JmixEntity
import java.util.*
import javax.persistence.*

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_ACTIVITY_FAILURE", indexes = [
    Index(name = "IDX_WEDB_ACTIVITY_FAILURE_FS_TECHNICIAN", columnList = "FS_TECHNICIAN_ID")
])
@Entity(name = "wedb\$ActivityFailure")
open class ActivityFailure : Activity() {
    @Column(name = "TYPE_")
    private var type: Int? = ActivityFailureType.FAILURE.id

    @Column(name = "REASON")
    private var reason: Int? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "SENSOR_STOP_DATE")
    var sensorStopDate: Date? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FS_TECHNICIAN_ID")
    var fsTechnician: Employee? = null

    @Column(name = "EHS_NUMBER")
    var ehsNumber: String? = null

    fun getType(): ActivityFailureType? = type?.let { ActivityFailureType.fromId(type!!) }

    fun setType(type: ActivityFailureType?) {
        this.type = type?.id
    }

    fun getReason(): ActivityFailureReason? = reason?.let { ActivityFailureReason.fromId(reason!!) }

    fun setReason(reason: ActivityFailureReason?) {
        this.reason = reason?.id
    }

    override fun getActivityType(): ActivityType {
        return ActivityType.FAILURE
    }
}