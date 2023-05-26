package com.borets.wedb.entity

import com.haulmont.cuba.core.entity.*
import io.jmix.core.DeletePolicy
import io.jmix.core.annotation.DeletedBy
import io.jmix.core.annotation.DeletedDate
import io.jmix.core.entity.annotation.OnDeleteInverse
import io.jmix.core.metamodel.annotation.InstanceName
import io.jmix.core.metamodel.annotation.JmixEntity
import io.jmix.data.impl.lazyloading.NotInstantiatedList
import org.springframework.data.annotation.CreatedBy
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedBy
import org.springframework.data.annotation.LastModifiedDate
import java.util.*
import javax.persistence.*

@JmixEntity
@Table(name = "WEDB_PROCESS_ROLE")
@Entity(name = "wedb_ProcessRole")
open class ProcessRole : BaseIntegerIdEntity() {
    @Column(name = "UUID")
    var uuid: UUID? = null

    @InstanceName
    @Column(name = "NAME")
    var name: String? = null

    @JoinTable(name = "WEDB_PROCESS_ROLE_USER_LINK",
            joinColumns = [JoinColumn(name = "PROCESS_ROLE_ID")],
            inverseJoinColumns = [JoinColumn(name = "USER_ID")])
    @OnDeleteInverse(DeletePolicy.DENY)
    @ManyToMany
    var users: MutableList<User>? = NotInstantiatedList()

    @Temporal(TemporalType.DATE)
    @DeletedDate
    @Column(name = "DELETE_TS")
    var deleteTs: Date? = null

    @DeletedBy
    @Column(name = "DELETED_BY", length = 50)
    var deletedBy: String? = null

    @LastModifiedDate
    @Column(name = "UPDATE_TS")
    var updateTs: Date? = null

    @LastModifiedBy
    @Column(name = "UPDATED_BY", length = 50)
    var updatedBy: String? = null

    @CreatedDate
    @Column(name = "CREATE_TS")
    var createTs: Date? = null

    @CreatedBy
    @Column(name = "CREATED_BY", length = 50)
    var createdBy: String? = null

    companion object {
        private const val serialVersionUID = -1435494154726995480L
    }
}