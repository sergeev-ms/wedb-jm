package com.borets.wedb.entity

import com.borets.wedb.entity.activities.Activity
import com.borets.wedb.entity.enums.ActivityType
import com.borets.wedb.entity.enums.UnitCondition
import com.borets.wedb.entity.system.System
import com.borets.wedb.entity.units.Unit
import com.haulmont.cuba.core.entity.StandardEntity
import io.jmix.core.DeletePolicy
import io.jmix.core.entity.annotation.OnDelete
import io.jmix.core.metamodel.annotation.DependsOnProperties
import io.jmix.core.metamodel.annotation.InstanceName
import io.jmix.core.metamodel.annotation.JmixEntity
import java.util.*
import javax.persistence.*

@JmixEntity
@Table(name = "WEDB_ACTIVITY_LOG", indexes = [
    Index(name = "IDX_WEDB_ACTIVITY_LOG_ACTIVITY", columnList = "ACTIVITY_ID"),
    Index(name = "IDX_WEDB_ACTIVITY_LOG_INITIAL_ACTIVITY", columnList = "INITIAL_ACTIVITY_ID"),
    Index(name = "IDX_WEDB_ACTIVITY_LOG_UNIT", columnList = "UNIT_ID"),
    Index(name = "IDX_WEDB_ACTIVITY_LOG_WELL", columnList = "WELL_ID"),
    Index(name = "IDX_WEDB_ACTIVITY_LOG_SYSTEM", columnList = "SYSTEM_ID")
])
@Entity(name = "wedb\$ActivityLog")
open class ActivityLog : StandardEntity() {
    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(DeletePolicy.UNLINK)
    @JoinColumn(name = "ACTIVITY_ID")
    var activity: Activity? = null

    @Column(name = "ACTIVITY_DATE")
    @Temporal(TemporalType.DATE)
    var activityDate: Date? = null

    @Column(name = "ACTIVITY_TYPE", length = 50)
    protected var activityType: String? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "INITIAL_ACTIVITY_ID")
    var initialActivity: Activity? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "UNIT_ID")
    var unit: Unit? = null

    @Column(name = "UNIT_CONDITION", length = 50)
    protected var unitCondition: String? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "WELL_ID")
    var well: Well? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SYSTEM_ID")
    var system: System? = null
    fun setUnitCondition(unitCondition: UnitCondition?) {
        this.unitCondition = unitCondition?.id
    }

    fun getUnitCondition(): UnitCondition? = unitCondition?.let { UnitCondition.fromId(unitCondition!!) }

    fun setActivityType(activityType: ActivityType?) {
        this.activityType = activityType?.id
    }

    fun getActivityType(): ActivityType? = activityType?.let { ActivityType.fromId(activityType!!) }

    @get:InstanceName
    @get:DependsOnProperties("activityType", "unit")
    val instanceName: String
        get() = String.format("%s (%s)", activityType, unit)

    companion object {
        private const val serialVersionUID = 2820139996397341501L
    }
}
