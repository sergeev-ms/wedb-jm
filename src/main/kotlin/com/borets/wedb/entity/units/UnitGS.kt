package com.borets.wedb.entity.units

import com.borets.addons.pna.entity.*
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.*

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_UNIT_GS")
@DiscriminatorValue("20")
@Entity(name = "wedb\$UnitGS")
class UnitGS : Unit() {
    @Column(name = "UNIT_SIZE", length = 10)
    var unitSize: String? = null

    @Column(name = "FLOWRATE", length = 10)
    var flowrate: String? = null

    @Column(name = "ROTATION", length = 10)
    var rotation: String? = null

    @Column(name = "MATERIAL_SPEC", length = 10)
    var materialSpec: String? = null

    @Column(name = "SHAFT_MATERIAL", length = 10)
    var shaftMaterial: String? = null

    @Column(name = "RUBBER_TYPE", length = 10)
    var rubberType: String? = null
    override val type: PartType
        get() = PartType.GAS_SEPARATOR
    override val associatedPartClass: Class<out Part>
        get() = PartGS::class.java

    companion object {
        private const val serialVersionUID = 3612063477297825641L
    }
}