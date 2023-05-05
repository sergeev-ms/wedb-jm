package com.borets.wedb.service;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.system.MotorSize;
import com.borets.wedb.entity.system.PumpSize;
import com.haulmont.cuba.core.Persistence;
import com.haulmont.cuba.core.TypedQuery;
import io.jmix.core.Resources;
import org.springframework.stereotype.Service;

import javax.inject.Inject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service(ChartsDataService.NAME)
public class ChartsDataServiceBean implements ChartsDataService {

    @Inject
    private Persistence persistence;
    @Inject
    private Resources resources;
    @Inject
    private ReportHelperService reportHelperService;

    @Override
    public List<Map<String, Object>> getRunLife(List<CountryExt> countries) {
        return persistence.callInTransaction(em -> {

            final List<Object[]> result = em.createQuery(
                            "SELECT e.country.name, e.country.id, e.isRunning, AVG(e.currentRunlife) " +
                                    "FROM wedb$ActivityInstall e " +
                                    "WHERE e.currentRunlife IS NOT NULL " +
                                    "AND e.state = @enum(com.borets.wedb.entity.enums.ActivityStatus.APPROVED) " +
                                    "AND e.country IN :countries " +
                                    "GROUP BY e.country, e.isRunning", Object[].class)
                    .setParameter("countries", countries)
                    .getResultList();


            final List<Map<String, Object>> collect = result.stream()
                    .map(objects -> {
                        final Map<String, Object> map = new HashMap<>();
                        map.put("countryName", objects[0]);
                        map.put("countryId", objects[1]);
                        map.put("isRunning", objects[2]);
                        map.put("value", objects[3]);
                        return map;
                    }).collect(Collectors.toList());
            return reportHelperService.pivotReportData(collect, "countryName", "isRunning", "value");

        });
    }

    @Override
    public Map<Map<String, Object>, List<Map<String, Object>>> getPumpFlowratesBySeries(List<CountryExt> countries) {
        Map<Map<String, Object>, List<Map<String, Object>>> seriesFlowrateMapList = new HashMap<>();
        return persistence.callInTransaction(em -> {
            final String qlString = "select e.unitSize, count(e.unitSize) qty " +
                    "from wedb$UnitPump e where e.status <> 10 and e.country in :countries group by e.unitSize";
            @SuppressWarnings("unchecked") final List<Object[]> unitSizeList = em.createQuery(qlString)
                    .setParameter("countries", countries)
                    .getResultList();

            unitSizeList.forEach(row -> {
                Map<String, Object> seriesQtyMap = new HashMap<>();
                final Object series = row[0];
                seriesQtyMap.put("value", "Series-" + ((PumpSize) series).getTitle());
                final Object qty = row[1];
                seriesQtyMap.put("qty", qty);

                final String qlStringFlowrate = "select e.flowrate.title, count(e.flowrate) qty from wedb$UnitPump e " +
                        "where e.status <> 10 and e.unitSize = :unitSize and e.country in :countries group by e.flowrate";
                @SuppressWarnings("unchecked") final List<Object[]> unitFlowrateList = em.createQuery(qlStringFlowrate)
                        .setParameter("unitSize", series)
                        .setParameter("countries", countries)
                        .getResultList();
                final List<Map<String, Object>> flowrateMapList = new ArrayList<>();
                unitFlowrateList.forEach(flowrateRow -> {
                    final Map<String, Object> flowrateQtyMap = new HashMap<>();
                    flowrateQtyMap.put("value", "Flowrate-" + flowrateRow[0]);
                    flowrateQtyMap.put("qty", flowrateRow[1]);
                    flowrateMapList.add(flowrateQtyMap);
                });
                seriesFlowrateMapList.put(seriesQtyMap, flowrateMapList);
            });
            return seriesFlowrateMapList;
        });
    }

    @Override
    public Map<Map<String, Object>, List<Map<String, Object>>> getMotorSizeQnty(List<CountryExt> countries) {
        return persistence.callInTransaction(em -> {
            Map<Map<String, Object>, List<Map<String, Object>>> sizePowerMapList = new HashMap<>();

            final String qlString = "select e.unitSize, count(e.unitSize) qty " +
                    "from wedb$UnitMotor e where e.status <> 10 and e.country in :countries group by e.unitSize";
            final TypedQuery<Object[]> query = em.createQuery(qlString, Object[].class)
                    .setParameter("countries", countries);
            final List<Object[]> resultList = query.getResultList();

            for (Object[] row : resultList) {
                Map<String, Object> motorSizeQty = new HashMap<>();
                final Object series = row[0];
                motorSizeQty.put("value", "Series-" + ((MotorSize) series).getTitle());
                motorSizeQty.put("qty", row[1]);
                final String qlStringPower = "select e.unitPower, count(e.unitPower) qty from wedb$UnitMotor e " +
                        "where e.status <> 10 and e.unitSize = :series and e.country in :countries group by e.unitPower";
                final List<Object[]> unitPowerList = em.createQuery(qlStringPower, Object[].class)
                        .setParameter("series", series)
                        .setParameter("countries", countries)
                        .getResultList();
                final List<Map<String, Object>> unitPowerMapList = new ArrayList<>();
                for (Object[] unitPowerRow : unitPowerList) {
                    final Map<String, Object> unitPowerQtyMap = new HashMap<>();
                    unitPowerQtyMap.put("value", "Power-" + unitPowerRow[0]);
                    unitPowerQtyMap.put("qty", unitPowerRow[1]);
                    unitPowerMapList.add(unitPowerQtyMap);
                }
                sizePowerMapList.put(motorSizeQty, unitPowerMapList);
            }
            return sizePowerMapList;
        });
    }
}