package com.borets.wedb.entity.units;

import com.borets.addon.pn.entity.Part;
import com.borets.addon.pn.entity.PartType;
import com.borets.wedb.config.WedbGlobalConfig;
import com.borets.wedb.constraints.CheckUnitUniqueSerial;
import com.borets.wedb.entity.ActivityLog;
import com.borets.wedb.entity.CompletionToolType;
import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.Manufacturer;
import com.borets.wedb.entity.enums.SystemType;
import com.borets.wedb.entity.enums.UnitCondition;
import com.borets.wedb.entity.enums.UnitOwner;
import com.borets.wedb.entity.enums.UnitStatus;
import com.borets.wedb.entity.system.SystemUnit;
import com.haulmont.cuba.core.entity.StandardEntity;
import com.haulmont.cuba.core.entity.annotation.PublishEntityChangedEvents;
import com.haulmont.cuba.core.global.*;
import com.haulmont.cuba.core.global.validation.groups.UiCrossFieldChecks;
import io.jmix.core.Messages;
import io.jmix.core.entity.annotation.Listeners;
import io.jmix.core.metamodel.annotation.DependsOnProperties;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import io.jmix.core.metamodel.annotation.JmixProperty;

import javax.annotation.PostConstruct;
import javax.persistence.*;
import java.util.Collection;
import java.util.List;
import java.util.StringJoiner;

@JmixEntity
@DdlGeneration(unmappedColumns = {"PART_NUMBER_ID"})
@Listeners("wedb_UnitEntityListener")
@PublishEntityChangedEvents
@CheckUnitUniqueSerial(groups = UiCrossFieldChecks.class)
@DiscriminatorValue("0")
@DiscriminatorColumn(name = "DTYPE", discriminatorType = DiscriminatorType.INTEGER)
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "WEDB_UNIT", indexes = {
        @Index(name = "IDX_WEDB_UNIT_PART_NUMBER", columnList = "PART_NUMBER_ID")
})
@Entity(name = "wedb$Unit")
public abstract class Unit extends StandardEntity {
    private static final long serialVersionUID = -2579662365567828895L;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COUNTRY_ID")
    protected CountryExt country;

    @Column(name = "SERIAL_NUMBER")
    protected String serialNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PART_NUMBER_ID")
    protected Part partNumber;

    @Column(name = "PART_NUMBER_STRING")
    private String partNumberString;

    @Column(name = "PART_DESCRIPTION")
    protected String partDescription;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "MANUFACTURER_ID")
    protected Manufacturer manufacturer;

    @Column(name = "UNIT_TYPE")
    protected Integer unitType;


    @Column(name = "SYSTEM_TYPE")
    protected String systemType;


    @Column(name = "STATUS")
    protected Integer status;

    @OrderBy("activityDate DESC, createTs DESC")
    @OneToMany(mappedBy = "unit")
    protected List<ActivityLog> activityLog;

    @OneToMany(mappedBy = "unit")
    private Collection<SystemUnit> systemUnits;

    @DependsOnProperties(value = "systemUnits")
    @JmixProperty
    @Transient
    private Integer own;

    @DependsOnProperties(value = "systemUnits")
    @JmixProperty
    @Transient
    private String unitCondition;

    @DependsOnProperties(value = "systemUnits")
    @JmixProperty
    @Transient
    private Integer runlife;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ADDITIONAL_TYPE_ID")
    private CompletionToolType additionalType;

    @DependsOnProperties(value = {"unitType", "additionalType"})
    @JmixProperty
    @Transient
    public String getUnionType() {
        if (getUnitType() != null) {
            final Messages messages = AppBeans.get(Messages.NAME, Messages.class);
            final StringJoiner joiner = new StringJoiner(" - ");
            joiner.add(messages.getMessage(getUnitType()));
            if (getAdditionalType() != null) {
                joiner.add(getAdditionalType().getName());
            }
            return joiner.toString();
        }
        return null;
    }

    public String getPartNumberString() {
        return partNumberString;
    }

    public void setPartNumberString(String partNumberString) {
        this.partNumberString = partNumberString;
    }

    public CompletionToolType getAdditionalType() {
        return additionalType;
    }

    public void setAdditionalType(CompletionToolType additionalType) {
        this.additionalType = additionalType;
    }

    public void setRunlife(Integer runlife) {
        this.runlife = runlife;
    }

    public Integer getRunlife() {
        return runlife;
    }

    public void setUnitCondition(UnitCondition unitCondition) {
        this.unitCondition = unitCondition == null ? null : unitCondition.getId();
    }

    public UnitCondition getUnitCondition() {
        return unitCondition == null ? null : UnitCondition.fromId(unitCondition);
    }

    public void setOwn(UnitOwner own) {
        this.own = own == null ? null : own.getId();
    }

    public UnitOwner getOwn() {
        return own == null ? null : UnitOwner.fromId(own);
    }

    @PostConstruct
    protected void init(DataManager dataManager, Configuration configuration) {
        setUnitType(getType());
        setStatus(UnitStatus.READY);

        final List<CountryExt> countries = dataManager.secure()
                .load(CountryExt.class)
                .list();
        if (countries.size() == 1) {
            setCountry(countries.get(0));
        }
        dataManager.load(Manufacturer.class)
                .id(configuration.getConfig(WedbGlobalConfig.class).getBoretsManufacturerId())
                .optional()
                .ifPresent(this::setManufacturer);
    }

    protected abstract PartType getType();


    public void setSystemType(SystemType systemType) {
        this.systemType = systemType == null ? null : systemType.getId();
    }

    public SystemType getSystemType() {
        return systemType == null ? null : SystemType.fromId(systemType);
    }

    public void setCountry(CountryExt country) {
        this.country = country;
    }

    public CountryExt getCountry() {
        return country;
    }

    public Part getPartNumber() {
        return partNumber;
    }

    public void setPartNumber(Part partNumber) {
        this.partNumber = partNumber;
    }

    public void setUnitType(PartType unitType) {
        this.unitType = unitType == null ? null : unitType.getId();
    }

    public PartType getUnitType() {
        return unitType == null ? null : PartType.fromId(unitType);
    }


    public void setPartDescription(String partDescription) {
        this.partDescription = partDescription;
    }

    public String getPartDescription() {
        return partDescription;
    }


    public void setStatus(UnitStatus status) {
        this.status = status == null ? null : status.getId();
    }

    public UnitStatus getStatus() {
        return status == null ? null : UnitStatus.fromId(status);
    }


    public void setActivityLog(List<ActivityLog> activityLog) {
        this.activityLog = activityLog;
    }

    public List<ActivityLog> getActivityLog() {
        return activityLog;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public Manufacturer getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(Manufacturer manufacturer) {
        this.manufacturer = manufacturer;
    }

    public Collection<SystemUnit> getSystemUnits() {
        return systemUnits;
    }

    public void setSystemUnits(Collection<SystemUnit> systemUnits) {
        this.systemUnits = systemUnits;
    }

    public abstract Class<? extends Part> getAssociatedPartClass();

    @DependsOnProperties({"unitType", "serialNumber"})
    @InstanceName
    public String getInstanceName() {
        return String.format("%s (%s)", unitType, serialNumber);
    }
}