package com.borets.wedb.entity.units;

import com.borets.addon.mu.datatypes.Length;
import com.borets.addon.pn.entity.Part;
import com.borets.addon.pn.entity.PartCable;
import com.borets.addon.pn.entity.PartType;
import io.jmix.core.metamodel.annotation.DependsOnProperties;
import io.jmix.core.metamodel.annotation.JmixEntity;
import io.jmix.core.metamodel.annotation.JmixProperty;

import javax.persistence.*;
import java.math.BigDecimal;

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_UNIT_CABLE")
@DiscriminatorValue("90")
@Entity(name = "wedb$UnitCable")
public class UnitCable extends Unit {
    private static final long serialVersionUID = -3623231423809578659L;

    @Column(name = "UNIT_SIZE", length = 10)
    protected String unitSize;

    @Column(name = "CABLE_TYPE", length = 10)
    protected String cableType;

    @Column(name = "ARMOR_TYPE", length = 10)
    protected String armorType;

    @Column(name = "CONDUCTOR_TYPE", length = 15)
    protected String conductorType;

    @Column(name = "INSULATION_TYPE", length = 15)
    protected String insulationType;

    @Column(name = "VOLTAGE", length = 10)
    protected String voltage;

    @DependsOnProperties(value = {""})
    @JmixProperty
    @Column(name = "CABLE_LENGTH", precision = 19, scale = 2)
    protected BigDecimal cableLength;

    @Column(name = "CABLE_NUM_OF_SPLICES")
    protected Integer cableNumOfSplices = 0;

    public BigDecimal getCableLength() {
        return cableLength;
    }

    public void setCableLength(BigDecimal cableLength) {
        this.cableLength = cableLength;
    }

    public void setUnitSize(String unitSize) {
        this.unitSize = unitSize;
    }

    public String getUnitSize() {
        return unitSize;
    }

    public void setCableType(String cableType) {
        this.cableType = cableType;
    }

    public String getCableType() {
        return cableType;
    }

    public void setArmorType(String armorType) {
        this.armorType = armorType;
    }

    public String getArmorType() {
        return armorType;
    }

    public void setConductorType(String conductorType) {
        this.conductorType = conductorType;
    }

    public String getConductorType() {
        return conductorType;
    }

    public void setInsulationType(String insulationType) {
        this.insulationType = insulationType;
    }

    public String getInsulationType() {
        return insulationType;
    }

    public String getVoltage() {
        return voltage;
    }

    public void setVoltage(String voltage) {
        this.voltage = voltage;
    }

    public Integer getCableNumOfSplices() {
        return cableNumOfSplices;
    }

    public void setCableNumOfSplices(Integer cableNumOfSplices) {
        this.cableNumOfSplices = cableNumOfSplices;
    }

    @Override
    protected PartType getType() {
        return PartType.CABLE;
    }

    @Override
    public Class<? extends Part> getAssociatedPartClass() {
        return PartCable.class;
    }
}