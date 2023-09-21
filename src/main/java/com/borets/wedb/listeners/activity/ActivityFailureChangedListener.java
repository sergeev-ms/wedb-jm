package com.borets.wedb.listeners.activity;

import com.borets.wedb.core.ActivityListenerHelper;
import com.borets.wedb.entity.activities.ActivityFailure;
import com.borets.wedb.entity.enums.ActivityStatus;
import com.borets.wedb.entity.enums.SystemStatus;
import com.borets.wedb.entity.enums.UnitStatus;
import com.borets.wedb.entity.enums.WellStatus;
import com.borets.wedb.entity.system.System;
import io.jmix.core.DataManager;
import io.jmix.core.Id;
import io.jmix.core.event.EntityChangedEvent;
import org.slf4j.Logger;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import javax.inject.Inject;

@Component("wedb_ActivityFailureChangedListener")
public class ActivityFailureChangedListener {
    public ActivityFailureChangedListener(DataManager dataManager) {
        this.dataManager = dataManager;
    }
    private final DataManager dataManager;
    @Inject
    private Logger log;

    @Inject
    private ActivityListenerHelper activityListenerHelper;

    @TransactionalEventListener(phase = TransactionPhase.BEFORE_COMMIT)
    public void beforeCommit(io.jmix.core.event.EntityChangedEvent<ActivityFailure> event) {
        log.info("ActivityFailure:beforeCommit {} _started_ for {}", event.getType().name(), event.getEntityId());
        System system = null;
        switch (event.getType()) {
            case CREATED, UPDATED -> {
                ActivityFailure activity = dataManager.load(event.getEntityId())
                        .fetchPlan(viewBuilder -> viewBuilder
                                .addAll("dateAct", "typeAct", "state", "reason")
                                .add("system", vb -> vb.addAll("dateFailure", "failure", "failReason", "status")
                                        .add("systemUnits", systemUnitsVb -> systemUnitsVb
                                                .add("condition")
                                                .add("unit", unitVb -> unitVb
                                                        .add("status")
                                                )
                                        )
                                )
                        )
                        .one();

                if (event.getChanges().isChanged("prevActivity")) {
                    activityListenerHelper.setRootActivity(activity);
                    dataManager.save(activity);
                } else
                    log.info("PrevActivity was not changed");

                system = activity.getSystem();

                if (event.getChanges().isChanged("dateAct")) {
                    system.setDateFailure(activity.getDateAct());
                    log.info("{} FailureDate was setup to {}", system, activity.getDateAct());
                }

                if (event.getChanges().isChanged("reason")) {
                    system.setFailReason(activity.getReason());
                    log.info("{} FailureReason was setup to {}", system, activity.getReason());
                }

                if (io.jmix.core.event.EntityChangedEvent.Type.CREATED.equals(event.getType())) {
                    system.setFailure(activity);
                    log.info("{} Install was setup to {}", system, activity);
                }

                if (event.getChanges().isChanged("state") && ActivityStatus.APPROVED.equals(activity.getState())) {
                    system.setStatus(SystemStatus.FAILED);
                    log.info("{} Status was setup to {}", system, system.getStatus());

                    activityListenerHelper.changeUnitsStatus(system, UnitStatus.FAILED);
                    activityListenerHelper.changeWellStatus(activity.getWell(), WellStatus.FAILED);
                    activityListenerHelper.processLogs(activity);
                }

                if (EntityChangedEvent.Type.CREATED.equals(event.getType())) {
                    activityListenerHelper.processTracking(activity);
                }
            }
            case DELETED -> {
                final Id<System> systemId = event.getChanges().getOldValue("system");
                if (systemId != null) {
                    system = dataManager.load(systemId)
                            .fetchPlan(vb -> vb.addAll("dateFailure", "failure", "failReason", "status"))
                            .one();
                    if (event.getEntityId().getValue().equals(system.getFailure().getId())) {
                        system.setDateFailure(null);
                        system.setFailure(null);
                        system.setFailReason(null);
                    }
                }
            }
        }
        if (system != null)
            dataManager.save(system);
        log.info("ActivityFailure:beforeCommit {} _finished_ for {}", event.getType().name(), event.getEntityId());
    }
}