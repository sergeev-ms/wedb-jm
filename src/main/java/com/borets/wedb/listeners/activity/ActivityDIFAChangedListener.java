package com.borets.wedb.listeners.activity;

import com.borets.wedb.core.ActivityListenerHelper;
import com.borets.wedb.entity.activities.ActivityDIFA;
import io.jmix.core.DataManager;
import io.jmix.core.event.EntityChangedEvent;
import org.slf4j.Logger;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import javax.inject.Inject;

@Component("wedb_ActivityDIFAChangedListener")
public class ActivityDIFAChangedListener {
    public ActivityDIFAChangedListener(DataManager dataManager) {
        this.dataManager = dataManager;
    }
    private final DataManager dataManager;
    @Inject
    private Logger log;

    @Inject
    private ActivityListenerHelper activityListenerHelper;

    @TransactionalEventListener(phase = TransactionPhase.BEFORE_COMMIT)
    public void beforeCommit(EntityChangedEvent<ActivityDIFA> event) {
        log.info("ActivityDIFA:beforeCommit {} _started_ for {}", event.getType().name(), event.getEntityId());

        ActivityDIFA activity = dataManager.load(event.getEntityId())
                .fetchPlan(viewBuilder -> viewBuilder.addAll("dateAct", "state", "prevActivity"))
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
        log.info("ActivityDIFA:beforeCommit {} _finished_ for {}", event.getType().name(), event.getEntityId());
    }
}