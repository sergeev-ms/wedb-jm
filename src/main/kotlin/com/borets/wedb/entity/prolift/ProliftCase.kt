package com.borets.wedb.entity.prolift

import com.haulmont.cuba.core.entity.BaseIntegerIdEntity
import com.haulmont.cuba.core.entity.Creatable
import com.haulmont.cuba.core.entity.Updatable
import java.util.*
import io.jmix.core.metamodel.annotation.JmixEntity
import io.jmix.core.metamodel.annotation.JmixProperty
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.CreatedBy
import org.springframework.data.annotation.LastModifiedDate
import org.springframework.data.annotation.LastModifiedBy

@JmixEntity(name = "wedb_ProliftCase")
open class ProliftCase : BaseIntegerIdEntity(), Creatable, Updatable {
    @JmixProperty
    var name: String? = null

    @CreatedDate
    @JmixProperty
    private var createTs: Date? = null

    @CreatedBy
    @JmixProperty
    private var createdBy: String? = null

    @LastModifiedDate
    @JmixProperty
    private var updateTs: Date? = null

    @LastModifiedBy
    @JmixProperty
    private var updatedBy: String? = null

    override fun setUpdatedBy(updatedBy: String?) {
        this.updatedBy = updatedBy
    }

    override fun getUpdatedBy(): String? = updatedBy

    override fun setUpdateTs(updateTs: Date?) {
        this.updateTs = updateTs
    }

    override fun getUpdateTs(): Date? = updateTs

    override fun setCreatedBy(createdBy: String?) {
        this.createdBy = createdBy
    }

    override fun getCreatedBy(): String? = createdBy

    override fun setCreateTs(createTs: Date?) {
        this.createTs = createTs
    }

    override fun getCreateTs(): Date? = createTs

    companion object {
        private const val serialVersionUID = -2149540367958210941L
    }
}