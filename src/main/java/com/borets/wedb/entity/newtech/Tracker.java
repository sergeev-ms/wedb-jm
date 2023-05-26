package com.borets.wedb.entity.newtech;

import com.borets.addons.pna.entity.Part;
import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.User;
import com.borets.wedb.entity.ft.FieldTrial;
import com.borets.wedb.entity.units.Unit;
import com.haulmont.cuba.core.entity.StandardEntity;
import com.haulmont.cuba.core.global.AppBeans;
import com.haulmont.cuba.core.global.PersistenceHelper;
import com.haulmont.cuba.core.global.UserSessionSource;
import io.jmix.core.DataManager;
import io.jmix.core.MessageTools;
import io.jmix.core.Metadata;
import io.jmix.core.TimeSource;
import io.jmix.core.metamodel.annotation.DependsOnProperties;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import io.jmix.core.metamodel.annotation.JmixProperty;
import io.jmix.data.DdlGeneration;

import javax.annotation.PostConstruct;
import javax.persistence.*;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

@DdlGeneration(unmappedConstraints = {"FK_WEDB_TRACKER_ON_PART", "IDX_WEDB_TRACKER_PART"})
@JmixEntity
@Table(name = "WEDB_TRACKER", indexes = {
        @Index(name = "IDX_WEDB_TRACKER_COUNTRY", columnList = "COUNTRY_ID"),
        @Index(name = "IDX_WEDB_TRACKER_TECH_TYPE", columnList = "TECH_TYPE_ID"),
        @Index(name = "IDX_WEDB_TRACKER_PART", columnList = "PART_ID"),
        @Index(name = "IDX_WEDB_TRACKER_UNIT", columnList = "UNIT_ID"),
        @Index(name = "IDX_WEDB_TRACKER_AUTHOR", columnList = "AUTHOR_ID"),
        @Index(name = "IDX_WEDB_TRACKER_FIELD_TRIAL", columnList = "FIELD_TRIAL_ID")
})
@Entity(name = "wedb_Tracker")
public class Tracker extends StandardEntity {
    private static final long serialVersionUID = -6097486578495175676L;

