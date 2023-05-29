package com.borets.wedb.service.report;

import com.borets.addons.pna.entity.PartType;
import com.borets.wedb.entity.activities.ActivityInstall;
import com.borets.wedb.entity.system.SystemUnit;
import com.borets.wedb.service.InstallationReportDataProviderService;
import com.borets.wedb.service.report.mapper.ActivityInstallToInstallationReportDataMapper;
import com.borets.wedb.service.report.mapper.ReportDataMapper;
import io.jmix.core.FetchPlan;
import io.jmix.core.Id;
import org.springframework.stereotype.Service;

import javax.inject.Inject;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

@Service(InstallationReportDataProviderService.NAME)
public class InstallationReportDataProviderServiceBean
        extends AbstractActivityReportDataProvider implements InstallationReportDataProviderService {

    @Inject
    private ActivityInstallToInstallationReportDataMapper mapper;

    @Override
    public Map<String, Object> loadHeader(ActivityInstall activity) {
        activity = dataManager.load(Id.of(activity))
                .fetchPlan(fetchPlanBuilder ->
                        fetchPlanBuilder.addFetchPlan(FetchPlan.LOCAL)
                                .add("fsTechnician")
                                .add("geologyFluid", vb -> vb.addFetchPlan(FetchPlan.LOCAL)
                                        .add("casingDetails", FetchPlan.LOCAL)
                                        .add("tubingDetails", FetchPlan.LOCAL))
                                .add("well", vb -> vb.addFetchPlan(FetchPlan.LOCAL)
                                        .add("oilfield"))
                                .add("country")
                                .add("customer")
                                .add("crew")
                                .add("clientRepresentatives", FetchPlan.LOCAL))
                .one();


        return mapper.activityInstallToDataHeader(activity).convertToMap();
    }

    // Equipment 1: only BODH
    @Override
    public List<Map<String, Object>> loadEquipment1(ActivityInstall activity) {
        final List<SystemUnit> systemUnits = loadSystemUnitsOfTypes(activity, List.of(PartType.BOLT_DISCHARGE_HEAD));
        return mapSystemUnits(systemUnits);
    }

    // Equipment 2: only Pumps and GHs
    @Override
    public List<Map<String, Object>> loadEquipment2(ActivityInstall activity) {
        final List<SystemUnit> systemUnits = loadSystemUnitsOfTypes(activity, List.of(PartType.GAS_HANDLING, PartType.PUMP));
        return mapSystemUnits(systemUnits);
    }

    // Equipment 3: all other equipment (except Drives (VSD, VFD) :) )
    @Override
    public List<Map<String, Object>> loadEquipment3(ActivityInstall activity) {
        List<PartType> orderedPartTypes = List.of(PartType.GAS_SEPARATOR, PartType.GAS_CONVERTER, PartType.BOLT_INTAKE,
                PartType.MOTOR_SEAL, PartType.MOTOR, PartType.UMB, PartType.SENSOR, PartType.MLE, PartType.CABLE,
                PartType.XFMR, PartType.OTHER);

        final List<SystemUnit> systemUnits = loadSystemUnitsOfTypes(activity, orderedPartTypes);
        systemUnits.sort(Comparator.comparing(systemUnit ->
                orderedPartTypes.indexOf(systemUnit.getUnit().getUnitType())));

        return mapSystemUnits(systemUnits);
    }


    @Override
    public List<Map<String, Object>> loadAdditionalEquipment(ActivityInstall activity) {
        return null;
    }

    @Override
    public Map<String, Object> loadFooter(ActivityInstall activity) {
        return mapper.activityInstallToDataFooter(activity).convertToMap();
    }

    @Override
    protected ReportDataMapper getMapper() {
        return mapper;
    }
}