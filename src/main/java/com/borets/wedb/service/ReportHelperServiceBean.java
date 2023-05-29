package com.borets.wedb.service;

import io.jmix.core.Entity;
import io.jmix.core.entity.EntityValues;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Service(ReportHelperService.NAME)
public class ReportHelperServiceBean implements ReportHelperService {

    @Override
    public List<Map<String, Object>> pivotReportData(List<Map<String, Object>> data, String groupByProperty, String pivotProperty, String valueProperty) {
        List<Map<String, Object>> result = new ArrayList<>();

        data.forEach(stringObjectMap -> {
            final Optional<Map<String, Object>> dataItemOp = result.stream()
                    .filter(dataItemMap -> dataItemMap.containsValue(stringObjectMap.get(groupByProperty)))
                    .findFirst();
            final Map<String, Object> dataItem;
            if (dataItemOp.isPresent()) {
                dataItem = dataItemOp.get();
            } else {
                dataItem = new HashMap<>();
                dataItem.put(groupByProperty, stringObjectMap.get(groupByProperty));
                result.add(dataItem);
            }

            final Object pivotColumnName = stringObjectMap.get(pivotProperty);
            dataItem.put(pivotColumnName.toString(), stringObjectMap.get(valueProperty));
        });

        return result;
    }


    @Override
    public List<Map<String, Object>> pivotReportData(List<Map<String, Object>> data, String groupByProperty, String pivotProperty, String valueProperty, AggregationMode mode) {

        final Map<Object, List<Map<String, Object>>> rows = data.stream()
                .collect(Collectors.groupingBy(stringObjectMap -> stringObjectMap.get(groupByProperty), TreeMap::new, Collectors.toList()));

        final LinkedList<Map<String, Object>> maps = new LinkedList<>();
        for (Map.Entry<Object, List<Map<String, Object>>> entry : rows.entrySet()) {
            final HashMap<String, Object> map = new HashMap<>();
            map.put(groupByProperty, entry.getKey());

            final HashMap<Object, Set<Map<String, Object>>> groupedByPivotProperty = entry.getValue().stream()
                    .collect(Collectors.groupingBy(stringObjectMap -> String.valueOf(stringObjectMap.get(pivotProperty)), HashMap::new, Collectors.toSet()));

            for (Map.Entry<Object, Set<Map<String, Object>>> objectSetEntry : groupedByPivotProperty.entrySet()) {
                final Collector<Map<String, Object>, ?, Double> collector;
                if (AggregationMode.AVG.equals(mode)) {
                    collector = Collectors.averagingInt(value -> (((Integer) value.get(valueProperty))));
                } else {
                    collector = Collectors.summingDouble(value -> ((Integer) value.get(valueProperty)));
                }
                final Double aggrValue = objectSetEntry.getValue().stream().collect(collector);
                map.put(objectSetEntry.getKey().toString(), aggrValue);
            }
            maps.add(map);
        }
        return maps;
    }

    @Override
    public String formatQueryWithIds(List<? extends Entity> entities, String sqlQuery) {
        String entityIds = null;
        if (!CollectionUtils.isEmpty(entities))
            entityIds = entities.stream()
                    .map(country -> "'" + EntityValues.getId(country).toString() + "'")
                    .collect(Collectors.joining(","));
        return String.format(sqlQuery, String.valueOf(entityIds));
    }

    public Calendar initCalendar(Date date) {
        final Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        if (calendar.getMaximum(Calendar.DAY_OF_MONTH) != calendar.get(Calendar.DAY_OF_MONTH)) {
            calendar.add(Calendar.MONTH, -1);
            calendar.set(Calendar.DAY_OF_MONTH, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
        }
        return calendar;
    }


}