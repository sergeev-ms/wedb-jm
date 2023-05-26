package com.borets.wedb.entity.units;

import com.borets.addons.pna.entity.Part;
import com.borets.addons.pna.entity.PartMLE;
import com.borets.addons.pna.entity.PartType;
import com.borets.wedb.entity.units.Unit;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.*;

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_UNIT_MLE")
@DiscriminatorValue("80")
@Entity(name = "wedb$UnitMLE")
public class UnitMLE extends Unit {
    private static final long serialVersionUID = -3224287342880644016L;

    @Column(name = "UNIT_SIZE", length = 10)
    protected String unitSize;

    @Column(name = "CABLE_TYPE", length = 10)
    protected String cableType;

    @Column(name = "VOLTAGE", length = 10)
    protected String voltage;

    @Column(name = "ARMOR_TYPE", length = 15)
    protected String armorType;

    @Column(name = "INSULATION_TYPE", length = 15)
    protected String insulationType;

    @Column(name = "LENGTH", length = 10)
    protected String length;

    public String getUnitSize() {
        return unitSize;
    }

    public void setUnitSize(String unitSize) {
        this.unitSize = unitSize;
    }

    public String getCableType() {
        return cableType;
    }

    public void setCableType(String cableType) {
        this.cableType = cableType;
    }

    public String getVoltage() {
        return voltage;
    }

    public void setVoltage(String voltage) {
        this.voltage = voltage;
    }

    public String getArmorType() {
        return armorType;
    }

    public void setArmorType(String armorType) {
        this.armorType = armorType;
    }

    public String getInsulationType() {
        return insulationType;
    }

    public void setInsulationType(String insulationType) {
        this.insulationType = insulationType;
    }

    public String getLength() {
        return length;
    }

    public void setLength(String length) {
        this.length = length;
    }

    @Override
    protected PartType getType() {
        return PartType.MLE;
    }

    @Override
    public Class<? extends Part> getAssociatedPartClass() {
        return PartMLE.class;
    }
}