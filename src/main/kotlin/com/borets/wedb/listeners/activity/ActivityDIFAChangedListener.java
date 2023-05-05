package com.borets.wedb.listeners.activity;

import com.borets.wedb.core.ActivityListenerHelper;
import com.borets.wedb.entity.activities.ActivityDIFA;
import com.haulmont.cuba.core.TransactionalDataManager;
import com.haulmont.cuba.core.app.events.EntityChangedEvent;
import org.slf4j.Logger;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import javax.inject.Inject;
import java.util.UUID;

@Component("wedb_ActivityDIFAChangedListener")
public class ActivityDIFAChangedListener {

    @Inject
    private TransactionalDataManager transactionalDataManager;
    @Inject
    private Logger log;
    @Inject
    private ActivityListenerHelper activityListenerHelper;

    @TransactionalEventListener(phase = TransactionPhase.BEFORE_COMMIT)
    public void beforeCommit(EntityChangedEvent<ActivityDIFA, UUID> event) {
        log.info("ActivityDIFA:beforeCommit {} _started_ for {}", event.getType().name(), event.getEntityId());

        ActivityDIFA activity = transactionalDataManager.load(event.getEntityId())
                .view(viewBuilder ->
                        viewBuilder.addAll("dateAct", "state", "prevActivity"))
                .one();

        switch (event.getType()) {
            case CREATED:
            case UPDATED: {
                if (event.getChanges().isChanged("prevActivity")) {
                    activityListenerHelper.setRootActivity(activity);
                    transactionalDataManager.save(activity);
                } else
                    log.info("PrevActivity was not changed");
            }
            break;
        }
        log.info("ActivityDIFA:beforeCommit {} _finished_ for {}", event.getType().name(), event.getEntityId());
    }
}