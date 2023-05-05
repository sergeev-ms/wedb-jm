package com.borets.wedb.entity.prolift

import com.haulmont.chile.core.annotations.NamePattern
import com.haulmont.cuba.core.entity.BaseIntegerIdEntity
import com.haulmont.cuba.core.entity.Creatable
import com.haulmont.cuba.core.entity.Updatable
import java.util.*
import io.jmix.core.metamodel.annotation.JmixEntity
import io.jmix.core.metamodel.annotation.InstanceName
import io.jmix.core.metamodel.annotation.JmixProperty
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.CreatedBy
import org.springframework.data.annotation.LastModifiedDate
import org.springframework.data.annotation.LastModifiedBy

@JmixEntity(name = "wedb_ProliftProject")
open class ProliftProject : BaseIntegerIdEntity(), Creatable, Updatable {
    @JmixProperty
    @InstanceName
    var name: String? = null

    @JmixProperty
    var countryName: String? = null

    @JmixProperty
    var client: String? = null

    @JmixProperty
    var field: String? = null

    @JmixProperty
    var pad: String? = null

    @JmixProperty
    var well: String? = null

    @JmixProperty
    var creator: String? = null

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
        private const val serialVersionUID = 2899395018777213822L
    }
}