    @Column(name = "NUMBER_", length = 20)
    private String number;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COUNTRY_ID")
    private CountryExt country;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TECH_TYPE_ID")
    private TechType techType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PART_ID")
    private Part part;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "UNIT_ID")
    private Unit unit;

    @Column(name = "RFQ_NUMBER")
    private String rfqNumber;

    @Column(name = "STATUS")
    private Integer status = TrackerStatus.ORDERED.getId();

    @Column(name = "WELL_SELECTED")
    private Boolean wellSelected = false;

    @Column(name = "WELL_ID")
    private String wellId;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "PO_DATE")
    private Date poDate;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "EXW_PLANNED_DATE")
    private Date exwPlannedDate;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "EXW_ACTUAL_DATE")
    private Date exwActualDate;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ESTIMATED_SHIP_DATE")
    private Date estimatedShipDate;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CONFIRMED_SHIP_DATE")
    private Date confirmedShipDate;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ESTIMATED_ARRIVAL_DATE")
    private Date estimatedArrivalDate;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ACTUAL_ARRIVAL")
    private Date actualArrival;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ESTIMATE_INSTALL_DATE")
    private Date estimateInstallDate;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ACTUAL_INSTALL_DATE")
    private Date actualInstallDate;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "INFO_UPDATED")
    private Date infoUpdated;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "AUTHOR_ID")
    private User author;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FIELD_TRIAL_ID")
    private FieldTrial fieldTrial;

    @Column(name = "IS_HISTORICAL")
    private Boolean isHistorical = false;

    public Boolean getIsHistorical() {
        return isHistorical;
    }

    public void setIsHistorical(Boolean isHistorical) {
        this.isHistorical = isHistorical;
    }

    public FieldTrial getFieldTrial() {
        return fieldTrial;
    }

    public void setFieldTrial(FieldTrial fieldTrial) {
        this.fieldTrial = fieldTrial;
    }

    public User getAuthor() {
        return author;
    }

    public void setAuthor(User author) {
        this.author = author;
    }

    @DependsOnProperties({"infoUpdated"})
    @JmixProperty
    public Integer getInfoUpdatedDays() {
        return getDaysBetween(infoUpdated, null, true);
    }

    public Date getInfoUpdated() {
        return infoUpdated;
    }

    public void setInfoUpdated(Date infoUpdated) {
        this.infoUpdated = infoUpdated;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getNumber() {
        return number;
    }

    @DependsOnProperties(value = {"exwPlannedDate", "exwActualDate"})
    @JmixProperty
    public Integer getDiscrepancy() {
        return getDaysBetween(exwPlannedDate, exwActualDate);
    }

    @DependsOnProperties(value = {"poDate", "exwActualDate"})
    @JmixProperty
    public Integer getManufacturedDays() {
        return getDaysBetween(poDate, exwActualDate, true);
    }

    @DependsOnProperties(value = {"confirmedShipDate", "actualArrival"})
    @JmixProperty
    public Integer getShipmentDays() {
        return getDaysBetween(confirmedShipDate, actualArrival, true);
    }

    @DependsOnProperties(value = {"estimatedArrivalDate", "actualArrival"})
    @JmixProperty
    public Integer getShipmentDiscrepancy() {
        return getDaysBetween(estimatedArrivalDate, actualArrival);
    }

    @DependsOnProperties(value = {"actualArrival", "actualInstallDate"})
    @JmixProperty
    public Integer getShelfLife() {
        return getDaysBetween(actualArrival, actualInstallDate, true);
    }

    private int getDaysBetween(Date date1, Date date2, boolean calculateWithCurrentDate) {
        if (date2 == null && calculateWithCurrentDate) {
            final TimeSource timeSource = AppBeans.get(TimeSource.class);
            date2 = timeSource.currentTimestamp();
        }
        if (date1 != null && date2 != null) {
            return ((Long) ChronoUnit.DAYS
                    .between(Instant.ofEpochMilli(date1.getTime()), Instant.ofEpochMilli(date2.getTime())))
                    .intValue();
        } else {
            return 0;
        }
    }

    private int getDaysBetween(Date date1, Date date2) {
        return getDaysBetween(date1, date2, false);
    }

    public Date getActualInstallDate() {
        return actualInstallDate;
    }

    public void setActualInstallDate(Date actualInstallDate) {
        this.actualInstallDate = actualInstallDate;
    }

    public Date getEstimateInstallDate() {
        return estimateInstallDate;
    }

    public void setEstimateInstallDate(Date estimateInstallDate) {
        this.estimateInstallDate = estimateInstallDate;
    }

    public Date getActualArrival() {
        return actualArrival;
    }

    public void setActualArrival(Date actualArrival) {
        this.actualArrival = actualArrival;
    }

    public Date getEstimatedArrivalDate() {
        return estimatedArrivalDate;
    }

    public void setEstimatedArrivalDate(Date estimatedArrivalDate) {
        this.estimatedArrivalDate = estimatedArrivalDate;
    }

    public Date getConfirmedShipDate() {
        return confirmedShipDate;
    }

    public void setConfirmedShipDate(Date confirmedShipDate) {
        this.confirmedShipDate = confirmedShipDate;
    }

    public Date getEstimatedShipDate() {
        return estimatedShipDate;
    }

    public void setEstimatedShipDate(Date estimatedShipDate) {
        this.estimatedShipDate = estimatedShipDate;
    }


    public Date getExwPlannedDate() {
        return exwPlannedDate;
    }

    public void setExwPlannedDate(Date exwDate) {
        this.exwPlannedDate = exwDate;
    }

    public Date getPoDate() {
        return poDate;
    }

    public void setPoDate(Date poDate) {
        this.poDate = poDate;
    }

    public String getWellId() {
        return wellId;
    }

    public void setWellId(String wellId) {
        this.wellId = wellId;
    }

    public Boolean getWellSelected() {
        return wellSelected;
    }

    public void setWellSelected(Boolean wellSelected) {
        this.wellSelected = wellSelected;
    }

    public TrackerStatus getStatus() {
        return status == null ? null : TrackerStatus.fromId(status);
    }

    public void setStatus(TrackerStatus status) {
        this.status = status == null ? null : status.getId();
    }

    public String getRfqNumber() {
        return rfqNumber;
    }

    public void setRfqNumber(String rfqNumber) {
        this.rfqNumber = rfqNumber;
    }

    public Unit getUnit() {
        return unit;
    }

    public void setUnit(Unit unit) {
        this.unit = unit;
    }

    public Part getPart() {
        return part;
    }

    public void setPart(Part part) {
        this.part = part;
    }

    public TechType getTechType() {
        return techType;
    }

    public void setTechType(TechType techType) {
        this.techType = techType;
    }

    public CountryExt getCountry() {
        return country;
    }

    public void setCountry(CountryExt country) {
        this.country = country;
    }

    public Date getExwActualDate() {
        return exwActualDate;
    }

    public void setExwActualDate(Date exwActualDate) {
        this.exwActualDate = exwActualDate;
    }

    @DependsOnProperties({"number"})
    @InstanceName
    public String getNameOfInstance() {
        final MessageTools messageTools = AppBeans.get(MessageTools.class);
        final Metadata metadata = AppBeans.get(Metadata.class);
        final boolean isNew = PersistenceHelper.isNew(this);
        String namePattern;
        String instanceName;
        final String message = messageTools.getEntityCaption(metadata.getClass(this.getClass()));
        if (isNew) {
            namePattern = "%s";
            instanceName = String.format(namePattern, message);
        } else {
            namePattern = "%s %s";
            instanceName = String.format(namePattern, message, getNumber());
        }
        return instanceName;
    }

    @PostConstruct
    public void postConstruct(DataManager dataManager, UserSessionSource userSessionSource) {
        dataManager.load(CountryExt.class)
                .all()
                .optional()
                .ifPresent(this::setCountry);
        if (userSessionSource.checkCurrentUserSession()) {
            final User user = ((User) userSessionSource.getUserSession().getUser());
            setAuthor(user);
        }
    }
}