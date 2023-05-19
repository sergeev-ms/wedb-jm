package com.borets.wedb.service.report;

import com.borets.addons.pna.entity.PartType;
import com.borets.wedb.entity.activities.Activity;
import com.borets.wedb.entity.system.SystemUnit;
import com.borets.wedb.service.report.mapper.ReportDataMapper;
import com.haulmont.cuba.core.global.DataManager;
import com.haulmont.cuba.core.global.View;
import com.haulmont.cuba.core.global.ViewBuilder;
import io.jmix.core.FetchPlan;
import org.jetbrains.annotations.NotNull;

import javax.inject.Inject;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public abstract class AbstractActivityReportDataProvider {
    @Inject
    protected DataManager dataManager;

    @NotNull
    protected List<SystemUnit> loadSystemUnitsOfTypes(Activity activity, List<PartType> types) {
        activity = dataManager.reload(activity, ViewBuilder.of(Activity.class)
                .add("system", View.MINIMAL)
                .build());

        return dataManager.load(SystemUnit.class)
                .query("select su from wedb_SystemUnit su join su.unit u where su.system = :system and u.unitType IN :types")
                .view(vb -> vb.addFetchPlan(FetchPlan.LOCAL)
                        .add("unit", unitVb ->
                                unitVb.addFetchPlan(FetchPlan.LOCAL)
                                        .add("partNumber")
                                        .add("manufacturer")))
                .parameter("system", activity.getSystem())
                .parameter("types", types)
                .list();
    }

    @NotNull
    protected List<Map<String, Object>> mapSystemUnits(List<SystemUnit> systemUnits) {
        List<Map<String, Object>> equipment = systemUnits.stream()
                .map(systemUnit -> getMapper().systemUnitToDataEquipmentRow(systemUnit).convertToMap())
                .collect(Collectors.toList());
        return equipment;
    }

    protected abstract ReportDataMapper getMapper();

}
