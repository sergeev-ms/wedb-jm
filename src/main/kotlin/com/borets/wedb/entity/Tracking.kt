package com.borets.wedb.entity

import com.haulmont.cuba.core.entity.*
import io.jmix.core.TimeSource
import io.jmix.core.annotation.DeletedBy
import io.jmix.core.annotation.DeletedDate
import io.jmix.core.metamodel.annotation.JmixEntity
import io.jmix.data.DdlGeneration
import org.springframework.data.annotation.CreatedBy
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedBy
import org.springframework.data.annotation.LastModifiedDate
import java.util.*
import javax.annotation.PostConstruct
import javax.persistence.*

@DdlGeneration(unmappedConstraints = ["FK_WEDB_TRACKING_ON_PART"])
@JmixEntity
@Table(name = "WEDB_TRACKING", indexes = [
    Index(name = "IDX_WEDB_TRACKING_PART", columnList = "PART_ID"),
    Index(name = "IDX_WEDB_TRACKING_ROLE", columnList = "ROLE_ID"),
    Index(name = "IDX_WEDB_TRACKING_UNIT", columnList = "UNIT_ID")
])
@Entity(name = "wedb_Tracking")
open class Tracking : BaseIntegerIdEntity() {
    @Temporal(TemporalType.TIMESTAMP)
    @CreatedDate
    @Column(name = "CREATE_TS")
    var createTs: Date? = null

    @CreatedBy
    @Column(name = "CREATED_BY", length = 50)
    var createdBy: String? = null

    @Temporal(TemporalType.TIMESTAMP)
    @LastModifiedDate
    @Column(name = "UPDATE_TS")
    var updateTs: Date? = null

    @LastModifiedBy
    @Column(name = "UPDATED_BY", length = 50)
    var updatedBy: String? = null

    @Temporal(TemporalType.TIMESTAMP)
    @DeletedDate
    @Column(name = "DELETE_TS")
    var deleteTs: Date? = null

    @DeletedBy
    @Column(name = "DELETED_BY", length = 50)
    var deletedBy: String? = null

    @Column(name = "UUID")
    var uuid: UUID? = null

    @Column(name = "NAME")
    var name: String? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DATE_START")
    var dateStart: Date? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DATE_END")
    var dateEnd: Date? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ROLE_ID")
    var role: ProcessRole? = null

    @Column(name = "COMMENT_")
    var comment: String? = null

    @Column(name = "NOTIFY_ON_END")
    var notifyOnEnd: Boolean? = true

    @Column(name = "IS_NOTIFIED")
    var isNotified: Boolean? = false


    @PostConstruct
    fun init() {
        dateStart = com.borets.wedb.AppBeans.getBean(TimeSource::class.java).currentTimestamp()
    }

    companion object {
        private const val serialVersionUID = -2613248720674443793L
    }
}