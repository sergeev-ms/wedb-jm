package com.borets.wedb.entity;

import com.borets.wedb.entity.enums.*;
import com.haulmont.cuba.core.entity.StandardEntity;
import io.jmix.core.DeletePolicy;
import io.jmix.core.entity.annotation.OnDelete;
import io.jmix.core.metamodel.annotation.*;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@JmixEntity
@Entity(name = "wedb_WellGeologyFluid")
@Table(name = "WEDB_WELL_GEOLOGY_FLUID")
public class WellGeologyFluid extends StandardEntity {
    private static final long serialVersionUID = -2265746206940633698L;

    @Column(name = "WELL_CLASS")
    protected String wellClass;

    @Column(name = "APPLICATION_TYPE")
    protected String applicationType;

    @Column(name = "FIELD_TYPE")
    protected String fieldType;

    @Column(name = "CASING_SIZE")
    protected String casingSize;

    @Column(name = "CASING_WEIGHT")
    protected String casingWeight;

    @Column(name = "TUBE_SIZE")
    protected String tubeSize;

    @Column(name = "GEOMETRY")
    protected String geometry;

    @DependsOnProperties(value = {""})
    @JmixProperty
    @Column(name = "TVD", precision = 19, scale = 2)
    protected BigDecimal tvd;

    @DependsOnProperties(value = {""})
    @JmixProperty
    @Column(name = "DEPTH", precision = 19, scale = 2)
    protected BigDecimal depth;

    @DependsOnProperties(value = {""})
    @JmixProperty
    @Column(name = "LENGTH", precision = 19, scale = 2)
    protected BigDecimal length;

    @DependsOnProperties(value = {""})
    @JmixProperty
    @Column(name = "TOP_PERFS", precision = 19, scale = 2)
    protected BigDecimal topPerfs;

    @Column(name = "ENERGY_SOURCE")
    protected Integer energySource;

    @Temporal(TemporalType.DATE)
    @Column(name = "AGE")
    protected Date age;

    @Column(name = "DEPTH_GROUP")
    protected String depthGroup;

    @DependsOnProperties(value = {""})
    @JmixProperty
    @Column(name = "PRODUCTIVITY_INDEX", precision = 19, scale = 2)
    protected BigDecimal productivityIndex;

    @NumberFormat(pattern = "0.##", decimalSeparator = ".")
    @Column(name = "SOLIDS", precision = 19, scale = 2)
    protected BigDecimal solids;

    @NumberFormat(pattern = "0.##", decimalSeparator = ".")
    @Column(name = "VISCOSITY", precision = 19, scale = 2)
    protected BigDecimal viscosity;

    @Column(name = "SCALE")
    protected String scale;

    @NumberFormat(pattern = "0.##", decimalSeparator = ".")
    @Column(name = "GAS_CONTENT", precision = 19, scale = 2)
    protected BigDecimal gasContent;

    @DependsOnProperties(value = {""})
    @JmixProperty
    @Column(name = "GAS_OIL_RATIO", precision = 19, scale = 2)
    protected BigDecimal gasOilRatio;

    @DependsOnProperties(value = {""})
    @JmixProperty
    @Column(name = "GAS_LIQUID_RATIO", precision = 19, scale = 2)
    private BigDecimal gasLiquidRatio;

    @DependsOnProperties(value = {""})
    @JmixProperty
    @Column(name = "TEMPERATURE", precision = 19, scale = 2)
    protected BigDecimal temperature;

    @Column(name = "PARAFINES")
    protected String parafines;

    @Column(name = "CORROSION")
    protected String corrosion;

    @NumberFormat(pattern = "0.###", decimalSeparator = ".")
    @Column(name = "H2S", precision = 19, scale = 3)
    protected BigDecimal h2s;

    @NumberFormat(pattern = "0.###", decimalSeparator = ".")
    @Column(name = "CO2", precision = 19, scale = 3)
    protected BigDecimal co2;

    @NumberFormat(pattern = "0.###", decimalSeparator = ".")
    @Column(name = "OIL_GRAVITY", precision = 19, scale = 3)
    protected BigDecimal oilGravity;

