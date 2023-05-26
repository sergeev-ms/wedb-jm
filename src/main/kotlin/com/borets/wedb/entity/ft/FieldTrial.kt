package com.borets.wedb.entity.ft

import com.borets.wedb.AppBeans
import com.borets.wedb.entity.CountryExt
import com.borets.wedb.entity.Customer
import com.borets.wedb.entity.Well
import com.borets.wedb.entity.enums.UnitTestingResult
import com.borets.wedb.entity.newtech.TechType
import com.borets.wedb.entity.newtech.Tracker
import com.borets.wedb.entity.system.System
import com.haulmont.cuba.core.entity.StandardEntity
import io.jmix.core.DeletePolicy
import io.jmix.core.EntityStates
import io.jmix.core.Messages
import io.jmix.core.entity.annotation.OnDelete
import io.jmix.core.metamodel.annotation.Composition
import io.jmix.core.metamodel.annotation.DependsOnProperties
import io.jmix.core.metamodel.annotation.InstanceName
import io.jmix.core.metamodel.annotation.JmixEntity
import io.jmix.data.impl.lazyloading.NotInstantiatedList
import javax.persistence.*

@JmixEntity
@Table(name = "WEDB_FIELD_TRIAL", indexes = [
    Index(name = "IDX_WEDB_FIELD_TRIAL_COUNTRY", columnList = "COUNTRY_ID"),
    Index(name = "IDX_WEDB_FIELD_TRIAL_CUSTOMER", columnList = "CUSTOMER_ID"),
    Index(name = "IDX_WEDB_FIELD_TRIAL_WELL", columnList = "WELL_ID"),
    Index(name = "IDX_WEDB_FIELD_TRIAL_TECHNOLOGY_TYPE", columnList = "TECHNOLOGY_TYPE_ID"),
    Index(name = "IDX_WEDB_FIELD_TRIAL_SYSTEM", columnList = "SYSTEM_ID")
])
@Entity(name = "wedb_FieldTrial")
open class FieldTrial : StandardEntity() {
    @Column(name = "NUMBER_", length = 50)
    var number: String? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COUNTRY_ID")
    var country: CountryExt? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CUSTOMER_ID")
    var customer: Customer? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "WELL_ID")
    var well: Well? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TECHNOLOGY_TYPE_ID")
    var technologyType: TechType? = null

    @Column(name = "TYPE_")
    private var type: Int? = null

    @Column(name = "NPD_NUMBER")
    var npdNumber: String? = null

    @Column(name = "TRIAL_RESULT")
    private var trialResult: Int? = null

    @OneToMany(mappedBy = "fieldTrial")
    var trackers: MutableList<Tracker>? = NotInstantiatedList()

    @Composition
    @OnDelete(DeletePolicy.CASCADE)
    @OneToMany(mappedBy = "fieldTrial")
    var trialResults: MutableList<TrialResultDetail>? = NotInstantiatedList()

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SYSTEM_ID")
    var system: System? = null

    @OneToMany(mappedBy = "fieldTrial")
    @Composition
    @OnDelete(DeletePolicy.CASCADE)
    var successCriteria: MutableList<SuccessCriterion>? = NotInstantiatedList()

    @Column(name = "DURATION")
    var duration: Int? = null

    fun getType(): TrialType? = type?.let { TrialType.fromId(type!!) }
    fun setType(activityType: TrialType?) {
        type = activityType?.id
    }

    fun getTrialResult() : UnitTestingResult? {
        return trialResult?.let { UnitTestingResult.fromId(trialResult!!) }
    }
    fun setTrialResult(trialResult: UnitTestingResult?) {
        this.trialResult = trialResult?.getId()
    }

    @InstanceName
    @DependsOnProperties("number")
    fun getInstanceName(): String {
        val messages = AppBeans.getBean(Messages::class.java)
        val entityStates = AppBeans.getBean(EntityStates::class.java)
        return if (entityStates.isNew(this))
            messages.getMessage(this.javaClass, "newFieldTrialTitle")
        else messages.formatMessage(this.javaClass, "fieldTrialTitle", number)
    }

    companion object {
        private const val serialVersionUID = -4016339501644101838L
    }
}