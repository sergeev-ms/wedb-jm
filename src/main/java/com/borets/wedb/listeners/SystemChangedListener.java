package com.borets.wedb.listeners;

import com.borets.wedb.entity.system.System;
import com.borets.wedb.entity.system.SystemUnit;
import com.borets.wedb.entity.units.*;
import com.haulmont.cuba.core.TransactionalDataManager;
import com.haulmont.cuba.core.app.events.EntityChangedEvent;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.slf4j.Logger;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import javax.inject.Inject;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

@Component("wedb_SystemChangedListener")
public class SystemChangedListener {

    @Inject
    private TransactionalDataManager txDataManager;
    @Inject
    private Logger log;

    @TransactionalEventListener(phase = TransactionPhase.BEFORE_COMMIT)
    public void beforeCommit(EntityChangedEvent<System, UUID> event) {
        log.info("System:beforeCommit {} _started_ for {}", event.getType().name(), event.getEntityId());

        final System system = txDataManager.load(event.getEntityId())
                .view("system-with-units-view")
                .optional().orElse(null);
        if (system == null) {
            log.error("System with id {} is null", event.getEntityId().getValue());
            return;
        }

        switch (event.getType()) {
            case DELETED:
                return;
            case CREATED:
            case UPDATED:
                setupCalculatedAttributes(system);
                break;
        }
        txDataManager.save(system);
        log.info("System:beforeCommit {} _finished_ for {}", event.getType().name(), event.getEntityId());
    }

    private void setupCalculatedAttributes(System entity) {
        final List<Unit> units = entity.getSystemUnits().stream()
                .map(SystemUnit::getUnit)
                .collect(Collectors.toList());
        if (CollectionUtils.isEmpty(units))
            return;

        final List<UnitMotor> motorList = units.stream()
                .filter(UnitMotor.class::isInstance)
                .map(unit -> txDataManager.load(UnitMotor.class).id(unit.getId()).view("unitChangedListener-view").one())
                .collect(Collectors.toList());
        final List<UnitPump> pumpList = units.stream()
                .filter(UnitPump.class::isInstance)
                .map(unit -> txDataManager.load(UnitPump.class).id(unit.getId()).view("unitChangedListener-view").one())
                .collect(Collectors.toList());
        final List<Unit> gsList = units.stream().filter(UnitGS.class::isInstance).collect(Collectors.toList());
        final List<UnitMotorSeal> motorSealList = units.stream()
                .filter(UnitMotorSeal.class::isInstance)
                .map(unit -> txDataManager.load(UnitMotorSeal.class).id(unit.getId()).view("unitChangedListener-view").one())
                .collect(Collectors.toList());
        final List<UnitCable> cableList = units.stream().filter(UnitCable.class::isInstance)
                .map(UnitCable.class::cast)
                .collect(Collectors.toList());

        if (!CollectionUtils.isEmpty(pumpList)) {
            entity.setStageQnty(getStageCount(pumpList));
            setupFlowRates(entity, pumpList);
            pumpList.stream()
                    .map(UnitPump::getSystemType)
                    .filter(Objects::nonNull)
                    .findFirst()
                    .ifPresent(entity::setType);
            pumpList.stream()
                    .map(UnitPump::getAssemblyType)
                    .filter(Objects::nonNull)
                    .findFirst()
                    .ifPresent(entity::setPumpAssemblyType);
        }
        if (!motorList.isEmpty()) {
            entity.setMotorSeries(motorList.stream().map(UnitMotor::getUnitSize).filter(Objects::nonNull).findFirst().orElse(null));
            entity.setTotalMotorPower(getTotalMotorPower(motorList));
            motorList.stream()
                    .map(UnitMotor::getMotorType)
                    .filter(Objects::nonNull)
                    .findFirst()
                    .ifPresent(entity::setMotorType);
        }

        if (!CollectionUtils.isEmpty(gsList))
            entity.setTotalSeparatorCount(gsList.size());

        if (!CollectionUtils.isEmpty(motorSealList)) {
            entity.setTotalSealCount(motorSealList.size());
            motorSealList.stream()
                    .map(UnitMotorSeal::getCapability)
                    .filter(Objects::nonNull)
                    .findFirst()
                    .ifPresent(entity::setSealLoadingCapability);
        }

        if (!CollectionUtils.isEmpty(cableList))
            setTotalNumberOfSplices(entity, cableList);
    }

    private void setTotalNumberOfSplices(System entity, List<UnitCable> cableList) {
        final int sum = cableList.stream().mapToInt(UnitCable::getCableNumOfSplices).sum();
        entity.setCableNumSplices(sum + cableList.size() - 1);
    }

    private int getTotalMotorPower(List<UnitMotor> motorList) {
        return motorList.stream()
                .mapToInt(unit -> {
                    int motorPower = 0;
                    String power = unit.getUnitPower();
                    boolean matches;
                    if (power != null) {
                        power = power.trim().toUpperCase().replaceAll("\\s+", "");
                        matches = power.matches("(\\d*)(HP)|\\d");
                        if (matches) {
                            try {
                                motorPower = Integer.parseInt(power.replace("HP", ""));
                            } catch (NumberFormatException e) {
                                log.error("Error while getting Motor power");
                                log.debug(ExceptionUtils.getStackTrace(e));
                            }
                        }
                    }
                    return motorPower;
                }).sum();
    }

    private void setupFlowRates(System entity, List<UnitPump> pumpList) {
        final List<UnitPump> pumps = pumpList.stream()
                .filter(unitPump -> unitPump.getFlowrate() != null)
                .sorted(Comparator.comparing(unitPump -> unitPump.getFlowrate().getValue()))
                .collect(Collectors.toList());

        if (!pumps.isEmpty()) {
            final UnitPump lowestFrPump = pumps.get(0);
            entity.setPumpFlowrate(lowestFrPump.getFlowrate());
            entity.setPumpSeries(lowestFrPump.getUnitSize());

            if (pumps.size() > 1) {
                final UnitPump highestFrPump = pumps.get(pumps.size() - 1);
                entity.setPumpFlowrateTapper(highestFrPump.getFlowrate());
                entity.setPumpSeriesTaper(highestFrPump.getUnitSize());
            }
        }
    }

    private int getStageCount(List<UnitPump> pumpList) {
        return pumpList.stream()
                .mapToInt(unit -> {
                    int stg = 0;
                    String unitStageCount = unit.getStageCount();
                    if (unitStageCount == null)
                        return stg;
                    unitStageCount = unitStageCount.trim().toUpperCase().replaceAll("\\s+", "");
                    boolean matches = unitStageCount.matches("(\\d+)(STG)|\\d+");
                    if (matches)
                        try {
                            stg = Integer.parseInt(unitStageCount.replace("STG", ""));
                        } catch (NumberFormatException e) {
                            log.error("Error while getting Pump stages");
                            log.debug(ExceptionUtils.getStackTrace(e));
                        }
                    return stg;
                }).sum();
    }
}