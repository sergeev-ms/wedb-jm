package com.borets.wedb.entity.units;

import com.borets.addons.pna.entity.Part;
import com.borets.addons.pna.entity.PartSensor;
import com.borets.addons.pna.entity.PartType;
import com.borets.wedb.entity.units.Unit;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.*;

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_UNIT_SENSOR")
@DiscriminatorValue("100")
@Entity(name = "wedb$UnitSensor")
public class UnitSensor extends Unit {
    private static final long serialVersionUID = -6581467127037883750L;

    @Column(name = "UNIT_SIZE", length = 10)
    protected String unitSize;

    @Column(name = "MATERIAL_SPEC", length = 10)
    protected String materialSpec;

    @Column(name = "SERIES", length = 15)
    protected String series;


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

    public String getSeries() {
        return series;
    }

    public void setSeries(String series) {
        this.series = series;
    }

    @Override
    protected PartType getType() {
        return PartType.SENSOR;
    }

    @Override
    public Class<? extends Part> getAssociatedPartClass() {
        return PartSensor.class;
    }
}