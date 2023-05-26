package com.borets.wedb.entity.units;

import com.borets.addons.pna.entity.Part;
import com.borets.addons.pna.entity.PartMotorSeal;
import com.borets.addons.pna.entity.PartType;
import com.borets.wedb.entity.enums.MotorSealConfiguration;
import com.borets.wedb.entity.enums.MotorSealLoadCapability;
import com.borets.wedb.entity.units.Unit;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.*;

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_UNIT_MOTOR_SEAL")
@DiscriminatorValue("70")
@Entity(name = "wedb$UnitMotorSeal")
public class UnitMotorSeal extends Unit {
    private static final long serialVersionUID = -8317339180977477199L;

    @Column(name = "UNIT_SIZE", length = 10)
    protected String unitSize;

    @Column(name = "CAPABILITY", length = 10)
    protected String capability;

    @Column(name = "MATERIAL_SPEC", length = 10)
    protected String materialSpec;

    @Column(name = "RUBBER_TYPE", length = 10)
    protected String rubberType;

    @Column(name = "CONFIGURATION", length = 10)
    protected String configuration;

    public void setConfiguration(MotorSealConfiguration configuration) {
        this.configuration = configuration == null ? null : configuration.getId();
    }

    public MotorSealConfiguration getConfiguration() {
        return configuration == null ? null : MotorSealConfiguration.fromId(configuration);
    }

    public void setCapability(MotorSealLoadCapability capability) {
        this.capability = capability == null ? null : capability.getId();
    }

    public MotorSealLoadCapability getCapability() {
        return capability == null ? null : MotorSealLoadCapability.fromId(capability);
    }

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

    public String getRubberType() {
        return rubberType;
    }

    public void setRubberType(String rubberType) {
        this.rubberType = rubberType;
    }

    @Override
    protected PartType getType() {
        return PartType.MOTOR_SEAL;
    }

    @Override
    public Class<? extends Part> getAssociatedPartClass() {
        return PartMotorSeal.class;
    }
}