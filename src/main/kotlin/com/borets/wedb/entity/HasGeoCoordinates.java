package com.borets.wedb.entity;

import java.math.BigDecimal;

public interface HasGeoCoordinates {
    BigDecimal getLatitude();

    BigDecimal getLongitude();

    /**
     * Return path to picture that can be used as MarkerImage
     *
     * @return path or null
     */
    default String getGeoMarkerPath() {
        return null;
    }
}
