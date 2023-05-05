package com.borets.wedb.listeners.activity;

import com.borets.wedb.core.ActivityListenerHelper;
import com.borets.wedb.entity.activities.ActivityPull;
import com.borets.wedb.entity.enums.ActivityStatus;
import com.borets.wedb.entity.enums.SystemStatus;
import com.borets.wedb.entity.enums.UnitStatus;
import com.borets.wedb.entity.enums.WellStatus;
import com.borets.wedb.entity.system.System;
import com.haulmont.cuba.core.TransactionalDataManager;
import com.haulmont.cuba.core.app.events.EntityChangedEvent;
import com.haulmont.cuba.core.entity.contracts.Id;
import org.slf4j.Logger;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import javax.inject.Inject;
import java.util.UUID;

@Component("wedb_ActivityPullChangedListener")
public class ActivityPullChangedListener {

    @Inject
    private TransactionalDataManager transactionalDataManager;
    @Inject
    private Logger log;
    @Inject
    private ActivityListenerHelper activityListenerHelper;

    @TransactionalEventListener(phase = TransactionPhase.BEFORE_COMMIT)
    public void beforeCommit(EntityChangedEvent<ActivityPull, UUID> event) {
        log.info("ActivityPull:beforeCommit {} _started_ for {}", event.getType().name(), event.getEntityId());

        System system = null;
        switch (event.getType()) {
            case CREATED:
            case UPDATED: {
                ActivityPull activity = transactionalDataManager.load(event.getEntityId())
                        .view(viewBuilder ->
                                viewBuilder
                                        .addAll("dateAct", "state", "pullReason")
                                        .add("system", vb -> vb.addAll("datePull", "pull", "status", "pullReason")
                                                .add("systemUnits", systemUnitsVb -> systemUnitsVb
                                                        .add("unit", unitVb -> unitVb
                                                                .add("status")
                                                        )
                                                )
                                        )
                        )
                        .one();

                if (event.getChanges().isChanged("prevActivity")) {
                    activityListenerHelper.setRootActivity(activity);
                    transactionalDataManager.save(activity);
                } else
                    log.info("PrevActivity was not changed");

                system = activity.getSystem();

                if (event.getChanges().isChanged("dateAct")) {
                    system.setDatePull(activity.getDateAct());
                    log.info("{} PullDate was setup to {}", system, activity.getDateAct());
                }

                if (event.getChanges().isChanged("pullReason")) {
                    system.setPullReason(activity.getPullReason());
                    log.info("{} PullReason was setup to {}", system, activity.getPullReason());
                }

                if (EntityChangedEvent.Type.CREATED.equals(event.getType())) {
                    system.setPull(activity);
                    log.info("{} Pull was setup to {}", system, activity);
                }

                if (event.getChanges().isChanged("state") && ActivityStatus.APPROVED.equals(activity.getState())) {
                    system.setStatus(SystemStatus.PULLED);
                    log.info("{} Status was setup to {}", system, system.getStatus());

                    activityListenerHelper.changeUnitsStatus(system, UnitStatus.READY);
                    activityListenerHelper.changeWellStatus(activity.getWell(), WellStatus.READY);
                    activityListenerHelper.processLogs(activity);
                }

                if (EntityChangedEvent.Type.CREATED.equals(event.getType())) {
                    activityListenerHelper.processTracking(activity);
                }
            }
            break;
            case DELETED: {
                final Id<System, UUID> systemId = event.getChanges().getOldValue("system");
                if (systemId != null) {
                    system = transactionalDataManager.load(systemId)
                            .view(vb -> vb.addAll("datePull", "pull", "status", "pullReason"))
                            .one();
                    if (event.getEntityId().getValue().equals(system.getPull().getId())) {
                        system.setDatePull(null);
                        system.setPull(null);
                        system.setPullReason(null);
                    }
                }
            }
            break;
        }
        if (system != null)
            transactionalDataManager.save(system);
        log.info("ActivityPull:beforeCommit {} _finished_ for {}", event.getType().name(), event.getEntityId());
    }
}