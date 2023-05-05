package com.borets.wedb.listeners.activity;

import com.borets.wedb.entity.activities.Activity;
import com.haulmont.cuba.core.TransactionalDataManager;
import com.haulmont.cuba.core.app.UniqueNumbersAPI;
import com.haulmont.cuba.core.app.events.EntityChangedEvent;
import com.haulmont.cuba.core.entity.contracts.Id;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import javax.inject.Inject;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.UUID;

@Component("wedb_ActivityChangedListener")
public class ActivityChangedListener {

    @Inject
    private TransactionalDataManager transactionalDataManager;
    @Inject
    private UniqueNumbersAPI uniqueNumbersAPI;

    @TransactionalEventListener(phase = TransactionPhase.BEFORE_COMMIT)
    public <T extends Activity> void beforeCommit(EntityChangedEvent<T, UUID> event) {
        if (EntityChangedEvent.Type.CREATED.equals(event.getType())) {
            final Id<T, UUID> entityId = event.getEntityId();
            final Activity activity = transactionalDataManager.load(entityId).one();

            String numberTemplate = "%s.%s.%s.%04d";

            DateFormat dateFormatter = new SimpleDateFormat("yyyy");
            String year = dateFormatter.format(activity.getDateAct());
            String sequenceId = activity.getClass().getSimpleName() + "_" + activity.getCountry().getCode().toUpperCase() + "_" + year;
            Long nextNumber = uniqueNumbersAPI.getNextNumber(sequenceId);
            String activityNumber = String.format(numberTemplate, activity.getCountry().getCode().toUpperCase(),
                    activity.getTypeAct().getId().toUpperCase(), year.substring(2), nextNumber);
            activity.setNumberAct(activityNumber);
            transactionalDataManager.save(activity);
        }
    }
}