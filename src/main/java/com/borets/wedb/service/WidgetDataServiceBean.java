package com.borets.wedb.service;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.enums.ActivityPullReason;
import com.borets.wedb.entity.enums.ActivityType;
import com.borets.wedb.entity.enums.DifaResponsibleParty;
import com.borets.wedb.entity.enums.WellClass;
import com.borets.wedb.entity.system.System;
import com.haulmont.cuba.core.Persistence;
import io.jmix.core.Messages;
import io.jmix.core.Resources;
import io.jmix.core.TimeSource;
import org.apache.commons.collections4.CollectionUtils;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;

import javax.inject.Inject;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

@Service(WidgetDataService.NAME)
public class WidgetDataServiceBean implements WidgetDataService {

    @Inject
    private Persistence persistence;
    @Inject
    private Resources resources;
    @Inject
    private Logger log;
    @Inject
    private ReportHelperService reportHelperService;
    @Inject
    private Messages messages;
    @Inject
    private TimeSource timeSource;

    private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");


    @Override
    public List<Map<String, Object>> getActivitiesQty(List<CountryExt> countries, int windowSize) {
        if (CollectionUtils.isEmpty(countries)) {
            log.info("countries parameter is empty");
            return Collections.emptyList();
        }
        final String sqlQuery = resources.getResourceAsString("com/borets/wedb/sql/reports/activities-select.sql");
        if (sqlQuery == null) {
            log.error("Can`t get sql query");
            return Collections.emptyList();
        }

        String sqlQueryFormatted = reportHelperService.formatQueryWithIds(countries, sqlQuery);

        @SuppressWarnings("unchecked") final List<Object[]> resultList = persistence.callInTransaction(em ->
                em.createNativeQuery(sqlQueryFormatted)
                        .setParameter("dates", getIntervals(windowSize).stream().map(sdf::format).collect(Collectors.joining("|")))
                        .getResultList());

        return resultList.stream()
                .map(objects -> {
                    final Map<String, Object> map = new HashMap<>();
                    map.put("month", objects[0]);
                    map.put("type", messages.getMessage(ActivityType.fromId(objects[1].toString())));
                    map.put("qty", objects[2]);
                    return map;
                }).collect(Collectors.toList());
    }

    @Override
    public List<Map<String, Object>> getInstallStatistic(List<CountryExt> countries, int windowSize) {
        if (CollectionUtils.isEmpty(countries)) {
            log.info("countries parameter is empty");
            return Collections.emptyList();
        }
        final String sqlQuery = resources.getResourceAsString("com/borets/wedb/sql/reports/install-statistic-select.sql");
        if (sqlQuery == null) {
            log.error("Can`t get sql query");
            return Collections.emptyList();
        }

        @SuppressWarnings("unchecked") final List<Object[]> resultList = persistence.callInTransaction(em ->
                em.createNativeQuery(sqlQuery)
                        .setParameter("dates", getIntervals(windowSize).stream().map(sdf::format).collect(Collectors.joining("|")))
                        .setParameter("countryIds", countries.stream().map(CountryExt::getId).map(Objects::toString).collect(Collectors.joining("|")))
                        .getResultList());

        return resultList.stream()
                .map(objects -> {
                    final Map<String, Object> map = new HashMap<>();
                    map.put("month", objects[0]);
                    map.put("countryId", objects[1]);
                    map.put("countryName", objects[2]);
                    map.put("qty", objects[3]);
                    return map;
                }).collect(Collectors.toList());
    }

    @Override
    public List<Map<String, Object>> getCasingSizesQty(List<CountryExt> countries) {
        final List<Object[]> objectsList = persistence.callInTransaction(em ->
                em.createQuery("select e.geologyFluid.casingSize as casingSize, count(e) as qty " +
                                "from wedb$Well e " +
                                "where e.country in :countries " +
                                "group by e.geologyFluid.casingSize " +
                                "order by e.geologyFluid.casingSize", Object[].class)
                        .setParameter("countries", countries)
                        .getResultList()
        );

        return objectsList.stream()
                .map(objects -> {
                    final Map<String, Object> map = new HashMap<>();
                    map.put("casingSize", objects[0]);
                    map.put("qty", objects[1]);
                    return map;
                }).collect(Collectors.toList());
    }

    @Override
    public List<Map<String, Object>> getWellTypesQty(List<CountryExt> countries) {
        final List<Object[]> objectsList = persistence.callInTransaction(em ->
                em.createQuery("select e.geologyFluid.wellClass as wellClass " +
                                ", count (e) as qty " +
                                "from wedb$Well e " +
                                "where e.country in :countries " +
                                "and e.geologyFluid.wellClass IS NOT NULL " +
                                "group by e.geologyFluid.wellClass " +
                                "order by e.geologyFluid.wellClass", Object[].class)
                        .setParameter("countries", countries)
                        .getResultList()
        );

        return objectsList.stream()
                .map(objects -> {
                    final Map<String, Object> map = new HashMap<>();
                    map.put("wellClass", messages.getMessage((WellClass.fromId(objects[0].toString()))));
                    map.put("wellClassEnum", (WellClass.fromId(objects[0].toString())));
                    map.put("qty", objects[1]);
                    return map;
                }).collect(Collectors.toList());
    }

