package com.borets.wedb.entity

import com.haulmont.cuba.core.entity.BaseUuidEntity
import io.jmix.core.metamodel.annotation.InstanceName
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.Column
import javax.persistence.Entity
import javax.persistence.Table

@JmixEntity
@Table(name = "WEDB_COMPLETION_TOOL_TYPE")
@Entity(name = "wedb\$CompletionToolType")
class CompletionToolType : BaseUuidEntity() {
    @InstanceName
    @Column(name = "NAME")
    var name: String? = null

    companion object {
        private const val serialVersionUID = -8600266380207921478L
    }
}