package com.borets.wedb.entity.units;

import com.borets.addons.pna.entity.Part;
import com.borets.addons.pna.entity.PartBoltIntake;
import com.borets.addons.pna.entity.PartType;
import com.borets.wedb.entity.units.Unit;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.*;

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_UNIT_BOLT_INTAKE")
@DiscriminatorValue("130")
@Entity(name = "wedb$UnitBoltIntake")
public class UnitBoltIntake extends Unit {
    private static final long serialVersionUID = -1872053832710839743L;

    @Column(name = "UNIT_SIZE", length = 10)
    protected String unitSize;

    @Column(name = "ROTATION", length = 10)
    protected String rotation;

    @Column(name = "MATERIAL_SPEC", length = 10)
    protected String materialSpec;

    @Column(name = "SHAFT_MATERIAL", length = 10)
    protected String shaftMaterial;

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

    public String getUnitSize() {
        return unitSize;
    }

    public void setUnitSize(String unitSize) {
        this.unitSize = unitSize;
    }

    @Override
    protected PartType getType() {
        return PartType.BOLT_INTAKE;
    }

    @Override
    public Class<? extends Part> getAssociatedPartClass() {
        return PartBoltIntake.class;
    }
}