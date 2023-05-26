package com.borets.wedb.entity

import com.borets.wedb.entity.enums.*
import io.jmix.core.DeletePolicy
import io.jmix.core.annotation.DeletedBy
import io.jmix.core.annotation.DeletedDate
import io.jmix.core.entity.annotation.JmixGeneratedValue
import io.jmix.core.entity.annotation.OnDelete
import io.jmix.core.metamodel.annotation.Composition
import io.jmix.core.metamodel.annotation.JmixEntity
import io.jmix.core.metamodel.annotation.NumberFormat
import io.jmix.core.metamodel.annotation.PropertyDatatype
import io.jmix.data.impl.lazyloading.NotInstantiatedList
import org.springframework.data.annotation.CreatedBy
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedBy
import org.springframework.data.annotation.LastModifiedDate
import java.math.BigDecimal
import java.util.*
import javax.persistence.*

@JmixEntity
@Entity(name = "wedb_WellGeologyFluid")
@Table(name = "WEDB_WELL_GEOLOGY_FLUID")
open class WellGeologyFluid {
    //    private static final long serialVersionUID = -2265746206940633698L;
    @Column(name = "WELL_CLASS", length = 50)
    var wellClass: String? = null

    @Column(name = "APPLICATION_TYPE", length = 50)
    protected var applicationType: String? = null

    @Column(name = "FIELD_TYPE", length = 50)
    protected var fieldType: String? = null

    @Column(name = "CASING_SIZE", length = 50)
    protected var casingSize: String? = null

    @Column(name = "CASING_WEIGHT", length = 50)
    protected var casingWeight: String? = null

    @Column(name = "TUBE_SIZE", length = 50)
    protected var tubeSize: String? = null

    @Column(name = "GEOMETRY", length = 50)
    protected var geometry: String? = null

    @PropertyDatatype("Length")
    @Column(name = "TVD")
    var tvd: BigDecimal? = null

    @PropertyDatatype("Length")
    @Column(name = "DEPTH")
    var depth: BigDecimal? = null

    @PropertyDatatype("Length")
    @Column(name = "LENGTH")
    var length: BigDecimal? = null

    @PropertyDatatype("Length")
    @Column(name = "TOP_PERFS")
    var topPerfs: BigDecimal? = null

