package com.borets.wedb.entity.units

import com.borets.addons.pna.entity.*
import com.borets.wedb.entity.enums.MotorType
import com.borets.wedb.entity.enums.UnitMotorFrequency
import com.borets.wedb.entity.system.MotorSize
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.*

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_UNIT_MOTOR", indexes = [Index(name = "IDX_WEDB_UNIT_MOTOR_UNIT_SIZE", columnList = "UNIT_SIZE_ID")])
@DiscriminatorValue("60")
@Entity(name = "wedb\$UnitMotor")
class UnitMotor : Unit() {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "UNIT_SIZE_ID")
    var unitSize: MotorSize? = null

    @Column(name = "UNIT_POWER", length = 10)
    var unitPower: String? = null

    @Column(name = "VOLTAGE", length = 10)
    var voltage: String? = null

    @Column(name = "MATERIAL_SPEC", length = 10)
    var materialSpec: String? = null

    @Column(name = "MLE_TYPE", length = 10)
    var mleType: String? = null

    @Column(name = "RUBBER_TYPE", length = 10)
    var rubberType: String? = null

    @Column(name = "SECTION_TYPE", length = 10)
    var sectionType: String? = null

    @Column(name = "TEMP_RESISTANCE", length = 10)
    var tempResistance: String? = null

    @Column(name = "UNIT_CURRENT", length = 10)
    var unitCurrent: String? = null

    @Column(name = "MOTOR_TYPE", length = 10)
    private var motorType: String? = null

    @Column(name = "FREQUENCY")
    private var frequency: Int? = null

    fun getMotorType(): MotorType? = motorType?.let { MotorType.fromId(motorType!!)
    }
    fun setMotorType(motorType: MotorType?) {
        this.motorType = motorType?.id
    }
    fun getFrequency(): UnitMotorFrequency? = frequency?.let { UnitMotorFrequency.fromId(frequency!!) }
    fun setFrequency(frequency: UnitMotorFrequency?) {
        this.frequency = frequency?.id
    }

    override val type: PartType
        get() = PartType.MOTOR
    override val associatedPartClass: Class<out Part>
        get() = PartMotor::class.java

    companion object {
        private const val serialVersionUID = 5604723204830856144L
    }
}