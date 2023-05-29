package com.borets.wedb.service.report.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Named;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

@Mapper
public interface GeoCoordinatesMapper {

    @Named("GeoCoordinatesFormatterLong")
    default String mapLongCoords(BigDecimal coords) {
        return mapGeoCoords(coords, 'E', 'W');
    }

    @Named("GeoCoordinatesFormatterLat")
    default String mapLatCoords(BigDecimal coords) {
        return mapGeoCoords(coords, 'N', 'S');
    }

    default String mapGeoCoords(BigDecimal coords, Character posCode, Character negCode) {
        BigDecimal sixty = new BigDecimal("60");

        Character code = coords.compareTo(BigDecimal.ZERO) >= 0 ? posCode : negCode;
        BigDecimal abs = coords.abs();
        BigDecimal degrees = abs.setScale(0, RoundingMode.DOWN);
        BigDecimal d = abs.subtract(degrees).multiply(sixty);
        BigDecimal minutes = d.setScale(0, RoundingMode.DOWN);
        BigDecimal seconds = d.subtract(minutes).multiply(sixty).setScale(1, RoundingMode.HALF_UP);

        DecimalFormat df = new DecimalFormat("00.##", DecimalFormatSymbols.getInstance(Locale.US));
        return String.format("%s\u00B0%s'%s\"%s", degrees.toPlainString(), df.format(minutes), df.format(seconds), code);
    }

}
