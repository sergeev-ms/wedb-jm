package com.borets.wedb.jmx;

import com.borets.wedb.entity.enums.UnitStatus;
import com.borets.wedb.entity.system.System;
import com.borets.wedb.entity.system.SystemUnit;
import com.haulmont.cuba.core.global.CommitContext;
import com.haulmont.cuba.core.global.DataManager;
import com.haulmont.cuba.core.global.EntitySet;
import io.jmix.core.security.Authenticated;
import org.springframework.stereotype.Component;

import javax.inject.Inject;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

@Component("wedb_FixData")
public class FixData implements FixDataMBean {
    @Inject
    private DataManager dataManager;

    @Authenticated
    @Override
    public String setupUnitStatus(String systemId, int statusId) {
        final UUID uuid = UUID.fromString(systemId);
        final System system = dataManager.load(System.class)
                .id(uuid)
                .view(viewBuilder -> viewBuilder
                        .add("systemUnits", systemUnitVb -> systemUnitVb
                                .add("unit", unitVb -> unitVb.add("status"))
                        )
                )
                .optional()
                .orElse(null);
        if (system == null)
            return "Can`t find System with id " + systemId;
        final CommitContext cc = new CommitContext();
        system.getSystemUnits().stream()
                .map(SystemUnit::getUnit)
                .forEach(unit -> {
                    unit.setStatus(UnitStatus.fromId(statusId));
                    cc.addInstanceToCommit(unit);
                });
        final EntitySet entities = dataManager.commit(cc);
        return entities.stream().map(Objects::toString).collect(Collectors.joining("\n"));
    }
}