    @Override
    public List<Map<String, Object>> getPullReasonsQty(List<CountryExt> countries) {
        final List<Object[]> objectsList = persistence.callInTransaction(em ->
                em.createQuery("select p.pullReason as pullReason " +
                                ", count(p) as qty " +
                                "from wedb$ActivityPull p " +
                                "where p.state = @enum(com.borets.wedb.entity.enums.ActivityStatus.APPROVED) " +
                                "and p.country.id in :countries " +
                                "group by p.pullReason " +
                                "order by p.pullReason", Object[].class)
                        .setParameter("countries", countries)
                        .getResultList()
        );

        return objectsList.stream()
                .map(objects -> {
                    final Map<String, Object> map = new HashMap<>();
                    map.put("pullReason", messages.getMessage((ActivityPullReason.fromId(Integer.parseInt(objects[0].toString())))));
                    map.put("pullReasonEnum", (ActivityPullReason.fromId(Integer.parseInt(objects[0].toString()))));
                    map.put("qty", objects[1]);
                    return map;
                }).collect(Collectors.toList());
    }

    @Override
    public List<Map<String, Object>> getWellStatusQty(List<CountryExt> countries) {
        final List<Object[]> objectsList = persistence.callInTransaction(em ->
                em.createQuery("select case " +
                                "when e.status = @enum(com.borets.wedb.entity.enums.WellStatus.READY) then 'Pulled' " +
                                "when e.status = @enum(com.borets.wedb.entity.enums.WellStatus.INSTALLED) then 'Installed' " +
                                "when e.status = @enum(com.borets.wedb.entity.enums.WellStatus.RUNNING) then 'Running' " +
                                "when e.status = @enum(com.borets.wedb.entity.enums.WellStatus.FAILED) then 'Failed' " +
                                "else 'Unknown' " +
                                "end as wellStatus " +
                                ", count(e) as qty " +
                                "from wedb$Well e " +
                                "where e.country.id in :countries " +
                                "group by e.status " +
                                "order by e.status", Object[].class)
                        .setParameter("countries", countries)
                        .getResultList()
        );

        return objectsList.stream()
                .map(objects -> {
                    final Map<String, Object> map = new HashMap<>();
                    map.put("wellStatus", objects[0]);
                    map.put("qty", objects[1]);
                    return map;
                }).collect(Collectors.toList());
    }

    @Override
    public List<Map<String, Object>> getWellStatusStatisticQty(List<CountryExt> countries, int windowSize) {
        if (CollectionUtils.isEmpty(countries)) {
            log.info("countries parameter is empty");
            return Collections.emptyList();
        }
        final String sqlQuery = resources.getResourceAsString("com/borets/wedb/sql/reports/wellstatus-statistic-select.sql");
        final String queryWithIds = reportHelperService.formatQueryWithIds(countries, sqlQuery);

        @SuppressWarnings("unchecked") final List<Object[]> objectsList = persistence.callInTransaction(em ->
                em.createNativeQuery(queryWithIds)
                        .setParameter("dates", getIntervals(windowSize).stream().map(sdf::format).collect(Collectors.joining("|")))
                        .getResultList()
        );

        return objectsList.stream()
                .map(objects -> {
                    final Map<String, Object> map = new HashMap<>();
                    map.put("date", objects[0]);
                    map.put("activityType", objects[1]);
                    map.put("qty", objects[2]);
                    return map;
                }).collect(Collectors.toList());
    }

    @Override
    public List<Map<String, Object>> getFirstWellInstallRunningQty(List<CountryExt> countries, int windowSize) {
        if (CollectionUtils.isEmpty(countries)) {
            log.info("countries parameter is empty");
            return Collections.emptyList();
        }
        final String sqlQuery = resources.getResourceAsString("com/borets/wedb/sql/reports/wellstatus-statistic-country-select.sql");
        final String queryWithIds = reportHelperService.formatQueryWithIds(countries, sqlQuery);
        @SuppressWarnings("unchecked") final List<Object[]> objectsList = persistence.callInTransaction(em ->
                em.createNativeQuery(queryWithIds)
                        .setParameter("dates", getIntervals(windowSize).stream().map(sdf::format).collect(Collectors.joining("|")))
                        .getResultList()
        );

        return objectsList.stream()
                .map(objects -> {
                    final Map<String, Object> map = new HashMap<>();
                    map.put("date", objects[0]);
                    map.put("countryId", objects[1]);
                    map.put("qty", objects[2]);
                    return map;
                }).collect(Collectors.toList());
    }

