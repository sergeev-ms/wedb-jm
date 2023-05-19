package com.borets.wedb.listeners.entity;

import com.borets.wedb.entity.system.System;
import com.borets.wedb.entity.system.SystemUnit;
import com.borets.wedb.entity.units.Unit;
import com.haulmont.cuba.core.EntityManager;
import com.haulmont.cuba.core.global.View;
import com.haulmont.cuba.core.global.ViewBuilder;
import com.haulmont.cuba.core.listener.BeforeDetachEntityListener;
import io.jmix.core.EntityStates;
import io.jmix.core.FetchPlan;
import org.apache.commons.lang3.BooleanUtils;
import org.springframework.stereotype.Component;

import javax.inject.Inject;
import java.util.Comparator;
import java.util.Objects;

@Component(UnitEntityListener.NAME)
public class UnitEntityListener implements BeforeDetachEntityListener<Unit> {
    public static final String NAME = "wedb_UnitEntityListener";
    @Inject
    private EntityStates entityStates;

    private final ThreadLocal<Boolean> calculateTransient = new ThreadLocal<>();

    @Override
    public void onBeforeDetach(Unit unit, EntityManager entityManager) {
        if (BooleanUtils.isNotTrue(calculateTransient.get()))
            return;

        final FetchPlan viewOwner = ViewBuilder.of(Unit.class)
                .add("systemUnits", vbSu -> vbSu
                        .add("owner")
                        .add("system", vbS -> vbS.add("dateInstall")))
                .build();
        if (entityStates.isLoadedWithFetchPlan(unit, viewOwner)) {
            if (unit.getSystemUnits() != null) { //replace with Stream.ofNullable() with java9
                unit.getSystemUnits().stream()
                        .sorted(Comparator.comparing(systemUnit -> ((SystemUnit) systemUnit).getSystem().getDateInstall())
                                .reversed())
                        .map(SystemUnit::getOwner)
                        .findFirst()
                        .ifPresent(unit::setOwn);
            }
        }

        final FetchPlan viewCondition = ViewBuilder.of(Unit.class)
                .add("systemUnits", vbSu -> vbSu
                        .add("condition")
                        .add("system", vbS -> vbS.add("dateInstall")))
                .build();
        if (entityStates.isLoadedWithFetchPlan(unit, viewCondition)) {
            if (unit.getSystemUnits() != null) {
                unit.getSystemUnits().stream()
                        .sorted(Comparator.comparing(systemUnit -> ((SystemUnit) systemUnit).getSystem().getDateInstall())
                                .reversed())
                        .map(SystemUnit::getCondition)
                        .filter(Objects::nonNull)
                        .findFirst()
                        .ifPresent(unit::setUnitCondition);
            }
        }

        final FetchPlan viewRl = ViewBuilder.of(Unit.class)
                .add("systemUnits", vbSu -> vbSu
                        .add("system", vbS -> vbS.
                                addAll("dateInstall", "crl")))
                .build();
        if (entityStates.isLoadedWithFetchPlan(unit, viewRl)) {
            if (unit.getSystemUnits() != null) {
                int rlSum = unit.getSystemUnits()
                        .stream()
                        .map(SystemUnit::getSystem)
                        .peek(entityManager::detach)
                        .map(System::getCrl)
                        .filter(Objects::nonNull)
                        .mapToInt(value -> value)
                        .sum();

                unit.setRunlife(rlSum);
            }
        }
    }

    public void setCalculateTransient(boolean calculateTransient) {
        this.calculateTransient.set(calculateTransient);
    }
}