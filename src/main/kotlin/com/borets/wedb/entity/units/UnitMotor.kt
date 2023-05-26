package com.borets.wedb.entity.units;

import com.borets.addons.pna.entity.Part;
import com.borets.addons.pna.entity.PartMotor;
import com.borets.addons.pna.entity.PartType;
import com.borets.wedb.entity.enums.MotorType;
import com.borets.wedb.entity.enums.UnitMotorFrequency;
import com.borets.wedb.entity.system.MotorSize;
import com.borets.wedb.entity.units.Unit;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.*;

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_UNIT_MOTOR", indexes = {
        @Index(name = "IDX_WEDB_UNIT_MOTOR_UNIT_SIZE", columnList = "UNIT_SIZE_ID")
})
@DiscriminatorValue("60")
@Entity(name = "wedb$UnitMotor")
public class UnitMotor extends Unit {
    private static final long serialVersionUID = 5604723204830856144L;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "UNIT_SIZE_ID")
    protected MotorSize unitSize;

    @Column(name = "UNIT_POWER", length = 10)
    protected String unitPower;

    @Column(name = "VOLTAGE", length = 10)
    protected String voltage;

    @Column(name = "MATERIAL_SPEC", length = 10)
    protected String materialSpec;

    @Column(name = "MLE_TYPE", length = 10)
    protected String mleType;

    @Column(name = "RUBBER_TYPE", length = 10)
    protected String rubberType;

    @Column(name = "SECTION_TYPE", length = 10)
    protected String sectionType;

    @Column(name = "TEMP_RESISTANCE", length = 10)
    protected String tempResistance;

    @Column(name = "UNIT_CURRENT", length = 10)
    protected String unitCurrent;

    @Column(name = "MOTOR_TYPE", length = 10)
    protected String motorType;

    @Column(name = "FREQUENCY")
    protected Integer frequency;

    public void setUnitSize(MotorSize unitSize) {
        this.unitSize = unitSize;
    }

    public MotorSize getUnitSize() {
        return unitSize;
    }

    public void setMotorType(MotorType motorType) {
        this.motorType = motorType == null ? null : motorType.getId();
    }

    public MotorType getMotorType() {
        return motorType == null ? null : MotorType.fromId(motorType);
    }

    public UnitMotorFrequency getFrequency() {
        return frequency == null ? null : UnitMotorFrequency.fromId(frequency);
    }

    public void setFrequency(UnitMotorFrequency frequency) {
        this.frequency = frequency == null ? null : frequency.getId();
    }

    public void setVoltage(String voltage) {
        this.voltage = voltage;
    }

    public String getVoltage() {
        return voltage;
    }

    public void setMaterialSpec(String materialSpec) {
        this.materialSpec = materialSpec;
    }

    public String getMaterialSpec() {
        return materialSpec;
    }

    public void setMleType(String mleType) {
        this.mleType = mleType;
    }

    public String getMleType() {
        return mleType;
    }

    public void setRubberType(String rubberType) {
        this.rubberType = rubberType;
    }

    public String getRubberType() {
        return rubberType;
    }

    public void setSectionType(String sectionType) {
        this.sectionType = sectionType;
    }

    public String getSectionType() {
        return sectionType;
    }

    public void setTempResistance(String tempResistance) {
        this.tempResistance = tempResistance;
    }

    public String getTempResistance() {
        return tempResistance;
    }

    public void setUnitCurrent(String unitCurrent) {
        this.unitCurrent = unitCurrent;
    }

    public String getUnitCurrent() {
        return unitCurrent;
    }


    public void setUnitPower(String unitPower) {
        this.unitPower = unitPower;
    }

    public String getUnitPower() {
        return unitPower;
    }

    @Override
    protected PartType getType() {
        return PartType.MOTOR;
    }

    @Override
    public Class<? extends Part> getAssociatedPartClass() {
        return PartMotor.class;
    }
}