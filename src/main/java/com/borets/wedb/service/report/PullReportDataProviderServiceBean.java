package com.borets.wedb.service.report;

import com.borets.addons.pna.entity.PartType;
import com.borets.wedb.entity.activities.ActivityPull;
import com.borets.wedb.entity.system.SystemUnit;
import com.borets.wedb.service.PullReportDataProviderService;
import com.borets.wedb.service.report.mapper.ActivityPullToPullReportDataMapper;
import com.borets.wedb.service.report.mapper.ReportDataMapper;
import io.jmix.core.FetchPlan;
import io.jmix.core.Id;
import org.springframework.stereotype.Service;

import javax.inject.Inject;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

@Service(PullReportDataProviderService.NAME)
public class PullReportDataProviderServiceBean extends AbstractActivityReportDataProvider implements PullReportDataProviderService {

    @Inject
    private ActivityPullToPullReportDataMapper mapper;

    @Override
    public Map<String, Object> loadHeader(ActivityPull activity) {
        activity = dataManager.load(Id.of(activity))
                .fetchPlan(fetchPlanBuilder ->
                        fetchPlanBuilder.addFetchPlan(FetchPlan.LOCAL)
                                .add("fsTechnician")
                                .add("well", vb -> vb.addFetchPlan(FetchPlan.LOCAL)
                                        .add("oilfield"))
                                .add("country")
                                .add("customer")
                                .add("crew")
                                .add("clientRepresentatives", FetchPlan.LOCAL)
                )
                .one();
        return mapper.activityPullToDataHeader(activity).convertToMap();
    }

    @Override
    public List<Map<String, Object>> loadEquipment1(ActivityPull activity) {
        List<PartType> orderedPartTypes = List.of(
                PartType.BOLT_DISCHARGE_HEAD,
                PartType.PUMP,
                PartType.GAS_HANDLING,
                PartType.GAS_SEPARATOR,
                PartType.GAS_CONVERTER,
                PartType.BOLT_INTAKE,
                PartType.MOTOR_SEAL,
                PartType.MOTOR,
                PartType.UMB,
                PartType.SENSOR,
                PartType.MLE,
                PartType.CABLE,
                PartType.XFMR,
                PartType.OTHER
        );

        final List<SystemUnit> systemUnits = loadSystemUnitsOfTypes(activity, orderedPartTypes);
        systemUnits.sort(Comparator.comparing(systemUnit ->
                orderedPartTypes.indexOf(systemUnit.getUnit().getUnitType())));
        return mapSystemUnits(systemUnits);
    }

    @Override
    public List<Map<String, Object>> loadAdditionalEquipment(ActivityPull activity) {
        return null;
    }

    @Override
    public List<Map<String, Object>> loadConsumablesRetreivedEquipment(ActivityPull activity) {
        return null;
    }

    @Override
    public Map<String, Object> loadFooter(ActivityPull activity) {
        return mapper.activityPullToDataFooter(activity).convertToMap();
    }

    @Override
    protected ReportDataMapper getMapper() {
        return mapper;
    }
}
