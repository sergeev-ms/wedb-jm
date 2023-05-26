package com.borets.wedb.entity

import com.borets.wedb.entity.enums.ContractType
import com.haulmont.cuba.core.entity.BaseIntegerIdEntity
import io.jmix.core.annotation.DeletedBy
import io.jmix.core.annotation.DeletedDate
import io.jmix.core.metamodel.annotation.InstanceName
import io.jmix.core.metamodel.annotation.JmixEntity
import io.jmix.core.metamodel.annotation.JmixProperty
import org.springframework.data.annotation.CreatedBy
import org.springframework.data.annotation.CreatedDate
import java.util.*
import javax.persistence.*

@JmixEntity
@Table(name = "WEDB_CONTRACT", indexes = [Index(name = "IDX_WEDB_CONTRACT_CUSTOMER", columnList = "CUSTOMER_ID")])
@Entity(name = "wedb\$Contract")
class Contract : BaseIntegerIdEntity() {
    @Temporal(TemporalType.TIMESTAMP)
    @CreatedDate
    @Column(name = "CREATE_TS")
    var createTs: Date? = null

    @CreatedBy
    @Column(name = "CREATED_BY", length = 50)
    var createdBy: String? = null

    @Temporal(TemporalType.TIMESTAMP)
    @DeletedDate
    @Column(name = "DELETE_TS")
    var deleteTs: Date? = null

    @DeletedBy
    @Column(name = "DELETED_BY", length = 50)
    var deletedBy: String? = null

    @InstanceName
    @Column(name = "CONTRACT_NUMBER")
    var contractNumber: String? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CONTRACT_DATE")
    var contractDate: Date? = null

    @Column(name = "CONTRACT_TYPE")
    @JmixProperty
    private var contractType: Int? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CUSTOMER_ID")
    var customer: Customer? = null

    @Column(name = "EXTERNAL_ID")
    var externalId: String? = null


    fun getContractType(): ContractType? = contractType?.let { ContractType.fromId(contractType!!) }

    fun setContractType(contractType: ContractType?) {
        this.contractType = contractType?.id
    }

    companion object {
        private const val serialVersionUID = -1386864046624053739L
    }
}