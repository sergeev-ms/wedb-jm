package com.borets.wedb.service;

import com.borets.wedb.entity.activities.ActivityPull;

import java.util.List;
import java.util.Map;

public interface PullReportDataProviderService {
    String NAME = "wedb_PullReportDataProviderService";

    Map<String, Object> loadHeader(ActivityPull activity);

    List<Map<String, Object>> loadEquipment1(ActivityPull activity);

    List<Map<String, Object>> loadAdditionalEquipment(ActivityPull activity);

    List<Map<String, Object>> loadConsumablesRetreivedEquipment(ActivityPull activity);

    Map<String, Object> loadFooter(ActivityPull activity);

}