package com.borets.wedb.service;

import com.borets.wedb.core.beans.CalculateRunlifeBean;
import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.system.System;
import com.borets.wedb.entity.system.SystemRunlife;
import com.borets.wedb.queryconditions.QueryCondition;
import io.jmix.core.LoadContext;
import io.jmix.core.TimeSource;
import io.jmix.core.querycondition.LogicalCondition;
import org.apache.commons.collections4.CollectionUtils;
import org.perf4j.StopWatch;
import org.perf4j.slf4j.Slf4JStopWatch;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;

import javax.inject.Inject;
import java.util.*;
import java.util.stream.Collectors;

@Service(RunlifeService.NAME)
public class RunlifeServiceBean implements RunlifeService {
    @Inject
    private Logger log;
    @Inject
    private SystemDataService systemDataService;
    @Inject
    private CalculateRunlifeBean calculateRunlifeBean;
    @Inject
    private ReportHelperService reportHelperService;
    @Inject
    private TimeSource timeSource;

    @Override
    public List<Map<String, Object>> getMtbfRollingYearStatistic(List<CountryExt> countries, int windowSize, int period) {
        if (CollectionUtils.isEmpty(countries)) {
            log.info("countries parameter is empty");
            return Collections.emptyList();
        }

        final List<System> systems = systemDataService.loadList(
                new com.haulmont.cuba.core.global.LoadContext<>(System.class)
                        .setQuery(new LoadContext.Query("select e from wedb_System e where e.country in :countries")
                                .setParameter("countries", countries))
                        .setView("system-report-rl-view")
                , true);
        return getMtbfRollingYearStatisticWithSystems(systems, windowSize, period);
    }

    @Override
    public List<Map<String, Object>> getMtbfRollingYearStatisticWithSystems(List<System> systems, int windowSize, int period) {

        StopWatch sw = new Slf4JStopWatch(log);
        sw.start(String.format("getMtbfStatistic - windowSize: %s, period: %s", windowSize, period));

        final List<Date> intervals = getIntervals(period);
        List<Map<String, Object>> list = new ArrayList<>();
        for (Date date : intervals) {

            calculateRunlifeBean.calculateAndSetRunlifeWindow(systems, date, windowSize);
            final Map<CountryExt, List<System>> countrySystemGroup = systems.stream()
                    .collect(Collectors.groupingBy(System::getCountry));

            for (Map.Entry<CountryExt, List<System>> entry : countrySystemGroup.entrySet()) {
                final Map<String, Object> map = new HashMap<>();
                final List<System> systemList = entry.getValue();
                final Integer value = getMtbfValue(systemList);

                map.put(RunlifeService.groupProperty, date);
                map.put(RunlifeService.categoryProperty, entry.getKey().getName());
                map.put(RunlifeService.valueProperty, value);
                list.add(map);
            }

        }

        list = reportHelperService.pivotReportData(list, RunlifeService.groupProperty, RunlifeService.categoryProperty, RunlifeService.valueProperty);

        sw.stop();
        return list;
    }

    @Override
    public List<Map<String, Object>> getMtbfStatisticWithSystems(List<System> systems, int windowSize, int period) {

        StopWatch sw = new Slf4JStopWatch(log);
        sw.start(String.format("getMtbfStatistic - windowSize: %s, period: %s", windowSize, period));

        final List<Date> intervals = getIntervals(period);
        List<Map<String, Object>> list = new ArrayList<>();
        for (Date date : intervals) {

            calculateRunlifeBean.calculateAndSetRunlifeWindow(systems, date, windowSize);

            final Map<String, Object> map = new HashMap<>();
            final Integer value = getMtbfValue(systems);

            map.put(RunlifeService.groupProperty, date);
            map.put(RunlifeService.valueProperty, value);
            list.add(map);
        }

//        list = reportHelperService.pivotReportData(list, RunlifeService.groupProperty, RunlifeService.categoryProperty, RunlifeService.valueProperty);

        sw.stop();
        return list;
    }

    private Integer getMtbfValue(List<System> systemList) {
        final List<SystemRunlife> systemRunlifeList = systemList.stream()
                .map(System::getRl)
                .filter(SystemRunlife::getIsRunsInsideWindow)
                .filter(systemRunlife -> !systemRunlife.getIsOutWithoutStop())
                .collect(Collectors.toList());

        final long sum = systemRunlifeList
                .stream()
                .mapToInt(SystemRunlife::getRunlife)
                .sum();

        final long failed = systemRunlifeList
                .stream()
                .filter(systemRunlife -> !systemRunlife.getIsStoppedByClientDecision())
                .filter(SystemRunlife::getIsStoppedInsideWindow)
                .count();

        return failed == 0 ? null : (int) sum / (int) failed;
    }

