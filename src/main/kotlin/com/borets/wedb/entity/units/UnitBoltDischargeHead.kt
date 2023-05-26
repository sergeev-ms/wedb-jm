package com.borets.wedb.entity.units

import com.borets.addons.pna.entity.*
import io.jmix.core.metamodel.annotation.DependsOnProperties
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.*

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_UNIT_BOLT_DISCHARGE_HEAD")
@DiscriminatorValue("140")
@Entity(name = "wedb\$UnitBoltDischargeHead")
open class UnitBoltDischargeHead : Unit() {
    @Column(name = "UNIT_SIZE", length = 10)
    var unitSize: String? = null

    @Column(name = "MATERIAL_SPEC", length = 10)
    var materialSpec: String? = null


    override val type: PartType
        get() = PartType.BOLT_DISCHARGE_HEAD
    override val associatedPartClass: Class<out Part>
        get() = PartBoltDischargeHead::class.java

    @DependsOnProperties("unitType", "serialNumber")
    override fun getInstanceName(): String {
        return "${getUnitType()} ($serialNumber)"
    }

    companion object {
        private const val serialVersionUID = -2679608901654911273L
    }
}