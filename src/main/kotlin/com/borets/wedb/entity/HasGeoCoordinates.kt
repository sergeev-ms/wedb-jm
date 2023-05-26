package com.borets.wedb.entity

import java.math.BigDecimal

interface HasGeoCoordinates {

    fun getLatitude() : BigDecimal?

    fun getLongitude() : BigDecimal?

    /**
     * Return path to picture that can be used as MarkerImage
     *
     * @return path or null
     */
    fun getGeoMarkerPath(): String? {
        return null
    }
}