    @NumberFormat(pattern = "0.###", decimalSeparator = ".")
    @Column(name = "WATERCUT", precision = 19, scale = 3)
    protected BigDecimal watercut;

    @DependsOnProperties(value = {""})
    @JmixProperty
    @Column(name = "BOTTOM_PRESSURE", precision = 19, scale = 2)
    protected BigDecimal bottomPressure;

    @DependsOnProperties(value = {""})
    @JmixProperty
    @Column(name = "BUBBLE_PRESSURE", precision = 19, scale = 2)
    protected BigDecimal bubblePressure;

    @DependsOnProperties(value = {""})
    @JmixProperty
    @Column(name = "RESERVOIR_PRESSURE", precision = 19, scale = 2)
    protected BigDecimal reservoirPressure;

    @Composition
    @OnDelete(DeletePolicy.CASCADE)
    @OneToMany(mappedBy = "wellGeologyFluid")
    @OrderBy("order")
    private List<WellCasingDetail> casingDetails;

    @Composition
    @OnDelete(DeletePolicy.CASCADE)
    @OneToMany(mappedBy = "wellGeologyFluid")
    @OrderBy("order")
    private List<WellTubingDetail> tubingDetails;

    public BigDecimal getGasLiquidRatio() {
        return gasLiquidRatio;
    }

    public void setGasLiquidRatio(BigDecimal gasLiquidRatio) {
        this.gasLiquidRatio = gasLiquidRatio;
    }

    public List<WellTubingDetail> getTubingDetails() {
        return tubingDetails;
    }

    public void setTubingDetails(List<WellTubingDetail> tubingDetails) {
        this.tubingDetails = tubingDetails;
    }

    public List<WellCasingDetail> getCasingDetails() {
        return casingDetails;
    }

    public void setCasingDetails(List<WellCasingDetail> casingDetails) {
        this.casingDetails = casingDetails;
    }

    public void setGasOilRatio(BigDecimal gasOilRatio) {
        this.gasOilRatio = gasOilRatio;
    }

    public BigDecimal getGasOilRatio() {
        return gasOilRatio;
    }


    public BigDecimal getOilGravity() {
        return oilGravity;
    }

    public void setOilGravity(BigDecimal oilGravity) {
        this.oilGravity = oilGravity;
    }


    public BigDecimal getWatercut() {
        return watercut;
    }

    public void setWatercut(BigDecimal watercut) {
        this.watercut = watercut;
    }


    public BigDecimal getCo2() {
        return co2;
    }

    public void setCo2(BigDecimal co2) {
        this.co2 = co2;
    }


    public BigDecimal getH2s() {
        return h2s;
    }

    public void setH2s(BigDecimal h2s) {
        this.h2s = h2s;
    }


    public void setProductivityIndex(BigDecimal productivityIndex) {
        this.productivityIndex = productivityIndex;
    }

    public BigDecimal getProductivityIndex() {
        return productivityIndex;
    }

    public void setReservoirPressure(BigDecimal reservoirPressure) {
        this.reservoirPressure = reservoirPressure;
    }

    public BigDecimal getReservoirPressure() {
        return reservoirPressure;
    }


    public BigDecimal getGasContent() {
        return gasContent;
    }

    public void setGasContent(BigDecimal gasContent) {
        this.gasContent = gasContent;
    }


    public BigDecimal getTemperature() {
        return temperature;
    }

    public void setTemperature(BigDecimal temperature) {
        this.temperature = temperature;
    }


    public BigDecimal getViscosity() {
        return viscosity;
    }

    public void setViscosity(BigDecimal viscosity) {
        this.viscosity = viscosity;
    }

    public BigDecimal getSolids() {
        return solids;
    }

    public void setSolids(BigDecimal solids) {
        this.solids = solids;
    }

    public WellCasingSize getCasingSize() {
        return casingSize == null ? null : WellCasingSize.fromId(casingSize);
    }

    public void setCasingSize(WellCasingSize casingSize) {
        this.casingSize = casingSize == null ? null : casingSize.getId();
    }

    public Date getAge() {
        return age;
    }

    public void setAge(Date age) {
        this.age = age;
    }

    public BigDecimal getBubblePressure() {
        return bubblePressure;
    }

    public void setBubblePressure(BigDecimal bubblePressure) {
        this.bubblePressure = bubblePressure;
    }

