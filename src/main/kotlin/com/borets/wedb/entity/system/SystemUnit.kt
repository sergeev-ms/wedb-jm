package com.borets.wedb.entity.system

import com.borets.wedb.entity.enums.UnitCondition
import com.borets.wedb.entity.enums.UnitOwner
import com.borets.wedb.entity.enums.UnitTestingResult
import com.borets.wedb.entity.enums.UnitVisualCheck
import com.borets.wedb.entity.units.Unit
import com.haulmont.cuba.core.entity.StandardEntity
import io.jmix.core.metamodel.annotation.JmixEntity
import io.jmix.core.metamodel.annotation.JmixProperty
import javax.annotation.PostConstruct
import javax.persistence.*

@JmixEntity
@Table(name = "WEDB_SYSTEM_UNIT", indexes = [
    Index(name = "IDX_WEDB_SYSTEM_UNIT_UNIT", columnList = "UNIT_ID"),
    Index(name = "IDX_WEDB_SYSTEM_UNIT_SYSTEM", columnList = "SYSTEM_ID")
])
@Entity(name = "wedb_SystemUnit")
open class SystemUnit : StandardEntity() {
    @Column(name = "ORDER_")
    var order: Int? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "UNIT_ID")
    var unit: Unit? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SYSTEM_ID")
    var system: System? = null

    @JmixProperty
    @Column(name = "CONDITION_", length = 50)
    private var condition: String? = null

    @JmixProperty
    @Column(name = "OWNER")
    private var owner: Int? = null

    @Column(name = "IS_TESTED")
    var isTested: Boolean? = null

    @JmixProperty
    @Column(name = "TESTING_RESULT")
    private var testingResult: Int? = null

    @JmixProperty
    @Column(name = "VISUAL_CHECK")
    private var visualCheck: Int? = null

    @Column(name = "DISMANTLED")
    var dismantled: Boolean? = null

    @Column(name = "FAILED")
    var failed: Boolean? = null

    @Column(name = "FIRST_FAILED")
    var firstFailed: Boolean? = null

    @Column(name = "TRIAL")
    var trial: Boolean? = false

    fun getVisualCheck(): UnitVisualCheck? = visualCheck?.let { UnitVisualCheck.fromId(visualCheck!!) }

    fun setVisualCheck(visualCheck: UnitVisualCheck?) {
        this.visualCheck = visualCheck?.id
    }

    fun getTestingResult(): UnitTestingResult? = testingResult?.let { UnitTestingResult.fromId(testingResult!!) }

    fun setTestingResult(testingResult: UnitTestingResult?) {
        this.testingResult = testingResult?.id
    }

    fun getOwner(): UnitOwner? = owner?.let { UnitOwner.fromId(owner!!) }

    fun setOwner(owner: UnitOwner?) {
        this.owner = owner?.id
    }

    fun getCondition(): UnitCondition? = condition?.let { UnitCondition.fromId(condition!!) }

    fun setCondition(condition: UnitCondition?) {
        this.condition = condition?.id
    }

    @PostConstruct
    fun postConstruct() {
        setOwner(UnitOwner.BORETS)
        setCondition(UnitCondition.NEW)
        isTested = false
        dismantled = false
        failed = false
        firstFailed = false
    }

    companion object {
        private const val serialVersionUID = -465043829466205138L
    }
}