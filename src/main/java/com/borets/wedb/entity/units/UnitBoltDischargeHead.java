package com.borets.wedb.entity.units;

import com.borets.addons.pna.entity.Part;
import com.borets.addons.pna.entity.PartBoltDischargeHead;
import com.borets.addons.pna.entity.PartType;
import com.borets.wedb.entity.units.Unit;
import io.jmix.core.metamodel.annotation.DependsOnProperties;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.*;

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_UNIT_BOLT_DISCHARGE_HEAD")
@DiscriminatorValue("140")
@Entity(name = "wedb$UnitBoltDischargeHead")
public class UnitBoltDischargeHead extends Unit {
    private static final long serialVersionUID = -2679608901654911273L;

    @Column(name = "UNIT_SIZE", length = 10)
    protected String unitSize;

    @Column(name = "MATERIAL_SPEC", length = 10)
    protected String materialSpec;

    public String getUnitSize() {
        return unitSize;
    }

    public void setUnitSize(String unitSize) {
        this.unitSize = unitSize;
    }

    public String getMaterialSpec() {
        return materialSpec;
    }

    public void setMaterialSpec(String materialSpec) {
        this.materialSpec = materialSpec;
    }

    @Override
    protected PartType getType() {
        return PartType.BOLT_DISCHARGE_HEAD;
    }

    @Override
    public Class<? extends Part> getAssociatedPartClass() {
        return PartBoltDischargeHead.class;
    }

    @DependsOnProperties({"unitType", "serialNumber"})
    public String getInstanceName() {
        return String.format("%s (%s)", getUnitType(), getSerialNumber());
    }
}