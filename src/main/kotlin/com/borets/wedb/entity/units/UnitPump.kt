package com.borets.wedb.entity.units

import com.borets.addons.pna.entity.*
import com.borets.wedb.entity.enums.PumpAssemblyType
import com.borets.wedb.entity.system.PumpFlowrate
import com.borets.wedb.entity.system.PumpSize
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.*

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_UNIT_PUMP", indexes = [Index(name = "IDX_WEDB_UNIT_PUMP_UNIT_SIZE", columnList = "UNIT_SIZE_ID"), Index(name = "IDX_WEDB_UNIT_PUMP_FLOWRATE", columnList = "FLOWRATE_ID")])
@DiscriminatorValue("10")
@Entity(name = "wedb\$UnitPump")
class UnitPump : Unit() {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "UNIT_SIZE_ID")
    var unitSize: PumpSize? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FLOWRATE_ID")
    var flowrate: PumpFlowrate? = null

    @Column(name = "ROTATION", length = 10)
    var rotation: String? = null

    @Column(name = "MATERIAL_SPEC", length = 10)
    var materialSpec: String? = null

    @Column(name = "BEARINGS_SCHEME", length = 10)
    var bearingsScheme: String? = null

    @Column(name = "SHAFT_MATERIAL", length = 10)
    var shaftMaterial: String? = null

    @Column(name = "RUBBER_TYPE", length = 10)
    var rubberType: String? = null

    @Column(name = "SECTION_TYPE", length = 10)
    var sectionType: String? = null

    @Column(name = "LENGTH", length = 10)
    var length: String? = null

    @Column(name = "ASSEMBLY_TYPE", length = 10)
    private var assemblyType: String? = null

    @Column(name = "STAGE_MATERIAL", length = 10)
    var stageMaterial: String? = null

    @Column(name = "STAGE_COUNT", length = 10)
    var stageCount: String? = null

    fun getAssemblyType(): PumpAssemblyType? = assemblyType?.let { PumpAssemblyType.fromId(assemblyType!!) }
    fun setAssemblyType(assemblyType: PumpAssemblyType?) {
        this.assemblyType = assemblyType?.id
    }

    override val type: PartType
        get() = PartType.PUMP
    override val associatedPartClass: Class<out Part>
        get() = PartPump::class.java

    companion object {
        private const val serialVersionUID = -2238799554464967639L
    }
}