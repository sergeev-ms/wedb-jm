package com.borets.wedb.service;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.system.System;
import com.borets.wedb.queryconditions.QueryCondition;

import java.util.List;
import java.util.Map;

public interface RunlifeService {
    String NAME = "wedb_RunlifeService";

    String valueProperty = "value";
    String categoryProperty = "category";
    String groupProperty = "date";

    List<Map<String, Object>> getMtbfRollingYearStatistic(List<CountryExt> countries, int windowSize, int period);

    List<Map<String, Object>> getMtbfRollingYearStatisticWithSystems(List<System> systems, int windowSize, int period);

    List<Map<String, Object>> getMtbfStatisticWithSystems(List<System> systems, int windowSize, int period);

    List<Map<String, Object>> getAverageRunlifeStatistic(List<CountryExt> countries, int period);

    List<Map<String, Object>> getAverageRunlifeStatistic(int period, List<QueryCondition> conditions);

    List<Map<String, Object>> getAverageRunlifeStatisticWithSystems(int period, List<System> systems);
}