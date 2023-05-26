package com.borets.wedb.entity.units;

import com.borets.addons.pna.entity.Part;
import com.borets.addons.pna.entity.PartGC;
import com.borets.addons.pna.entity.PartType;
import com.borets.wedb.entity.units.Unit;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.*;

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_UNIT_GC")
@DiscriminatorValue("40")
@Entity(name = "wedb$UnitGC")
public class UnitGC extends Unit {
    private static final long serialVersionUID = -8054991508968503508L;

    @Column(name = "UNIT_SIZE", length = 10)
    protected String unitSize;

    @Column(name = "FLOWRATE", length = 10)
    protected String flowrate;

    @Column(name = "ROTATION", length = 10)
    protected String rotation;

    @Column(name = "MATERIAL_SPEC", length = 10)
    protected String materialSpec;

    @Column(name = "SHAFT_MATERIAL", length = 10)
    protected String shaftMaterial;

    @Column(name = "RUBBER_TYPE", length = 10)
    protected String rubberType;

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

    public String getShaftMaterial() {
        return shaftMaterial;
    }

    public void setShaftMaterial(String shaftMaterial) {
        this.shaftMaterial = shaftMaterial;
    }

    public String getRubberType() {
        return rubberType;
    }

    public void setRubberType(String rubberType) {
        this.rubberType = rubberType;
    }

    @Override
    protected PartType getType() {
        return PartType.GAS_CONVERTER;
    }

    @Override
    public Class<? extends Part> getAssociatedPartClass() {
        return PartGC.class;
    }
}