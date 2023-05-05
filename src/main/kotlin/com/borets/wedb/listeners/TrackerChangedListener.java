package com.borets.wedb.listeners;

import com.borets.wedb.entity.newtech.Tracker;
import com.haulmont.chile.core.model.MetaClass;
import com.haulmont.cuba.core.TransactionalDataManager;
import com.haulmont.cuba.core.app.UniqueNumbersAPI;
import com.haulmont.cuba.core.app.events.EntityChangedEvent;
import com.haulmont.cuba.core.app.events.EntityPersistingEvent;
import io.jmix.core.Metadata;
import io.jmix.core.TimeSource;
import org.apache.commons.compress.utils.Sets;
import org.slf4j.Logger;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import javax.inject.Inject;
import java.time.Instant;
import java.time.ZoneId;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Component("wedb_TrackerChangedListener")
public class TrackerChangedListener {
    @Inject
    private UniqueNumbersAPI uniqueNumbersAPI;
    @Inject
    private Metadata metadata;
    @Inject
    private TimeSource timeSource;
    @Inject
    private TransactionalDataManager transactionalDataManager;
    @Inject
    private Logger log;

    @EventListener
    public void beforePersist(EntityPersistingEvent<Tracker> event) {
        final Tracker entity = event.getEntity();
        final MetaClass metaClass = metadata.getClass(entity.getClass());
        final int year = Instant.now().atZone(ZoneId.systemDefault()).getYear();
        if (metaClass != null && entity.getCountry() != null) {
            final String countryCode = entity.getCountry().getCode();
            final long currentNumber = uniqueNumbersAPI.getNextNumber(metaClass.getName() + year);
            entity.setNumber(String.format("%s.NT.%s.%03d", countryCode,
                    String.valueOf(year).substring(2), currentNumber));
        }
    }

    @TransactionalEventListener(phase = TransactionPhase.BEFORE_COMMIT)
    public void onTrackerBeforeCommit(EntityChangedEvent<Tracker, UUID> event) {
        if (EntityChangedEvent.Type.CREATED.equals(event.getType()) ||
                EntityChangedEvent.Type.UPDATED.equals(event.getType())) {
            final HashSet<String> lookupAttributes = Sets.newHashSet("status", "poDate", "exwPlannedDate", "exwActualDate", "estimatedShipDate",
                    "confirmedShipDate", "estimatedArrivalDate", "actualArrival", "estimateInstallDate", "actualInstallDate");
            final Set<String> changedAttributes = event.getChanges().getAttributes();
            String changedAttribute = null;
            for (String attributes : changedAttributes) {
                if (lookupAttributes.contains(attributes)) {
                    changedAttribute = attributes;
                    break;
                }
            }
            if (changedAttribute != null) {
                log.info("{} was updated. Set infoUpdated = {}", changedAttribute, timeSource.currentTimestamp());
                final Tracker tracker = transactionalDataManager.load(event.getEntityId()).one();
                tracker.setInfoUpdated(timeSource.currentTimestamp());
                transactionalDataManager.save(tracker);
            }
        }
    }


}