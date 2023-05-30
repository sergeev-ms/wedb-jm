package com.borets.wedb.listeners.activity;

import com.borets.wedb.core.ActivityListenerHelper;
import com.borets.wedb.entity.activities.ActivityTesting;
import io.jmix.core.DataManager;
import io.jmix.core.event.EntityChangedEvent;
import org.slf4j.Logger;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import javax.inject.Inject;

@Component("wedb_ActivityTestingChangedListener")
public class ActivityTestingChangedListener {
    public ActivityTestingChangedListener(DataManager dataManager) {
        this.dataManager = dataManager;
    }
    @Inject
    private ActivityListenerHelper activityListenerHelper;
    @Inject
    private Logger log;
    private final DataManager dataManager;

    @TransactionalEventListener(phase = TransactionPhase.BEFORE_COMMIT)
    public void beforeCommit(EntityChangedEvent<ActivityTesting> event) {
        log.info("ActivityTesting:beforeCommit {} _started_ for {}", event.getType().name(), event.getEntityId());

        ActivityTesting activity = dataManager.load(event.getEntityId())
                .fetchPlan(viewBuilder ->
                        viewBuilder.addAll("dateAct", "state", "prevActivity"))
                .one();

        switch (event.getType()) {
            case CREATED, UPDATED -> {
                if (event.getChanges().isChanged("prevActivity")) {
                    activityListenerHelper.setRootActivity(activity);
                    dataManager.save(activity);
                } else
                    log.info("PrevActivity was not changed");
            }
        }
        log.info("ActivityTesting:beforeCommit {} _finished_ for {}", event.getType().name(), event.getEntityId());
    }
}