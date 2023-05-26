package com.borets.wedb.entity.units;

import com.borets.addons.pna.entity.Part;
import com.borets.addons.pna.entity.PartGH;
import com.borets.addons.pna.entity.PartType;
import com.borets.wedb.entity.units.Unit;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.*;

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_UNIT_GH")
@DiscriminatorValue("30")
@Entity(name = "wedb$UnitGH")
public class UnitGH extends Unit {
    private static final long serialVersionUID = 2902579659659798931L;

    @Column(name = "UNIT_SIZE", length = 10)
    protected String unitSize;

    @Column(name = "FLOWRATE", length = 10)
    protected String flowrate;

    @Column(name = "ROTATION", length = 10)
    protected String rotation;

    @Column(name = "MATERIAL_SPEC", length = 10)
    protected String materialSpec;

    @Column(name = "BEARINGS_SCHEME", length = 10)
    protected String bearingsScheme;

    @Column(name = "SHAFT_MATERIAL", length = 10)
    protected String shaftMaterial;

    @Column(name = "LENGTH")
    protected String length;

    @Column(name = "STAGE_COUNT", length = 10)
    protected String stageCount;

    public String getUnitSize() {
        return unitSize;
    }

    public void setUnitSize(String unitSize) {
        this.unitSize = unitSize;
    }

    public String getFlowrate() {
        return flowrate;
    }

    public void setFlowrate(String flowrate) {
        this.flowrate = flowrate;
    }

    public String getRotation() {
        return rotation;
    }

    public void setRotation(String rotation) {
        this.rotation = rotation;
    }

    public String getMaterialSpec() {
        return materialSpec;
    }

    public void setMaterialSpec(String materialSpec) {
        this.materialSpec = materialSpec;
    }

    public String getBearingsScheme() {
        return bearingsScheme;
    }

    public void setBearingsScheme(String bearingsScheme) {
        this.bearingsScheme = bearingsScheme;
    }

    public String getShaftMaterial() {
        return shaftMaterial;
    }

    public void setShaftMaterial(String shaftMaterial) {
        this.shaftMaterial = shaftMaterial;
    }

    public String getLength() {
        return length;
    }

    public void setLength(String length) {
        this.length = length;
    }

    public String getStageCount() {
        return stageCount;
    }

    public void setStageCount(String stageCount) {
        this.stageCount = stageCount;
    }

    @Override
    protected PartType getType() {
        return PartType.GAS_HANDLING;
    }

    @Override
    public Class<? extends Part> getAssociatedPartClass() {
        return PartGH.class;
    }
}