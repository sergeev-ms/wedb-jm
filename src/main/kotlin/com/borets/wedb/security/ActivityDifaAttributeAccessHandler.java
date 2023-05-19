//package com.borets.wedb.security;
//
//import com.borets.wedb.entity.activities.ActivityDIFA;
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
//@Component("wedb_ActivityDifaAttributeAccessHandler")
//public class ActivityDifaAttributeAccessHandler implements SetupAttributeAccessHandler<ActivityDIFA> {
//    @Inject
//    private UserSessionSource userSessionSource;
//
//    @Override
//    public boolean supports(Class clazz) {
//        return ActivityDIFA.class.isAssignableFrom(clazz);
//    }
//
//    @Override
//    public void setupAccess(SetupAttributeAccessEvent<ActivityDIFA> event) {
//        if (AccessHelper.isUserAdmin(userSessionSource))
//            return;
//
//        final ActivityDIFA activity = event.getEntity();
//        final ActivityStatus state = activity.getState();
//
//        final boolean isApproved = ActivityStatus.APPROVED.equals(state);
//        if (isApproved) {
//            event.addReadOnly("ffUnit");
//            event.addReadOnly("unit");
//            event.addReadOnly("failureGroup");
//            event.addReadOnly("immediateCause");
//            event.addReadOnly("rootCause");
//            event.addReadOnly("responsibleParty");
//            event.addReadOnly("defect");
//            event.addReadOnly("unit");
//        }
//    }
//}
