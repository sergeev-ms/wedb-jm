package com.borets.wedb.core;

import com.borets.wedb.entity.RequestWell;
import com.borets.wedb.entity.activities.Activity;
import com.borets.wedb.entity.enums.ActivityStatus;
import com.borets.wedb.entity.enums.WellRequestStatus;
import com.haulmont.cuba.core.Persistence;
import com.haulmont.cuba.core.Transaction;
import org.springframework.stereotype.Component;

import javax.inject.Inject;
import java.util.UUID;

@Component(ApprovalProcessor.Name)
public class ApprovalHelper implements ApprovalProcessor {
    @Inject
    private Persistence persistence;

    @Override
    public void updateActivityState(UUID entityId, String stateName) {
//        try (Transaction tx = persistence.createTransaction()) {
//            Activity document = persistence.getEntityManager().find(Activity.class, entityId);
//            if (document != null) {
//                ActivityStatus state = ActivityStatus.valueOf(stateName);
//                document.setState(state);
//            }
//            tx.commit();
//        }
    }

    @Override
    public void updateWellRequestState(UUID entityId, String stateName) {
//        try (Transaction tx = persistence.createTransaction()) {
//            RequestWell wellRequest = persistence.getEntityManager().find(RequestWell.class, entityId);
//            if (wellRequest != null) {
//                WellRequestStatus status = WellRequestStatus.valueOf(stateName);
//                wellRequest.setRequestStatus(status);
//            }
//            tx.commit();
//        }

    }
}
