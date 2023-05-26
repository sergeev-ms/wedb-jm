package com.borets.wedb.entity.activities

import com.borets.wedb.entity.DifaFailureGroup
import com.borets.wedb.entity.DifaFfUnit
import com.borets.wedb.entity.DifaImmediateCause
import com.borets.wedb.entity.DifaRootCause
import com.borets.wedb.entity.enums.ActivityType
import com.borets.wedb.entity.enums.DifaResponsibleParty
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.*

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_ACTIVITY_DIFA", indexes = [
    Index(name = "IDX_WEDB_ACTIVITY_DIFA_FF_UNIT", columnList = "FF_UNIT_ID"),
    Index(name = "IDX_WEDB_ACTIVITY_DIFA_FAILURE_GROUP", columnList = "FAILURE_GROUP_ID"),
    Index(name = "IDX_WEDB_ACTIVITY_DIFA_IMMEDIATE_CAUSE", columnList = "IMMEDIATE_CAUSE_ID"),
    Index(name = "IDX_WEDB_ACTIVITY_DIFA_ROOT_CAUSE", columnList = "ROOT_CAUSE_ID")])
@Entity(name = "wedb\$ActivityDIFA")
class ActivityDIFA : Activity() {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FF_UNIT_ID")
    var ffUnit: DifaFfUnit? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FAILURE_GROUP_ID")
    var failureGroup: DifaFailureGroup? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IMMEDIATE_CAUSE_ID")
    var immediateCause: DifaImmediateCause? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ROOT_CAUSE_ID")
    var rootCause: DifaRootCause? = null

    @Column(name = "RESPONSIBLE_PARTY")
    private var responsibleParty: Int? = null

    @Column(name = "DEFECT")
    var defect: Boolean? = null

    @Column(name = "EHS_NUMBER")
    var ehsNumber: String? = null

    fun getResponsibleParty(): DifaResponsibleParty? = responsibleParty?.let { DifaResponsibleParty.fromId(responsibleParty!!) }

    fun setResponsibleParty(responsibleParty: DifaResponsibleParty?) {
        this.responsibleParty = responsibleParty?.id
    }

    override fun getActivityType(): ActivityType {
        return ActivityType.DIFA
    }
}