    public BigDecimal getBottomPressure() {
        return bottomPressure;
    }

    public void setBottomPressure(BigDecimal bottomPressure) {
        this.bottomPressure = bottomPressure;
    }

    public BigDecimal getLength() {
        return length;
    }

    public void setLength(BigDecimal length) {
        this.length = length;
    }

    public BigDecimal getTvd() {
        return tvd;
    }

    public void setTvd(BigDecimal tvd) {
        this.tvd = tvd;
    }


    public BigDecimal getDepth() {
        return depth;
    }

    public void setDepth(BigDecimal depth) {
        this.depth = depth;
    }

    public BigDecimal getTopPerfs() {
        return topPerfs;
    }

    public void setTopPerfs(BigDecimal topPerfs) {
        this.topPerfs = topPerfs;
    }

    public WellClass getWellClass() {
        return wellClass == null ? null : WellClass.fromId(wellClass);
    }

    public void setWellClass(WellClass wellClass) {
        this.wellClass = wellClass == null ? null : wellClass.getId();
    }


    public WellApplicationType getApplicationType() {
        return applicationType == null ? null : WellApplicationType.fromId(applicationType);
    }

    public void setApplicationType(WellApplicationType applicationType) {
        this.applicationType = applicationType == null ? null : applicationType.getId();
    }

    public WellFieldType getFieldType() {
        return fieldType == null ? null : WellFieldType.fromId(fieldType);
    }

    public void setFieldType(WellFieldType fieldType) {
        this.fieldType = fieldType == null ? null : fieldType.getId();
    }


    public void setCasingWeight(WellCasingWeight casingWeight) {
        this.casingWeight = casingWeight == null ? null : casingWeight.getId();
    }

    public WellCasingWeight getCasingWeight() {
        return casingWeight == null ? null : WellCasingWeight.fromId(casingWeight);
    }

    public void setTubeSize(WellTubeSize tubeSize) {
        this.tubeSize = tubeSize == null ? null : tubeSize.getId();
    }

    public WellTubeSize getTubeSize() {
        return tubeSize == null ? null : WellTubeSize.fromId(tubeSize);
    }

    public void setGeometry(WellGeometry geometry) {
        this.geometry = geometry == null ? null : geometry.getId();
    }

    public WellGeometry getGeometry() {
        return geometry == null ? null : WellGeometry.fromId(geometry);
    }


    public void setEnergySource(WellEnergySource energySource) {
        this.energySource = energySource == null ? null : energySource.getId();
    }

    public WellEnergySource getEnergySource() {
        return energySource == null ? null : WellEnergySource.fromId(energySource);
    }

    public void setScale(WellScale scale) {
        this.scale = scale == null ? null : scale.getId();
    }

    public WellScale getScale() {
        return scale == null ? null : WellScale.fromId(scale);
    }

    public void setParafines(WellParaffines parafines) {
        this.parafines = parafines == null ? null : parafines.getId();
    }

    public WellParaffines getParafines() {
        return parafines == null ? null : WellParaffines.fromId(parafines);
    }

    public void setCorrosion(WellCorrosion corrosion) {
        this.corrosion = corrosion == null ? null : corrosion.getId();
    }

    public WellCorrosion getCorrosion() {
        return corrosion == null ? null : WellCorrosion.fromId(corrosion);
    }

    public void setDepthGroup(WellDepthGroup depthGroup) {
        this.depthGroup = depthGroup == null ? null : depthGroup.getId();
    }

    public WellDepthGroup getDepthGroup() {
        return depthGroup == null ? null : WellDepthGroup.fromId(depthGroup);
    }

    public static List<String> getPropertiesList() {
        return List.of("wellClass", "applicationType", "fieldType",
                "casingSize", "casingWeight", "tubeSize", "geometry", "tvd", "depth", "length", "topPerfs",
                "energySource", "age", "depthGroup", "productivityIndex", "solids", "viscosity", "scale",
                "gasContent", "gasOilRatio", "gasLiquidRatio", "temperature", "parafines", "corrosion", "h2s", "co2",
                "oilGravity", "watercut", "bottomPressure", "bubblePressure", "reservoirPressure");
    }

}