package com.borets.wedb.entity;

import com.haulmont.cuba.core.entity.BaseStringIdEntity;
import com.haulmont.cuba.core.global.DdlGeneration;
import io.jmix.core.metamodel.annotation.JmixEntity;

import javax.persistence.*;
import java.util.Date;

@JmixEntity
@DdlGeneration(value = DdlGeneration.DbScriptGenerationMode.CREATE_ONLY)
@Table(name = "WELL_DWH_EXCEL")
@Entity(name = "wedb$WellDwhExcel")
public class WellDwhExcel extends BaseStringIdEntity {
    private static final long serialVersionUID = 7411022216252521064L;

    @Column(name = "WELL_NAME", length = 45)
    protected String wellName;

    @Column(name = "LONGITUDE", length = 60)
    protected String longitude;

    @Column(name = "LATITUDE", length = 60)
    protected String latitude;

    @Column(name = "CUSTOMER_NAME", length = 30)
    protected String customerName;

    @Column(name = "COUNTRY", length = 50)
    protected String country;

    @Column(name = "AREA", length = 50)
    protected String area;

    @Column(name = "DISTRICT", length = 50)
    protected String district;

    @Column(name = "CUSTOMER", length = 50)
    protected String customer;

    @Column(name = "BASIN_NAME", length = 50)
    protected String basinName;

    @Column(name = "OILFIELD_NAME", length = 50)
    protected String oilfieldName;

    @Column(name = "RESERVOIR_NAME", length = 50)
    protected String reservoirName;

    @Column(name = "PAD_NAME", length = 50)
    protected String padName;

    @Column(name = "API_WO_DASHES", length = 50)
    protected String apiWoDashes;

    @Column(name = "WELL_CLASS", length = 50)
    protected String wellClass;

    @Column(name = "APPLICATION_TYPE", length = 50)
    protected String applicationType;

    @Column(name = "FIELD_TYPE", length = 50)
    protected String fieldType;

    @Column(name = "CASING_SIZE", length = 10)
    protected String casingSize;

    @Column(name = "CASING_WEIGHT", length = 10)
    protected String casingWeight;

    @Column(name = "TUBE_SIZE", length = 10)
    protected String tubeSize;

    @Column(name = "GEOMETRY", length = 15)
    protected String geometry;

    @Column(name = "TVD")
    protected Integer tvd;

    @Column(name = "MD")
    protected Integer md;

    @Column(name = "LENGTH")
    protected Integer length;

    @Column(name = "TOP_PERFS")
    protected Integer topPerfs;

    @Temporal(TemporalType.DATE)
    @Column(name = "OPEN_DATE")
    protected Date openDate;

    @Column(name = "DEPTH_GROUP", length = 10)
    protected String depthGroup;

    @Id
    @Column(name = "API_NUMBER", nullable = false, length = 30)
    protected String apiNumber;

    public void setWellName(String wellName) {
        this.wellName = wellName;
    }

    public String getWellName() {
        return wellName;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCountry() {
        return country;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getArea() {
        return area;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getDistrict() {
        return district;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public String getCustomer() {
        return customer;
    }

    public void setBasinName(String basinName) {
        this.basinName = basinName;
    }

    public String getBasinName() {
        return basinName;
    }

    public void setOilfieldName(String oilfieldName) {
        this.oilfieldName = oilfieldName;
    }

    public String getOilfieldName() {
        return oilfieldName;
    }

    public void setReservoirName(String reservoirName) {
        this.reservoirName = reservoirName;
    }

    public String getReservoirName() {
        return reservoirName;
    }

    public void setPadName(String padName) {
        this.padName = padName;
    }

    public String getPadName() {
        return padName;
    }

    public void setApiWoDashes(String apiWoDashes) {
        this.apiWoDashes = apiWoDashes;
    }

    public String getApiWoDashes() {
        return apiWoDashes;
    }

    public void setWellClass(String wellClass) {
        this.wellClass = wellClass;
    }

    public String getWellClass() {
        return wellClass;
    }

    public void setApplicationType(String applicationType) {
        this.applicationType = applicationType;
    }

    public String getApplicationType() {
        return applicationType;
    }

    public void setFieldType(String fieldType) {
        this.fieldType = fieldType;
    }

    public String getFieldType() {
        return fieldType;
    }

    public void setCasingSize(String casingSize) {
        this.casingSize = casingSize;
    }

    public String getCasingSize() {
        return casingSize;
    }

    public void setCasingWeight(String casingWeight) {
        this.casingWeight = casingWeight;
    }

    public String getCasingWeight() {
        return casingWeight;
    }

    public void setTubeSize(String tubeSize) {
        this.tubeSize = tubeSize;
    }

    public String getTubeSize() {
        return tubeSize;
    }

    public void setGeometry(String geometry) {
        this.geometry = geometry;
    }

    public String getGeometry() {
        return geometry;
    }

    public void setTvd(Integer tvd) {
        this.tvd = tvd;
    }

    public Integer getTvd() {
        return tvd;
    }

    public void setMd(Integer md) {
        this.md = md;
    }

    public Integer getMd() {
        return md;
    }

    public void setLength(Integer length) {
        this.length = length;
    }

    public Integer getLength() {
        return length;
    }

    public void setTopPerfs(Integer topPerfs) {
        this.topPerfs = topPerfs;
    }

    public Integer getTopPerfs() {
        return topPerfs;
    }

    public void setOpenDate(Date openDate) {
        this.openDate = openDate;
    }

    public Date getOpenDate() {
        return openDate;
    }

    public void setDepthGroup(String depthGroup) {
        this.depthGroup = depthGroup;
    }

    public String getDepthGroup() {
        return depthGroup;
    }

    public void setApiNumber(String apiNumber) {
        this.apiNumber = apiNumber;
    }

    public String getApiNumber() {
        return apiNumber;
    }

    @Override
    public String getId() {
        return apiNumber;
    }

    @Override
    public void setId(String id) {
        this.apiNumber = id;
    }


}