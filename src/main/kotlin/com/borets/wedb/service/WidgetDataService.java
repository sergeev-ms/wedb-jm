package com.borets.wedb.service;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.system.System;

import java.util.Date;
import java.util.List;
import java.util.Map;

public interface WidgetDataService {
    String NAME = "wedb_WidgetDataService";

    List<Map<String, Object>> getActivitiesQty(List<CountryExt> countries, int windowSize);

    List<Map<String, Object>> getInstallStatistic(List<CountryExt> countries, int windowSize);

    List<Map<String, Object>> getCasingSizesQty(List<CountryExt> countries);

    List<Map<String, Object>> getWellTypesQty(List<CountryExt> countries);

    List<Map<String, Object>> getPullReasonsQty(List<CountryExt> countries);

    List<Map<String, Object>> getWellStatusQty(List<CountryExt> countries);

    List<Map<String, Object>> getWellStatusStatisticQty(List<CountryExt> countries, int windowSize);

    List<Map<String, Object>> getFirstWellInstallRunningQty(List<CountryExt> countries, int windowSize);

    List<System> getPmmRunning(List<CountryExt> countries, String motorType);

    List<System> getSystemsQtyRunning(List<CountryExt> countries, String systemType);

    List<Object> getInfantMortality(List<CountryExt> countries, Integer rate);

    Integer getInstallQty(List<CountryExt> countries, Date date, Integer window);

    List<Map<String, Object>> getFirstFailedUnitsQty(List<CountryExt> countries);

    List<Map<String, Object>> getDifaPerformance(List<CountryExt> countries);

    List<Map<String, Object>> getResponsibleParty(List<CountryExt> countries);
}