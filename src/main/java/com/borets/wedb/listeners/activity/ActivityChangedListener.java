package com.borets.wedb.listeners.activity;

import com.borets.wedb.entity.activities.Activity;
import io.jmix.core.DataManager;
import io.jmix.core.event.EntityChangedEvent;
import io.jmix.data.Sequence;
import io.jmix.data.Sequences;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import java.text.DateFormat;
import java.text.SimpleDateFormat;

@Component("wedb_ActivityChangedListener")
public class ActivityChangedListener {

    public ActivityChangedListener(Sequences sequences, DataManager dataManager) {
        this.sequences = sequences;
        this.dataManager = dataManager;
    }

    private final Sequences sequences;
    private final DataManager dataManager;

    @Order(Ordered.HIGHEST_PRECEDENCE + 100)
    @TransactionalEventListener(phase = TransactionPhase.BEFORE_COMMIT)
    public <T extends Activity> void beforeCommit(io.jmix.core.event.EntityChangedEvent<T> event) {
        if (EntityChangedEvent.Type.CREATED.equals(event.getType())) {
            final Activity activity = dataManager.load(event.getEntityId()).one();

            String numberTemplate = "%s.%s.%s.%04d";

            DateFormat dateFormatter = new SimpleDateFormat("yyyy");
            String year = dateFormatter.format(activity.getDateAct());
            String sequenceId = activity.getClass().getSimpleName() + "_" + activity.getCountry().getCode().toUpperCase() + "_" + year;
            Long nextNumber = sequences.createNextValue(Sequence.withName(sequenceId));
            String activityNumber = String.format(numberTemplate, activity.getCountry().getCode().toUpperCase(),
                    activity.getTypeAct().getId().toUpperCase(), year.substring(2), nextNumber);
            activity.setNumberAct(activityNumber);
            dataManager.save(activity);
        }
    }
}