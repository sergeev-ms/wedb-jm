//package com.borets.wedb.security;
//
//import com.borets.wedb.entity.activities.ActivityPull;
//import com.borets.wedb.entity.enums.ActivityStatus;
//import com.borets.wedb.helper.AccessHelper;
//import com.haulmont.cuba.core.app.SetupAttributeAccessHandler;
//import com.haulmont.cuba.core.app.events.SetupAttributeAccessEvent;
//import com.haulmont.cuba.core.global.UserSessionSource;
//import org.springframework.stereotype.Component;
//
//import javax.inject.Inject;
//
//
//@Component("wedb_ActivityPullAttributeAccessHandler")
//public class ActivityPullAttributeAccessHandler implements SetupAttributeAccessHandler<ActivityPull> {
//    @Inject
//    private UserSessionSource userSessionSource;
//
//    @Override
//    public boolean supports(Class clazz) {
//        return ActivityPull.class.isAssignableFrom(clazz);
//    }
//
//    @Override
//    public void setupAccess(SetupAttributeAccessEvent<ActivityPull> event) {
//        if (AccessHelper.isUserAdmin(userSessionSource))
//            return;
//
//        final ActivityPull activity = event.getEntity();
//        final ActivityStatus state = activity.getState();
//
//        final boolean isApproved = ActivityStatus.APPROVED.equals(state);
//        if (isApproved) {
//            event.addReadOnly("sensorStopDate");
//            event.addReadOnly("failureDate");
//            event.addReadOnly("pullReason");
//            event.addReadOnly("pullComment");
//            event.addReadOnly("fsTechnician");
//        }
//    }
//}
