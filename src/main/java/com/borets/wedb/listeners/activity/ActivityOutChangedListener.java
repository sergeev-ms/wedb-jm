package com.borets.wedb.listeners.activity;

import com.borets.wedb.core.ActivityListenerHelper;
import com.borets.wedb.entity.activities.ActivityOut;
import com.borets.wedb.entity.enums.ActivityStatus;
import com.borets.wedb.entity.enums.SystemStatus;
import com.borets.wedb.entity.enums.UnitStatus;
import com.borets.wedb.entity.enums.WellStatus;
import com.borets.wedb.entity.system.System;
import io.jmix.core.DataManager;
import io.jmix.core.FetchPlanBuilder;
import io.jmix.core.Id;
import io.jmix.core.event.EntityChangedEvent;
import org.slf4j.Logger;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import javax.inject.Inject;
import java.util.function.Consumer;

@Component("wedb_ActivityOutChangedListener")
public class ActivityOutChangedListener {
    public ActivityOutChangedListener(DataManager dataManager) {
        this.dataManager = dataManager;
    }
    @Inject
    private Logger log;
    @Inject
    private ActivityListenerHelper activityListenerHelper;
    private final DataManager dataManager;

    @TransactionalEventListener(phase = TransactionPhase.BEFORE_COMMIT)
    public void beforeCommit(EntityChangedEvent<ActivityOut> event) {
        log.info("ActivityOut:beforeCommit {} _started_ for {}", event.getType().name(), event.getEntityId());

        final Consumer<FetchPlanBuilder> systemViewConsumer = vb -> vb.addAll("dateOut", "out", "status");

        System system;
        ActivityOut activity = dataManager.load(event.getEntityId())
                .fetchPlan(viewBuilder -> {
                    viewBuilder.addAll("dateAct", "state")
                            .add("system", systemViewConsumer.andThen(vb -> vb
                                    .add("systemUnits", systemUnitsVb -> systemUnitsVb
                                            .add("unit", unitVb -> unitVb
                                                    .add("status")
                                            )
                                    )
                            ));
                })
                .one();
        system = activity.getSystem();

        switch (event.getType()) {
            case CREATED, UPDATED -> {
                if (event.getChanges().isChanged("prevActivity")) {
                    activityListenerHelper.setRootActivity(activity);
                    dataManager.save(activity);
                } else
                    log.info("PrevActivity was not changed");

                if (event.getChanges().isChanged("dateAct")) {
                    system.setDateOut(activity.getDateAct());
                    log.info("{} OutDate was setup to {}", system, activity.getDateAct());
                }

                if (io.jmix.core.event.EntityChangedEvent.Type.CREATED.equals(event.getType())) {
                    system.setOut(activity);
                    log.info("{} Out was setup to {}", system, activity);
                }

                if (event.getChanges().isChanged("state") && ActivityStatus.APPROVED.equals(activity.getState())) {
                    activity.getWell().setRemovalDate(activity.getDateAct());
                    activity.getWell().setRemovalReason(activity.getReason());
                    log.debug("{} removalDate changed to {}", activity.getWell(), activity.getDateAct());

                    if (isSystemInstalledOrRunning(system)) {
                        system.setStatus(SystemStatus.OUT);
                        log.info("{} status was changed to {}", system.getId().toString(), system.getStatus());
                        activityListenerHelper.changeUnitsStatus(system, UnitStatus.OUT);
                        activityListenerHelper.processTracking(activity);
                    } else {
                        log.info("{} status is {}. System and Units statuses not changed", system, system.getStatus());
                    }
                    activityListenerHelper.changeWellStatus(activity.getWell(), WellStatus.OUT);
                }

                if (EntityChangedEvent.Type.CREATED.equals(event.getType())) {
                    activityListenerHelper.processTracking(activity);
                }
            }
            case DELETED -> {
                final Id<System> systemId = event.getChanges().getOldValue("system");
                if (systemId != null) {
                    system = dataManager.load(systemId)
                            .fetchPlan(systemViewConsumer)
                            .one();
                    system.setDateOut(null);
                    system.setOut(null);
                }
            }
        }
        if (system != null) {
            dataManager.save(system);
        }
        log.info("ActivityOut:beforeCommit {} _finished_ for {}", event.getType().name(), event.getEntityId());
    }

    private boolean isSystemInstalledOrRunning(System system) {
        return SystemStatus.INSTALLED.equals(system.getStatus()) || SystemStatus.RUNNING.equals(system.getStatus());
    }
}