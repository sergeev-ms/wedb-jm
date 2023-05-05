package com.borets.wedb.entity;

import com.haulmont.chile.core.annotations.NamePattern;
import com.haulmont.cuba.core.entity.BaseUuidEntity;
import com.haulmont.cuba.core.entity.Creatable;
import com.haulmont.cuba.core.entity.SoftDelete;
import io.jmix.core.annotation.DeletedBy;
import io.jmix.core.annotation.DeletedDate;
import io.jmix.core.metamodel.annotation.InstanceName;
import io.jmix.core.metamodel.annotation.JmixEntity;
import io.jmix.core.metamodel.annotation.NumberFormat;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;

import javax.annotation.PostConstruct;
import javax.persistence.*;
import javax.validation.constraints.DecimalMax;
import javax.validation.constraints.DecimalMin;
import java.math.BigDecimal;
import java.util.Date;

@JmixEntity
@Table(name = "WEDB_SERVICE_FACILITY")
@Entity(name = "wedb$ServiceFacility")
public class ServiceFacility extends BaseUuidEntity implements SoftDelete, Creatable, HasGeoCoordinates {
    private static final long serialVersionUID = 104333885381295269L;
    public static final String GEO_MARKER_PATH = "VAADIN/images/spanner2.png";

    @InstanceName
    @Column(name = "NAME")
    protected String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COUNTRY_ID")
    protected CountryExt country;

    @NumberFormat(pattern = "##0.################", decimalSeparator = ".")
    @DecimalMax(message = "Latitude can`t be grater then 90.", value = "90")
    @DecimalMin(message = "Latitude can`t be less then -90.", value = "-90")
    @Column(name = "COORDINATE_LATITUDE", precision = 19, scale = 16)
    protected BigDecimal coordinateLatitude;


    @NumberFormat(pattern = "##0.################", decimalSeparator = ".")
    @DecimalMax(message = "Longitude can`t be grater then 180.", value = "180")
    @DecimalMin(message = "Longitude can`t be less then -180.", value = "-180")
    @Column(name = "COORDINATE_LONGITUDE", precision = 19, scale = 16)
    protected BigDecimal coordinateLongitude;

    @Column(name = "SHOW_ON_MAP")
    protected Boolean showOnMap;

    @CreatedDate
    @Column(name = "CREATE_TS")
    protected Date createTs;

    @CreatedBy
    @Column(name = "CREATED_BY", length = 50)
    protected String createdBy;

    @DeletedDate
    @Column(name = "DELETE_TS")
    protected Date deleteTs;

    @DeletedBy
    @Column(name = "DELETED_BY", length = 50)
    protected String deletedBy;

    public Boolean getShowOnMap() {
        return showOnMap;
    }

    public void setShowOnMap(Boolean showOnMap) {
        this.showOnMap = showOnMap;
    }

    public void setCoordinateLongitude(BigDecimal coordinateLongitude) {
        this.coordinateLongitude = coordinateLongitude;
    }

    public BigDecimal getCoordinateLongitude() {
        return coordinateLongitude;
    }


    public void setCoordinateLatitude(BigDecimal coordinateLatitude) {
        this.coordinateLatitude = coordinateLatitude;
    }

    public BigDecimal getCoordinateLatitude() {
        return coordinateLatitude;
    }


    @Override
    public Boolean isDeleted() {
        return deleteTs != null;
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

    @Override
    public void setDeleteTs(Date deleteTs) {
        this.deleteTs = deleteTs;
    }

    @Override
    public Date getDeleteTs() {
        return deleteTs;
    }

    @Override
    public void setDeletedBy(String deletedBy) {
        this.deletedBy = deletedBy;
    }

    @Override
    public String getDeletedBy() {
        return deletedBy;
    }


    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setCountry(CountryExt country) {
        this.country = country;
    }

    public CountryExt getCountry() {
        return country;
    }

    @PostConstruct
    public void init() {
        setShowOnMap(false);
    }

    @Override
    public BigDecimal getLatitude() {
        return getCoordinateLatitude();
    }

    @Override
    public BigDecimal getLongitude() {
        return getCoordinateLongitude();
    }

    @Override
    public String getGeoMarkerPath() {
        return GEO_MARKER_PATH;
    }
}