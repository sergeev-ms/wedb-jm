package com.borets.wedb.entity.units

import com.borets.addons.pna.entity.*
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.*

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_UNIT_GH")
@DiscriminatorValue("30")
@Entity(name = "wedb\$UnitGH")
class UnitGH : Unit() {
    @Column(name = "UNIT_SIZE", length = 10)
    var unitSize: String? = null

    @Column(name = "FLOWRATE", length = 10)
    var flowrate: String? = null

    @Column(name = "ROTATION", length = 10)
    var rotation: String? = null

    @Column(name = "MATERIAL_SPEC", length = 10)
    var materialSpec: String? = null

    @Column(name = "BEARINGS_SCHEME", length = 10)
    var bearingsScheme: String? = null

    @Column(name = "SHAFT_MATERIAL", length = 10)
    var shaftMaterial: String? = null

    @Column(name = "LENGTH")
    var length: String? = null

    @Column(name = "STAGE_COUNT", length = 10)
    var stageCount: String? = null
    override val type: PartType
        get() = PartType.GAS_HANDLING
    override val associatedPartClass: Class<out Part>
        get() = PartGH::class.java

    companion object {
        private const val serialVersionUID = 2902579659659798931L
    }
}