package com.borets.wedb.entity.units;

import com.borets.addons.pna.entity.Part;
import com.borets.addons.pna.entity.PartPump;
import com.borets.addons.pna.entity.PartType;
import com.borets.wedb.entity.enums.PumpAssemblyType;
import com.borets.wedb.entity.system.PumpFlowrate;
import com.borets.wedb.entity.system.PumpSize;
import com.borets.wedb.entity.units.Unit;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.*;

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_UNIT_PUMP", indexes = {
        @Index(name = "IDX_WEDB_UNIT_PUMP_UNIT_SIZE", columnList = "UNIT_SIZE_ID"),
        @Index(name = "IDX_WEDB_UNIT_PUMP_FLOWRATE", columnList = "FLOWRATE_ID")
})
@DiscriminatorValue("10")
@Entity(name = "wedb$UnitPump")
public class UnitPump extends Unit {
    private static final long serialVersionUID = -2238799554464967639L;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "UNIT_SIZE_ID")
    protected PumpSize unitSize;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FLOWRATE_ID")
    protected PumpFlowrate flowrate;

    @Column(name = "ROTATION", length = 10)
    protected String rotation;

    @Column(name = "MATERIAL_SPEC", length = 10)
    protected String materialSpec;

    @Column(name = "BEARINGS_SCHEME", length = 10)
    protected String bearingsScheme;

    @Column(name = "SHAFT_MATERIAL", length = 10)
    protected String shaftMaterial;

    @Column(name = "RUBBER_TYPE", length = 10)
    protected String rubberType;

    @Column(name = "SECTION_TYPE", length = 10)
    protected String sectionType;

    @Column(name = "LENGTH", length = 10)
    protected String length;

    @Column(name = "ASSEMBLY_TYPE", length = 10)
    protected String assemblyType;

    @Column(name = "STAGE_MATERIAL", length = 10)
    protected String stageMaterial;

    @Column(name = "STAGE_COUNT", length = 10)
    protected String stageCount;

    public void setFlowrate(PumpFlowrate flowrate) {
        this.flowrate = flowrate;
    }

    public PumpFlowrate getFlowrate() {
        return flowrate;
    }

    public void setUnitSize(PumpSize unitSize) {
        this.unitSize = unitSize;
    }

    public PumpSize getUnitSize() {
        return unitSize;
    }

    public void setAssemblyType(PumpAssemblyType assemblyType) {
        this.assemblyType = assemblyType == null ? null : assemblyType.getId();
    }

    public PumpAssemblyType getAssemblyType() {
        return assemblyType == null ? null : PumpAssemblyType.fromId(assemblyType);
    }

    public void setRotation(String rotation) {
        this.rotation = rotation;
    }

    public String getRotation() {
        return rotation;
    }

    public void setMaterialSpec(String materialSpec) {
        this.materialSpec = materialSpec;
    }

    public String getMaterialSpec() {
        return materialSpec;
    }

    public void setBearingsScheme(String bearingsScheme) {
        this.bearingsScheme = bearingsScheme;
    }

    public String getBearingsScheme() {
        return bearingsScheme;
    }

    public void setShaftMaterial(String shaftMaterial) {
        this.shaftMaterial = shaftMaterial;
    }

    public String getShaftMaterial() {
        return shaftMaterial;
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

    public void setLength(String length) {
        this.length = length;
    }

    public String getLength() {
        return length;
    }

    public void setStageMaterial(String stageMaterial) {
        this.stageMaterial = stageMaterial;
    }

    public String getStageMaterial() {
        return stageMaterial;
    }

    public void setStageCount(String stageCount) {
        this.stageCount = stageCount;
    }

    public String getStageCount() {
        return stageCount;
    }

    @Override
    protected PartType getType() {
        return PartType.PUMP;
    }

    @Override
    public Class<? extends Part> getAssociatedPartClass() {
        return PartPump.class;
    }
}