    @Override
    public List<Map<String, Object>> getAverageRunlifeStatistic(List<CountryExt> countries, int period) {
        if (CollectionUtils.isEmpty(countries)) {
            log.info("countries parameter is empty");
            return Collections.emptyList();
        }

        StopWatch sw = new Slf4JStopWatch(log);
        sw.start(String.format("getAverageRunlifeStatistic - period: %s", period));

        final List<System> systems = systemDataService.loadList(
                new com.haulmont.cuba.core.global.LoadContext<>(System.class)
                        .setQuery(new LoadContext.Query("select e from wedb_System e where e.country in :countries")
                                .setParameter("countries", countries))
                        .setView("system-report-rl-view")
                , true);

        final List<Map<String, Object>> list = getAverageRunlifeStatisticWithSystems(period, systems);

        sw.stop();
        return list;
    }

    @Override
    public List<Map<String, Object>> getAverageRunlifeStatistic(int period, List<QueryCondition> conditions) {

        StopWatch sw = new Slf4JStopWatch(log);
        sw.start(String.format("getAverageRunlifeStatistic - period: %s", period));

        final LoadContext.Query query = new LoadContext.Query("select e from wedb_System e");


        if (!conditions.isEmpty()) {
            final LogicalCondition condition = query.getCondition() == null ?
                    new LogicalCondition(LogicalCondition.Type.AND) : (LogicalCondition) query.getCondition();
            conditions.forEach(queryCondition -> {
                condition.add(queryCondition.getCondition());
                query.setParameter(queryCondition.getParamName(), queryCondition.getParamValue());
            });

            query.setCondition(condition);
        }

        final List<System> systems = systemDataService.loadList(
                new com.haulmont.cuba.core.global.LoadContext<>(System.class)
                        .setQuery(query)
                        .setView("system-report-rl-view")
                , true);

        List<Map<String, Object>> list = getAverageRunlifeStatisticWithSystems(period, systems);


        sw.stop();
        return list;
    }

    @Override
    public List<Map<String, Object>> getAverageRunlifeStatisticWithSystems(int period, List<System> systems) {
        final List<Date> intervals = getIntervals(period);
        List<Map<String, Object>> list = new ArrayList<>();
        for (Date date : intervals) {

            calculateRunlifeBean.calculateAndSetRunlifeWindow(systems, null, date);
            final Map<Boolean, List<System>> isFailedSystemGroup = systems.stream()
                    .collect(Collectors.groupingBy(system -> system.getRl().getIsStoppedInsideWindow()));

            for (Map.Entry<Boolean, List<System>> entry : isFailedSystemGroup.entrySet()) {
                final List<System> entryValue = entry.getValue();
                list.add(createMap(date, entry.getKey() ? "Failed" : "Running", getAverageRunlife(entryValue).intValue()));
            }

            list.add(createMap(date, "All", getAverageRunlife(systems).intValue()));
        }

        list = reportHelperService.pivotReportData(list, RunlifeService.groupProperty, RunlifeService.categoryProperty, RunlifeService.valueProperty);
        list = list.stream().sorted(Comparator.comparing(stringObjectMap -> (Date) stringObjectMap.get(RunlifeService.groupProperty))).collect(Collectors.toList());
        return list;
    }

    private Map<String, Object> createMap(Date date, String status, int avg) {
        final Map<String, Object> map = new HashMap<>();
        map.put(RunlifeService.groupProperty, date);
        map.put(RunlifeService.categoryProperty, status);
        map.put(RunlifeService.valueProperty, avg);
        return map;
    }

    private Double getAverageRunlife(List<System> entryValue) {
        return entryValue.stream()
                .map(System::getRl)
                .filter(systemRunlife -> !systemRunlife.getIsStoppedByClientDecision())
                .filter(SystemRunlife::getIsRunsInsideWindow)
                .filter(systemRunlife -> !systemRunlife.getIsOutWithoutStop())
                .collect(Collectors.averagingInt(SystemRunlife::getRunlife));
    }

    private List<Date> getIntervals(int windowSize) {
        final Calendar calendar = reportHelperService.initCalendar(timeSource.currentTimestamp());
        final ArrayList<Date> dates = new ArrayList<>();
        for (int i = 0; i < windowSize; i++) {
            final Calendar currCalendar = Calendar.getInstance();
            currCalendar.setTime(calendar.getTime());
            currCalendar.add(Calendar.MONTH, -i);
            dates.add(currCalendar.getTime());
        }
        return dates;
    }

}