    @Column(name = "ENERGY_SOURCE")
    protected var energySource: Int? = null

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "AGE")
    var age: Date? = null

    @Column(name = "DEPTH_GROUP", length = 50)
    protected var depthGroup: String? = null

    @PropertyDatatype("ProductivityIndex")
    @Column(name = "PRODUCTIVITY_INDEX")
    var productivityIndex: BigDecimal? = null

    @NumberFormat(pattern = "0.##", decimalSeparator = ".")
    @Column(name = "SOLIDS", precision = 19, scale = 2)
    var solids: BigDecimal? = null

    @NumberFormat(pattern = "0.##", decimalSeparator = ".")
    @Column(name = "VISCOSITY", precision = 19, scale = 2)
    var viscosity: BigDecimal? = null

    @Column(name = "SCALE", length = 50)
    protected var scale: String? = null

    @NumberFormat(pattern = "0.##", decimalSeparator = ".")
    @Column(name = "GAS_CONTENT", precision = 19, scale = 2)
    var gasContent: BigDecimal? = null

    @PropertyDatatype("GasOilRatio")
    @Column(name = "GAS_OIL_RATIO")
    var gasOilRatio: BigDecimal? = null

    @PropertyDatatype("GasOilRatio")
    @Column(name = "GAS_LIQUID_RATIO")
    var gasLiquidRatio: BigDecimal? = null

    @PropertyDatatype("Temperature")
    @Column(name = "TEMPERATURE")
    var temperature: BigDecimal? = null

    @Column(name = "PARAFINES", length = 50)
    protected var parafines: String? = null

    @Column(name = "CORROSION", length = 50)
    protected var corrosion: String? = null

    @NumberFormat(pattern = "0.###", decimalSeparator = ".")
    @Column(name = "H2S", precision = 19, scale = 3)
    var h2s: BigDecimal? = null

    @NumberFormat(pattern = "0.###", decimalSeparator = ".")
    @Column(name = "CO2", precision = 19, scale = 3)
    var co2: BigDecimal? = null

    @NumberFormat(pattern = "0.###", decimalSeparator = ".")
    @Column(name = "OIL_GRAVITY", precision = 19, scale = 3)
    var oilGravity: BigDecimal? = null

    @NumberFormat(pattern = "0.###", decimalSeparator = ".")
    @Column(name = "WATERCUT", precision = 19, scale = 3)
    var watercut: BigDecimal? = null

    @PropertyDatatype("Pressure")
    @Column(name = "BOTTOM_PRESSURE")
    var bottomPressure: BigDecimal? = null

    @PropertyDatatype("Pressure")
    @Column(name = "BUBBLE_PRESSURE")
    var bubblePressure: BigDecimal? = null

    @PropertyDatatype("Pressure")
    @Column(name = "RESERVOIR_PRESSURE")
    var reservoirPressure: BigDecimal? = null

    @Composition
    @OnDelete(DeletePolicy.CASCADE)
    @OneToMany(mappedBy = "wellGeologyFluid")
    @OrderBy("order")
    var casingDetails: MutableList<WellCasingDetail> = NotInstantiatedList()

    @Composition
    @OnDelete(DeletePolicy.CASCADE)
    @OneToMany(mappedBy = "wellGeologyFluid")
    @OrderBy("order")
    var tubingDetails: MutableList<WellTubingDetail> = NotInstantiatedList()

    @JmixGeneratedValue
    @Column(name = "ID", nullable = false)
    @Id
    var id: UUID? = null

    @Column(name = "VERSION", nullable = false)
    @Version
    var version: Int? = null

    @CreatedBy
    @Column(name = "CREATED_BY", length = 50)
    var createdBy: String? = null

    @CreatedDate
    @Column(name = "CREATE_TS")
    @Temporal(TemporalType.TIMESTAMP)
    var createdDate: Date? = null

    @LastModifiedBy
    @Column(name = "UPDATED_BY", length = 50)
    var lastModifiedBy: String? = null

    @LastModifiedDate
    @Column(name = "UPDATE_TS")
    @Temporal(TemporalType.TIMESTAMP)
    var lastModifiedDate: Date? = null

    @DeletedBy
    @Column(name = "DELETED_BY", length = 50)
    var deletedBy: String? = null

    @DeletedDate
    @Column(name = "DELETE_TS")
    @Temporal(TemporalType.TIMESTAMP)
    var deletedDate: Date? = null

    fun getCasingSize(): WellCasingSize? = casingSize?.let { WellCasingSize.fromId(casingSize!!) }

    fun setCasingSize(casingSize: WellCasingSize?) {
        this.casingSize = casingSize?.id
    }

    fun getWellClass(): WellClass? = wellClass?.let { WellClass.fromId(wellClass!!) }

    fun setWellClass(wellClass: WellClass?) {
        this.wellClass = wellClass?.id
    }

    fun getApplicationType(): WellApplicationType? = applicationType?.let { WellApplicationType.fromId(applicationType!!) }

    fun setApplicationType(applicationType: WellApplicationType?) {
        this.applicationType = applicationType?.id
    }

    fun getFieldType(): WellFieldType? = fieldType?.let { WellFieldType.fromId(fieldType!!) }

    fun setFieldType(fieldType: WellFieldType?) {
        this.fieldType = fieldType?.id
    }

    fun getCasingWeight(): WellCasingWeight? = casingWeight?.let { WellCasingWeight.fromId(casingWeight!!) }

    fun setCasingWeight(casingWeight: WellCasingWeight?) {
        this.casingWeight = casingWeight?.id
    }

    fun getTubeSize(): WellTubeSize? = tubeSize.let { WellTubeSize.fromId(tubeSize!!) }


    fun setTubeSize(tubeSize: WellTubeSize?) {
        this.tubeSize = tubeSize?.id
    }

    fun getGeometry(): WellGeometry? = geometry.let { WellGeometry.fromId(geometry!!) }

    fun setGeometry(geometry: WellGeometry?) {
        this.geometry = geometry?.id
    }

    fun getEnergySource(): WellEnergySource? = energySource.let { WellEnergySource.fromId(energySource!!) }

    fun setEnergySource(energySource: WellEnergySource?) {
        this.energySource = energySource?.id
    }

    fun getScale(): WellScale? = scale?.let { WellScale.fromId(scale!!) }

    fun setScale(scale: WellScale?) {
        this.scale = scale?.id
    }

    fun getParafines(): WellParaffines? = parafines.let { WellParaffines.fromId(parafines!!) }

    fun setParafines(parafines: WellParaffines?) {
        this.parafines = parafines?.id
    }

    fun getCorrosion(): WellCorrosion? = corrosion?.let { WellCorrosion.fromId(corrosion!!) }

    fun setCorrosion(corrosion: WellCorrosion?) {
        this.corrosion = corrosion?.id
    }

    fun getDepthGroup(): WellDepthGroup? = depthGroup?.let { WellDepthGroup.fromId(depthGroup!!) }

    fun setDepthGroup(depthGroup: WellDepthGroup?) {
        this.depthGroup = depthGroup?.id
    }

    companion object {
        @JvmStatic
        val propertiesList: List<String>
            get() = listOf("wellClass", "applicationType", "fieldType",
                    "casingSize", "casingWeight", "tubeSize", "geometry", "tvd", "depth", "length", "topPerfs",
                    "energySource", "age", "depthGroup", "productivityIndex", "solids", "viscosity", "scale",
                    "gasContent", "gasOilRatio", "gasLiquidRatio", "temperature", "parafines", "corrosion", "h2s", "co2",
                    "oilGravity", "watercut", "bottomPressure", "bubblePressure", "reservoirPressure")
    }
}