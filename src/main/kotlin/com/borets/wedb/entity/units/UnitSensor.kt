package com.borets.wedb.entity.units

import com.borets.addons.pna.entity.*
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.*

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_UNIT_SENSOR")
@DiscriminatorValue("100")
@Entity(name = "wedb\$UnitSensor")
class UnitSensor : Unit() {
    @Column(name = "UNIT_SIZE", length = 10)
    var unitSize: String? = null

    @Column(name = "MATERIAL_SPEC", length = 10)
    var materialSpec: String? = null

    @Column(name = "SERIES", length = 15)
    var series: String? = null
    override val type: PartType
        get() = PartType.SENSOR
    override val associatedPartClass: Class<out Part>
        get() = PartSensor::class.java

    companion object {
        private const val serialVersionUID = -6581467127037883750L
    }
}