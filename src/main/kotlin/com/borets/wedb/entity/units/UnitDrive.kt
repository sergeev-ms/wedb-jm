package com.borets.wedb.entity.units

import com.borets.addons.pna.entity.*
import com.borets.wedb.entity.enums.UnitPanelType
import io.jmix.core.metamodel.annotation.JmixEntity
import javax.persistence.*

@JmixEntity
@PrimaryKeyJoinColumn(name = "ID", referencedColumnName = "ID")
@Table(name = "WEDB_UNIT_DRIVE")
@DiscriminatorValue("110")
@Entity(name = "wedb\$UnitDrive")
class UnitDrive : Unit() {
    @Column(name = "POWER", length = 10)
    var power: String? = null

    @Column(name = "VOLTAGE", length = 20)
    var voltage: String? = null

    @Column(name = "PANEL_TYPE")
    private var panelType: Int? = null

    @Column(name = "ENCLOSURE_DESIGN", length = 10)
    var enclosureDesign: String? = null

    fun getPanelType(): UnitPanelType? = panelType?.let { UnitPanelType.fromId(panelType!!) }
    fun setPanelType(panelType: UnitPanelType?) {
        this.panelType = panelType?.id
    }

    override val type: PartType
        get() = PartType.DRIVE
    override val associatedPartClass: Class<out Part>
        get() = PartDrive::class.java

    companion object {
        private const val serialVersionUID = -6232176227910481248L
    }
}