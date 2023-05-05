package com.borets.wedb.service;

import com.borets.wedb.entity.CountryExt;

import java.util.List;
import java.util.Map;

public interface ChartsDataService {
    String NAME = "wedb_ChartsDataService";

    Map<Map<String, Object>, List<Map<String, Object>>> getPumpFlowratesBySeries(List<CountryExt> countries);

    Map<Map<String, Object>, List<Map<String, Object>>> getMotorSizeQnty(List<CountryExt> countries);

    List<Map<String, Object>> getRunLife(List<CountryExt> countries);

}