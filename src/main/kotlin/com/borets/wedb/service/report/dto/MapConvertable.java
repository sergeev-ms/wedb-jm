package com.borets.wedb.service.report.dto;

import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public interface MapConvertable {
    default Map<String, Object> convertToMap() {
        Map<String, Object> result = new HashMap<>();
        Class<? extends MapConvertable> aClass = this.getClass();
        Arrays.asList(aClass.getDeclaredFields()).forEach(field -> {
            try {
                result.put(field.getName(), field.get(this) != null ? field.get(this) : StringUtils.EMPTY);
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Exception was thrown while converting object to map", e);
            }
        });
        return result;
    }
}
