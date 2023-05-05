package com.borets.wedb.entity;

import com.borets.addon.country.entity.Country;
import com.haulmont.chile.core.annotations.NamePattern;
import com.haulmont.cuba.core.entity.annotation.Extends;
import io.jmix.core.metamodel.annotation.JmixEntity;
import io.jmix.core.metamodel.annotation.NumberFormat;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.validation.constraints.DecimalMax;
import javax.validation.constraints.DecimalMin;
import java.math.BigDecimal;

@JmixEntity
@Extends(Country.class)
@NamePattern("%s|name")
@Entity(name = "wedb$Country")
public class CountryExt extends Country implements HasGeoCoordinates {
    private static final long serialVersionUID = 5305940646885253497L;

    @DecimalMax(message = "Latitude can`t be grater then 90.", value = "90")
    @DecimalMin(message = "Latitude can`t be less then -90.", value = "-90")
    @NumberFormat(pattern = "##0.################", decimalSeparator = ".")
    @Column(name = "LATITUDE", precision = 19, scale = 16)
    protected BigDecimal latitude;

    @DecimalMax(message = "Longitude can`t be grater then 180.", value = "180")
    @DecimalMin(message = "Longitude can`t be less then -180.", value = "-180")
    @NumberFormat(pattern = "##0.################", decimalSeparator = ".")
    @Column(name = "LONGITUDE", precision = 19, scale = 16)
    protected BigDecimal longitude;


    public BigDecimal getLatitude() {
        return latitude;
    }

    public void setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
    }

    public BigDecimal getLongitude() {
        return longitude;
    }

    public void setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
    }

}