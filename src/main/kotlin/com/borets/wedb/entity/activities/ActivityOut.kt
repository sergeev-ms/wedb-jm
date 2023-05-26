package com.borets.wedb.entity.activities

import com.borets.wedb.entity.enums.ActivityType
import com.borets.wedb.entity.enums.WellRemovalReason
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.Column
import javax.persistence.Entity
import javax.persistence.PrimaryKeyJoinColumn
import javax.persistence.Table

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_ACTIVITY_OUT")
@Entity(name = "wedb_ActivityOut")
class ActivityOut : Activity() {
    @Column(name = "REASON")
    private var reason: Int? = null

    fun getReason(): WellRemovalReason? = reason?.let { WellRemovalReason.fromId(reason!!) }

    fun setReason(reason: WellRemovalReason?) {
        this.reason = reason?.id
    }

    override fun getActivityType(): ActivityType {
        return ActivityType.OUT
    }
}