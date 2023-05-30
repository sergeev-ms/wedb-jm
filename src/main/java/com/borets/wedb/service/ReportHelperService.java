package com.borets.wedb.service;

import com.borets.wedb.entity.CountryExt;

import javax.validation.constraints.NotNull;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

public interface ReportHelperService {
    String NAME = "wedb_ReportHelperService";

    /**
     * Prepare source data for using in YARG DataProvider. Property names must be the keys
     * of source data list-map.
     *
     * @param data            source data list-map to pivot
     * @param groupByProperty group-by property name used for collapse rows of source data
     * @param pivotProperty   property name used to expand data as "columns"
     * @param valueProperty   value property name
     * @return result list-map data
     */
    List<Map<String, Object>> pivotReportData(@NotNull List<Map<String, Object>> data, @NotNull String groupByProperty,
                                              @NotNull String pivotProperty, @NotNull String valueProperty);

    List<Map<String, Object>> pivotReportData(List<Map<String, Object>> data, String groupByProperty, String pivotProperty, String valueProperty, AggregationMode mode);

    String formatQueryWithIds(List<CountryExt> entities, String sqlQuery);

    /**
     * If the date is`n the last day of month then take the last day of previous month.
     *
     * @param date
     * @return Calendar
     */
    Calendar initCalendar(Date date);


    enum AggregationMode {
        SUM, AVG
    }
}