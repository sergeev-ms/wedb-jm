package com.borets.wedb.entity

import com.borets.wedb.entity.system.System
import com.haulmont.cuba.core.entity.BaseUuidEntity
import io.jmix.core.annotation.DeletedBy
import io.jmix.core.annotation.DeletedDate
import io.jmix.core.metamodel.annotation.JmixEntity
import org.springframework.data.annotation.CreatedBy
import org.springframework.data.annotation.CreatedDate
import java.util.*
import javax.persistence.*

@JmixEntity
@Table(name = "WEDB_COMPLETION_TOOL", indexes = [
    Index(name = "IDX_WEDB_COMPLETION_TOOL_TYPE", columnList = "TYPE_ID"),
    Index(name = "IDX_WEDB_COMPLETION_TOOL_MANUFACTURER", columnList = "MANUFACTURER_ID"),
    Index(name = "IDX_WEDB_COMPLETION_TOOL_SYSTEM", columnList = "SYSTEM_ID")])
@Entity(name = "wedb\$CompletionTool")
class CompletionTool : BaseUuidEntity() {
    @Temporal(TemporalType.TIMESTAMP)
    @DeletedDate
    @Column(name = "DELETE_TS")
    var deleteTs: Date? = null

    @DeletedBy
    @Column(name = "DELETED_BY", length = 50)
    var deletedBy: String? = null

    @CreatedDate
    @Column(name = "CREATE_TS")
    var createTs: Date? = null

    @CreatedBy
    @Column(name = "CREATED_BY", length = 50)
    var createdBy: String? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TYPE_ID")
    var type: CompletionToolType? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MANUFACTURER_ID")
    var manufacturer: Manufacturer? = null

    @Column(name = "INFO")
    var info: String? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SYSTEM_ID")
    var system: System? = null

    companion object {
        private const val serialVersionUID = 983570941328658281L
    }
}