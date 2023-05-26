package com.borets.wedb.entity.system

import com.haulmont.cuba.core.entity.StandardEntity
import io.jmix.core.metamodel.annotation.InstanceName
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.Column
import javax.persistence.Entity
import javax.persistence.Table

@JmixEntity
@Table(name = "WEDB_MOTOR_SIZE")
@Entity(name = "wedb_MotorSize")
class MotorSize : StandardEntity() {
    @InstanceName
    @Column(name = "TITLE")
    var title: String? = null

    @Column(name = "CODE")
    var code: String? = null

    @Column(name = "VALUE_")
    var value: Int? = null

    companion object {
        private const val serialVersionUID = -3064990114496019710L
    }
}