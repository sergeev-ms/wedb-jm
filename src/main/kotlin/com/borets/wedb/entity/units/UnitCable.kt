package com.borets.wedb.entity.units

import com.borets.addon.mu.datatypes.Length
import com.borets.addons.pna.entity.*
import io.jmix.core.metamodel.annotation.JmixEntity
import io.jmix.core.metamodel.annotation.PropertyDatatype
import java.math.BigDecimal
import javax.persistence.*

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_UNIT_CABLE")
@DiscriminatorValue("90")
@Entity(name = "wedb\$UnitCable")
class UnitCable : Unit() {
    @Column(name = "UNIT_SIZE", length = 10)
    var unitSize: String? = null

    @Column(name = "CABLE_TYPE", length = 10)
    var cableType: String? = null

    @Column(name = "ARMOR_TYPE", length = 10)
    var armorType: String? = null

    @Column(name = "CONDUCTOR_TYPE", length = 15)
    var conductorType: String? = null

    @Column(name = "INSULATION_TYPE", length = 15)
    var insulationType: String? = null

    @Column(name = "VOLTAGE", length = 10)
    var voltage: String? = null

    @PropertyDatatype(Length.NAME)
    @Column(name = "CABLE_LENGTH")
    var cableLength: BigDecimal? = null

    @Column(name = "CABLE_NUM_OF_SPLICES")
    var cableNumOfSplices: Int? = 0
    override val type: PartType
        get() = PartType.CABLE
    override val associatedPartClass: Class<out Part>
        get() = PartCable::class.java

    companion object {
        private const val serialVersionUID = -3623231423809578659L
    }
}