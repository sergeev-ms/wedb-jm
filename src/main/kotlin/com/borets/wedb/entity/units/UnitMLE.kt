package com.borets.wedb.entity.units

import com.borets.addons.pna.entity.*
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.*

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_UNIT_MLE")
@DiscriminatorValue("80")
@Entity(name = "wedb\$UnitMLE")
class UnitMLE : Unit() {
    @Column(name = "UNIT_SIZE", length = 10)
    var unitSize: String? = null

    @Column(name = "CABLE_TYPE", length = 10)
    var cableType: String? = null

    @Column(name = "VOLTAGE", length = 10)
    var voltage: String? = null

    @Column(name = "ARMOR_TYPE", length = 15)
    var armorType: String? = null

    @Column(name = "INSULATION_TYPE", length = 15)
    var insulationType: String? = null

    @Column(name = "LENGTH", length = 10)
    var length: String? = null
    override val type: PartType
        get() = PartType.MLE
    override val associatedPartClass: Class<out Part>
        get() = PartMLE::class.java

    companion object {
        private const val serialVersionUID = -3224287342880644016L
    }
}