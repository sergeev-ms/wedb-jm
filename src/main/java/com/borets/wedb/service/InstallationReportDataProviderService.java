package com.borets.wedb.service;

import com.borets.wedb.entity.activities.ActivityInstall;

import java.util.List;
import java.util.Map;

public interface InstallationReportDataProviderService {
    String NAME = "wedb_InstallationReportDataProviderService";

    Map<String, Object> loadHeader(ActivityInstall activity);

    List<Map<String, Object>> loadEquipment1(ActivityInstall activity);

    List<Map<String, Object>> loadEquipment2(ActivityInstall activity);

    List<Map<String, Object>> loadEquipment3(ActivityInstall activity);

    List<Map<String, Object>> loadAdditionalEquipment(ActivityInstall activity);

    Map<String, Object> loadFooter(ActivityInstall activity);

}