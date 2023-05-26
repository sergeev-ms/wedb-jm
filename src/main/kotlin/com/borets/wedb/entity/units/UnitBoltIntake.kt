package com.borets.wedb.entity.units

import com.borets.addons.pna.entity.*
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.*

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_UNIT_BOLT_INTAKE")
@DiscriminatorValue("130")
@Entity(name = "wedb\$UnitBoltIntake")
class UnitBoltIntake : Unit() {
    @Column(name = "UNIT_SIZE", length = 10)
    var unitSize: String? = null

    @Column(name = "ROTATION", length = 10)
    var rotation: String? = null

    @Column(name = "MATERIAL_SPEC", length = 10)
    var materialSpec: String? = null

    @Column(name = "SHAFT_MATERIAL", length = 10)
    var shaftMaterial: String? = null
    override val type: PartType
        get() = PartType.BOLT_INTAKE
    override val associatedPartClass: Class<out Part>
        get() = PartBoltIntake::class.java

    companion object {
        private const val serialVersionUID = -1872053832710839743L
    }
}