package com.borets.wedb.entity.units

import com.borets.addons.pna.entity.*
import com.borets.wedb.entity.enums.MotorSealConfiguration
import com.borets.wedb.entity.enums.MotorSealLoadCapability
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.*

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_UNIT_MOTOR_SEAL")
@DiscriminatorValue("70")
@Entity(name = "wedb\$UnitMotorSeal")
class UnitMotorSeal : Unit() {
    @Column(name = "UNIT_SIZE", length = 10)
    var unitSize: String? = null

    @Column(name = "CAPABILITY", length = 10)
    private var capability: String? = null

    @Column(name = "MATERIAL_SPEC", length = 10)
    var materialSpec: String? = null

    @Column(name = "RUBBER_TYPE", length = 10)
    var rubberType: String? = null

    @Column(name = "CONFIGURATION", length = 10)
    private var configuration: String? = null

    fun getConfiguration(): MotorSealConfiguration? = configuration?.let { MotorSealConfiguration.fromId(configuration!!) }
    fun setConfiguration(configuration: MotorSealConfiguration?) {
        this.configuration = configuration?.id
    }

    fun getCapability(): MotorSealLoadCapability? = capability?.let { MotorSealLoadCapability.fromId(capability!!) }
    fun setCapability(capability: MotorSealLoadCapability?) {
        this.capability = capability?.id
    }

    override val type: PartType
        get() = PartType.MOTOR_SEAL
    override val associatedPartClass: Class<out Part>
        get() = PartMotorSeal::class.java

    companion object {
        private const val serialVersionUID = -8317339180977477199L
    }
}