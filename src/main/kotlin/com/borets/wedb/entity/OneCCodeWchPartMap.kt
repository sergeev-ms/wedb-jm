package com.borets.wedb.entity

import com.haulmont.cuba.core.entity.BaseIntegerIdEntity
import io.jmix.core.metamodel.annotation.JmixEntity
import io.jmix.data.DbView
import javax.persistence.*

@DbView
@JmixEntity
@AttributeOverrides(AttributeOverride(name = "id", column = Column(name = "Code")))
@Table(name = "OneCCodeWchPartMap")
@Entity(name = "wedb_OneCCodeWchPartMap")
class OneCCodeWchPartMap : BaseIntegerIdEntity() {
    @Column(name = "WCHPartNumber", length = 8)
    var wCHPartNumber: String? = null

    companion object {
        private const val serialVersionUID = -5898344812594136268L
    }
}