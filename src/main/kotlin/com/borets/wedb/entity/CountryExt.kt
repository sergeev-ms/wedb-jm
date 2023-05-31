package com.borets.wedb.entity

import com.borets.addon.country.entity.Country
import io.jmix.core.entity.annotation.ReplaceEntity
import io.jmix.core.metamodel.annotation.JmixEntity
import io.jmix.core.metamodel.annotation.NumberFormat
import java.math.BigDecimal
import javax.persistence.Column
import javax.persistence.DiscriminatorValue
import javax.persistence.Entity
import javax.validation.constraints.DecimalMax
import javax.validation.constraints.DecimalMin

@DiscriminatorValue("wedb\$Country")
@JmixEntity
@Entity
@ReplaceEntity(Country::class)
open class CountryExt : Country(), HasGeoCoordinates {
    @NumberFormat(pattern = "##0.################", decimalSeparator = ".")
    @Column(name = "LATITUDE", precision = 19, scale = 16)
    @DecimalMax(message = "Latitude can`t be grater then 90.", value = "90")
    @DecimalMin(message = "Latitude can`t be less then -90.", value = "-90")
    private var latitude: BigDecimal? = null


    @NumberFormat(pattern = "##0.################", decimalSeparator = ".")
    @Column(name = "LONGITUDE", precision = 19, scale = 16)
    @DecimalMax(message = "Longitude can`t be grater then 180.", value = "180")
    @DecimalMin(message = "Longitude can`t be less then -180.", value = "-180")
    private var longitude: BigDecimal? = null

    override fun getLatitude(): BigDecimal? {
        return latitude
    }

    override fun getLongitude(): BigDecimal? {
        return longitude
    }

    fun setLatitude(latitude : BigDecimal?) {
        this.latitude = latitude
    }
    fun setLongitude(longitude : BigDecimal?) {
        this.longitude = longitude
    }


}