    @Override
    public List<System> getPmmRunning(List<CountryExt> countries, String motorType) {
        final Calendar calendar = reportHelperService.initCalendar(timeSource.currentTimestamp());
        return persistence.callInTransaction(em ->
                em.createQuery("select e from wedb_System e\n" +
                                "where e.dateCommissioning <= :date and \n" +
                                "((e.dateFailure > :date or e.dateFailure is null) and (e.datePull > :date or e.datePull is null))\n" +
                                "and e.motorType = :motorType " +
                                "and e.country in :countries", System.class)
                        .setParameter("date", calendar.getTime())
                        .setParameter("countries", countries)
                        .setParameter("motorType", motorType)
                        .getResultList()
        );
    }

    @Override
    public List<System> getSystemsQtyRunning(List<CountryExt> countries, String systemType) {
        final Calendar calendar = reportHelperService.initCalendar(timeSource.currentTimestamp());
        return persistence.callInTransaction(em ->
                em.createQuery("select e from wedb_System e\n" +
                                "where e.dateCommissioning <= :date and \n" +
                                "((e.dateFailure > :date or e.dateFailure is null) and (e.datePull > :date or e.datePull is null))\n" +
                                "and e.type = :systemType " +
                                "and e.country in :countries", System.class)
                        .setParameter("date", calendar.getTime())
                        .setParameter("countries", countries)
                        .setParameter("systemType", systemType)
                        .getResultList()
        );
    }

    @Override
    public List<Object> getInfantMortality(List<CountryExt> countries, Integer rate) {
        final Calendar calendar = reportHelperService.initCalendar(timeSource.currentTimestamp());
        final String sqlQuery = reportHelperService.formatQueryWithIds(countries, resources.getResourceAsString("com/borets/wedb/sql/reports/infant-mortality-select.sql"));
        @SuppressWarnings("unchecked") final List<Object> objectsList = persistence.callInTransaction(em ->
                em.createNativeQuery(sqlQuery)
                        .setParameter("endDate", calendar.getTime())
                        .setParameter("rate", rate)
                        .getResultList()
        );

        return objectsList;
    }

    @Override
    public Integer getInstallQty(List<CountryExt> countries, Date date, Integer window) {
        final Calendar calendar = reportHelperService.initCalendar(date);
        final String sqlQuery = reportHelperService.formatQueryWithIds(countries, resources.getResourceAsString("com/borets/wedb/sql/reports/install-qty-select.sql"));
        return ((Integer) persistence.callInTransaction(em ->
                em.createNativeQuery(sqlQuery)
                        .setParameter("date", calendar.getTime())
                        .setParameter("window", window)
                        .getSingleResult()
        ));
    }

    @Override
    public List<Map<String, Object>> getFirstFailedUnitsQty(List<CountryExt> countries) {
        final List<Object[]> objectsList = persistence.callInTransaction(em ->
                em.createQuery("select e.ffUnit.name, e.ffUnit.id, COUNT(e) from wedb$ActivityDIFA e where e.country in :countries " +
                                "group by e.ffUnit order by COUNT(e)", Object[].class)
                        .setParameter("countries", countries)
                        .getResultList()
        );

        return objectsList.stream()
                .map(objects -> {
                    final HashMap<String, Object> map = new HashMap<>();
                    map.put("ffUnit", objects[0]);
                    map.put("ffUnitId", objects[1]);
                    map.put("qty", objects[2]);
                    return map;
                }).collect(Collectors.toList());
    }

    @Override
    public List<Map<String, Object>> getDifaPerformance(List<CountryExt> countries) {

        final String sqlQuery = reportHelperService.formatQueryWithIds(countries, resources.getResourceAsString("com/borets/wedb/sql/reports/difa-performance-select.sql"));

        @SuppressWarnings("unchecked") final List<Object[]> objectsList = persistence.callInTransaction(em ->
                em.createNativeQuery(sqlQuery)
                        .setParameter("countries", countries)
                        .getResultList()
        );

        return objectsList.stream()
                .map(objects -> {
                    final HashMap<String, Object> map = new HashMap<>();
                    map.put("countryName", objects[0]);
                    map.put("difaQty", objects[1]);
                    map.put("pullQty", objects[2]);
                    map.put("ratio", objects[3]);
                    return map;
                }).collect(Collectors.toList());

    }

    @Override
    public List<Map<String, Object>> getResponsibleParty(List<CountryExt> countries) {

        final List<Object[]> objectsList = persistence.callInTransaction(em ->
                em.createQuery("select e.responsibleParty, count(e) from wedb$ActivityDIFA e where e.country in :countries " +
                                "group by e.responsibleParty", Object[].class)
                        .setParameter("countries", countries)
                        .getResultList());

        return objectsList.stream()
                .map(objects -> {
                    final HashMap<String, Object> map = new HashMap<>();
                    map.put("partyName", messages.getMessage(DifaResponsibleParty.fromId(((int) objects[0]))));
                    map.put("party", objects[0]);
                    map.put("qty", objects[1]);
                    return map;
                }).collect(Collectors.toList());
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