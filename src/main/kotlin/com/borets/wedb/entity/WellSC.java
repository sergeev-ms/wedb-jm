package com.borets.wedb.entity;

import com.borets.wedb.entity.enums.WellRemovalReason;
import com.haulmont.cuba.core.entity.BaseUuidEntity;
import com.haulmont.cuba.core.entity.Creatable;
import com.haulmont.cuba.core.entity.annotation.Lookup;
import com.haulmont.cuba.core.entity.annotation.LookupType;
import io.jmix.core.DeletePolicy;
import io.jmix.core.Metadata;
import io.jmix.core.entity.annotation.OnDelete;
import io.jmix.core.metamodel.annotation.Composition;
import io.jmix.core.metamodel.annotation.JmixEntity;
import io.jmix.core.metamodel.annotation.NumberFormat;

import javax.annotation.PostConstruct;
import javax.persistence.*;
import javax.validation.constraints.DecimalMax;
import javax.validation.constraints.DecimalMin;
import java.math.BigDecimal;
import java.util.Date;

@MappedSuperclass
@JmixEntity
public class WellSC extends BaseUuidEntity implements Creatable, HasGeoCoordinates {
    private static final long serialVersionUID = -3222184997848610317L;

    @Column(name = "WELL_API", nullable = false)
    protected String wellID;

    @Lookup(type = LookupType.DROPDOWN, actions = "lookup")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COUNTRY_ID")
    protected CountryExt country;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SERVICE_FACILITY_ID")
    protected ServiceFacility serviceFacility;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CUSTOMER_ID")
    protected Customer customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "AREA_ID")
    protected Area area;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "DISTRICT_ID")
    protected District district;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "BASIN_ID")
    protected Basin basin;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "OILFIELD_ID")
    protected Oilfield oilfield;

    @Lookup(type = LookupType.DROPDOWN, actions = {"lookup", "clear"})
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "RESERVOIR_ID")
    protected Reservoir reservoir;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PAD_ID")
    protected Pad pad;

    @Column(name = "WELL_NAME", nullable = false)
    protected String wellName;

    @Column(name = "IS_GEO_APPROX")
    protected Boolean isGeoApprox;

    @DecimalMax(message = "Latitude can`t be grater then 90.", value = "90")
    @DecimalMin(message = "Latitude can`t be less then -90.", value = "-90")
    @NumberFormat(pattern = "##0.################", decimalSeparator = ".")
    @Column(name = "WELL_COORDINATE_LATITUDE", precision = 19, scale = 16)
    protected BigDecimal wellCoordinateLatitude;

    @DecimalMax(message = "Longitude can`t be grater then 180.", value = "180")
    @DecimalMin(message = "Longitude can`t be less then -180.", value = "-180")
    @NumberFormat(pattern = "##0.################", decimalSeparator = ".")
    @Column(name = "WELL_COORDINATE_LONGITUDE", precision = 19, scale = 16)
    protected BigDecimal wellCoordinateLongitude;

    @JoinColumn(name = "GEOLOGY_FLUID_ID")
    @OneToOne(fetch = FetchType.LAZY)
    @OnDelete(DeletePolicy.CASCADE)
    @Composition
    protected WellGeologyFluid geologyFluid;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "INSTALL_DATE")
    protected Date installDate;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "REMOVAL_DATE")
    protected Date removalDate;

    @Column(name = "REMOVAL_REASON")
    protected Integer removalReason;

    @Column(name = "CREATE_TS")
    protected Date createTs;

    @Column(name = "CREATED_BY", length = 50)
    protected String createdBy;

    public Date getInstallDate() {
        return installDate;
    }

    public void setInstallDate(Date installDate) {
        this.installDate = installDate;
    }

    public WellRemovalReason getRemovalReason() {
        return removalReason == null ? null : WellRemovalReason.fromId(removalReason);
    }

    public void setRemovalReason(WellRemovalReason removalReason) {
        this.removalReason = removalReason == null ? null : removalReason.getId();
    }

    public Date getRemovalDate() {
        return removalDate;
    }

    public void setRemovalDate(Date removalDate) {
        this.removalDate = removalDate;
    }

    public Boolean getIsGeoApprox() {
        return isGeoApprox;
    }

    public void setIsGeoApprox(Boolean isGeoApprox) {
        this.isGeoApprox = isGeoApprox;
    }


    public void setGeologyFluid(WellGeologyFluid geologyFluid) {
        this.geologyFluid = geologyFluid;
    }

    public WellGeologyFluid getGeologyFluid() {
        return geologyFluid;
    }


    public void setReservoir(Reservoir reservoir) {
        this.reservoir = reservoir;
    }

    public Reservoir getReservoir() {
        return reservoir;
    }


    public void setPad(Pad pad) {
        this.pad = pad;
    }

    public Pad getPad() {
        return pad;
    }


    public void setOilfield(Oilfield oilfield) {
        this.oilfield = oilfield;
    }

    public Oilfield getOilfield() {
        return oilfield;
    }


    public void setBasin(Basin basin) {
        this.basin = basin;
    }

    public Basin getBasin() {
        return basin;
    }


    public District getDistrict() {
        return district;
    }

    public void setDistrict(District district) {
        this.district = district;
    }

    public Area getArea() {
        return area;
    }

    public void setArea(Area area) {
        this.area = area;
    }

    public void setCreateTs(Date createTs) {
        this.createTs = createTs;
    }

    public Date getCreateTs() {
        return createTs;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getCreatedBy() {
        return createdBy;
    }


    public void setWellID(String wellID) {
        this.wellID = wellID;
    }

    public String getWellID() {
        return wellID;
    }

    public void setCountry(CountryExt country) {
        this.country = country;
    }

    public CountryExt getCountry() {
        return country;
    }


    public void setServiceFacility(ServiceFacility serviceFacility) {
        this.serviceFacility = serviceFacility;
    }

    public ServiceFacility getServiceFacility() {
        return serviceFacility;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setWellName(String wellName) {
        this.wellName = wellName;
    }

    public String getWellName() {
        return wellName;
    }

    public BigDecimal getWellCoordinateLatitude() {
        return wellCoordinateLatitude;
    }

    public void setWellCoordinateLatitude(BigDecimal wellCoordinateLatitude) {
        this.wellCoordinateLatitude = wellCoordinateLatitude;
    }

    public BigDecimal getWellCoordinateLongitude() {
        return wellCoordinateLongitude;
    }

    public void setWellCoordinateLongitude(BigDecimal wellCoordinateLongitude) {
        this.wellCoordinateLongitude = wellCoordinateLongitude;
    }

    @Override
    public BigDecimal getLatitude() {
        return getWellCoordinateLatitude();
    }

    @Override
    public BigDecimal getLongitude() {
        return getWellCoordinateLongitude();
    }

    @PostConstruct
    public void postConstruct(Metadata metadata) {
        setGeologyFluid(metadata.create(WellGeologyFluid.class));
    }
}