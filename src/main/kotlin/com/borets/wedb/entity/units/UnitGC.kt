package com.borets.wedb.entity.units

import com.borets.addons.pna.entity.*
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.*

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_UNIT_GC")
@DiscriminatorValue("40")
@Entity(name = "wedb\$UnitGC")
class UnitGC : Unit() {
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
        get() = PartType.GAS_CONVERTER
    override val associatedPartClass: Class<out Part>
        get() = PartGC::class.java

    companion object {
        private const val serialVersionUID = -8054991508968503508L
    }
}