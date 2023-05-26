package com.borets.wedb.entity.units

import com.borets.addons.pna.entity.Part
import com.borets.addons.pna.entity.PartType
import com.borets.wedb.AppBeans
import com.borets.wedb.constraints.CheckUnitUniqueSerial
import com.borets.wedb.entity.ActivityLog
import com.borets.wedb.entity.CompletionToolType
import com.borets.wedb.entity.CountryExt
import com.borets.wedb.entity.Manufacturer
import com.borets.wedb.entity.enums.SystemType
import com.borets.wedb.entity.enums.UnitCondition
import com.borets.wedb.entity.enums.UnitOwner
import com.borets.wedb.entity.enums.UnitStatus
import com.borets.wedb.entity.system.SystemUnit
import com.haulmont.cuba.core.entity.StandardEntity
import io.jmix.core.DataManager
import io.jmix.core.Messages
import io.jmix.core.entity.annotation.Listeners
import io.jmix.core.metamodel.annotation.DependsOnProperties
import io.jmix.core.metamodel.annotation.InstanceName
import io.jmix.core.metamodel.annotation.JmixEntity
import io.jmix.core.metamodel.annotation.JmixProperty
import io.jmix.core.validation.group.UiCrossFieldChecks
import io.jmix.data.DdlGeneration
import io.jmix.data.impl.lazyloading.NotInstantiatedList
import java.util.*
import javax.annotation.PostConstruct
import javax.persistence.*

@DdlGeneration(unmappedConstraints = ["FK_WEDB_UNIT_ON_PART_NUMBER"])
@JmixEntity
@Listeners("wedb_UnitEntityListener")
@CheckUnitUniqueSerial(groups = [UiCrossFieldChecks::class])
@DiscriminatorValue("0")
@DiscriminatorColumn(discriminatorType = DiscriminatorType.INTEGER)
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "WEDB_UNIT", indexes = [
    Index(name = "IDX_WEDB_UNIT_PART_NUMBER", columnList = "PART_NUMBER_ID"),
    Index(name = "IDX_WEDB_UNIT_COUNTRY", columnList = "COUNTRY_ID"),
    Index(name = "IDX_WEDB_UNIT_MANUFACTURER", columnList = "MANUFACTURER_ID"),
    Index(name = "IDX_WEDB_UNIT_ADDITIONAL_TYPE", columnList = "ADDITIONAL_TYPE_ID")
])
@Entity(name = "wedb\$Unit")
abstract class Unit : StandardEntity() {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COUNTRY_ID")
    var country: CountryExt? = null

    @Column(name = "SERIAL_NUMBER")
    var serialNumber: String? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PART_NUMBER_ID")
    var partNumber: Part? = null

    @Column(name = "PART_NUMBER_STRING")
    var partNumberString: String? = null

    @Column(name = "PART_DESCRIPTION")
    var partDescription: String? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MANUFACTURER_ID")
    var manufacturer: Manufacturer? = null

    @Column(name = "UNIT_TYPE")
    private var unitType: Int? = null

    @Column(name = "SYSTEM_TYPE")
    protected var systemType: String? = null

    @Column(name = "STATUS")
    protected var status: Int? = null

    @OrderBy("activityDate DESC, createTs DESC")
    @OneToMany(mappedBy = "unit")
    var activityLog: MutableList<ActivityLog> = NotInstantiatedList()

    @OneToMany(mappedBy = "unit")
    var systemUnits: MutableCollection<SystemUnit> = NotInstantiatedList()

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ADDITIONAL_TYPE_ID")
    var additionalType: CompletionToolType? = null

    @DependsOnProperties("systemUnits")
    @JmixProperty
    @Transient
    var own: Int? = null

    @DependsOnProperties("systemUnits")
    @JmixProperty
    @Transient
    var unitCondition: String? = null

    @DependsOnProperties("systemUnits")
    @JmixProperty
    @Transient
    var runlife: Int? = null

    @JmixProperty
    @DependsOnProperties("unitType", "additionalType")
    fun getUnionType() : String? {
        if (getUnitType() != null) {
            val messages = AppBeans.getBean(Messages::class.java)
            val joiner = StringJoiner(" - ")
            joiner.add(messages.getMessage(getUnitType()))
            if (additionalType != null) {
                joiner.add(additionalType!!.name)
            }
            return joiner.toString()
        }
        return null
    }

    @PostConstruct
    protected fun init(dataManager: DataManager) {
        setUnitType(type)
        setStatus(UnitStatus.READY)
        val countries = dataManager
                .load(CountryExt::class.java)
                .all()
                .list()
        if (countries.size == 1) {
            country = countries[0]
        }
        val manufacturerId = UUID.fromString(AppBeans.applicationContext.environment
                .getProperty("wedb.references.manufacturers.boretsId"))
        dataManager.load(Manufacturer::class.java)
                .id(manufacturerId)
                .optional()
                .ifPresent { manufacturer: Manufacturer? -> this.manufacturer = manufacturer }
    }

    protected abstract val type: PartType?
    fun setSystemType(systemType: SystemType?) {
        this.systemType = systemType?.id
    }

    fun getSystemType(): SystemType? {
        return if (systemType == null) null else SystemType.fromId(systemType!!)
    }

    fun setUnitType(unitType: PartType?) {
        this.unitType = unitType?.id
    }

    fun getUnitType(): PartType? {
        return if (unitType == null) null else PartType.fromId(unitType)
    }

    fun setStatus(status: UnitStatus?) {
        this.status = status?.id
    }

    fun getStatus(): UnitStatus? {
        return if (status == null) null else UnitStatus.fromId(status!!)
    }

    abstract val associatedPartClass: Class<out Part?>?

    protected fun getOwn() = own?.let { UnitOwner.fromId(own!!) }
    protected fun set(unitOwner: UnitOwner?) {
        own = unitOwner?.id
    }

    protected fun getUnitCondition() : UnitCondition? = unitCondition?.let { UnitCondition.fromId(unitCondition!!) }
    protected fun setUnitCondition(unitCondition: UnitCondition?) {
        this.unitCondition = unitCondition?.id
    }

    @InstanceName
    @DependsOnProperties("unitType", "serialNumber")
    open fun getInstanceName(): String? = String.format("%s (%s)", unitType, serialNumber)

    companion object {
        private const val serialVersionUID = -2579662365567828895L
    }
}