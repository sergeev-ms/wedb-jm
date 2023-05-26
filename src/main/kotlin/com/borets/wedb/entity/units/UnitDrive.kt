package com.borets.wedb.entity.units;

import com.borets.addons.pna.entity.Part;
import com.borets.addons.pna.entity.PartDrive;
import com.borets.addons.pna.entity.PartType;
import com.borets.wedb.entity.enums.UnitPanelType;
import com.borets.wedb.entity.units.Unit;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.*;

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_UNIT_DRIVE")
@DiscriminatorValue("110")
@Entity(name = "wedb$UnitDrive")
public class UnitDrive extends Unit {
    private static final long serialVersionUID = -6232176227910481248L;

    @Column(name = "POWER", length = 10)
    protected String power;

    @Column(name = "VOLTAGE", length = 20)
    protected String voltage;

    @Column(name = "PANEL_TYPE")
    protected Integer panelType;

    @Column(name = "ENCLOSURE_DESIGN", length = 10)
    protected String enclosureDesign;

    public String getEnclosureDesign() {
        return enclosureDesign;
    }

    public void setEnclosureDesign(String enclosureDesign) {
        this.enclosureDesign = enclosureDesign;
    }


    public String getPower() {
        return power;
    }

    public void setPower(String power) {
        this.power = power;
    }

    public UnitPanelType getPanelType() {
        return panelType == null ? null : UnitPanelType.fromId(panelType);
    }

    public void setPanelType(UnitPanelType panelType) {
        this.panelType = panelType == null ? null : panelType.getId();
    }

    public String getVoltage() {
        return voltage;
    }

    public void setVoltage(String voltage) {
        this.voltage = voltage;
    }

    @Override
    protected PartType getType() {
        return PartType.DRIVE;
    }

    @Override
    public Class<? extends Part> getAssociatedPartClass() {
        return PartDrive.class;
    }
}