package com.borets.wedb.datatype;

import com.google.common.base.Strings;
import com.haulmont.chile.core.annotations.JavaClass;
import com.haulmont.chile.core.datatypes.Datatype;
import org.apache.commons.lang3.StringUtils;

import javax.annotation.Nullable;
import java.text.ParseException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.stream.Collectors;


@JavaClass(String.class)
public class UuidList implements Datatype<List<UUID>> {
    public static final String DELIMITER = "|";

    @Override
    public String format(@Nullable Object value) {
        String result = "";
        if (value instanceof List) {
            result = ((List<?>) value).stream()
                    .filter(String.class::isInstance)
                    .map(String.class::cast)
                    .collect(Collectors.joining(DELIMITER));
        }
        return result;
    }

    @Override
    public String format(@Nullable Object value, Locale locale) {
        return format(value);
    }

    @Nullable
    @Override
    public List<UUID> parse(@Nullable String value) throws ParseException {
        if (Strings.isNullOrEmpty(value))
            return null;
        value = value.substring(1, value.length() - 1);
        return Arrays.stream(StringUtils.split(value, ", "))
                .map(UUID::fromString)
                .collect(Collectors.toList());
    }

    @Nullable
    @Override
    public List<UUID> parse(@Nullable String value, Locale locale) throws ParseException {
        return parse(value);
    }

}