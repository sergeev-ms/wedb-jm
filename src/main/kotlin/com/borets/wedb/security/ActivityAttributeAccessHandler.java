//package com.borets.wedb.security;
//
//import com.borets.wedb.entity.activities.Activity;
//import com.borets.wedb.entity.enums.ActivityStatus;
//import com.borets.wedb.helper.AccessHelper;
//import com.haulmont.cuba.core.app.SetupAttributeAccessHandler;
//import com.haulmont.cuba.core.app.events.SetupAttributeAccessEvent;
//import com.haulmont.cuba.core.global.UserSessionSource;
//import org.springframework.stereotype.Component;
//
//import javax.inject.Inject;
//
//@Component("wedb_ActivityAttributeAccessHandler")
//public class ActivityAttributeAccessHandler implements SetupAttributeAccessHandler<Activity> {
//    @Inject
//    private UserSessionSource userSessionSource;
//
//    @Override
//    public boolean supports(Class clazz) {
//        return Activity.class.isAssignableFrom(clazz);
//    }
//
//    @Override
//    public void setupAccess(SetupAttributeAccessEvent<Activity> event) {
//        final Activity activity = event.getEntity();
//
//        if (AccessHelper.isUserAdmin(userSessionSource)) {
//            return;
//        }
//
//        event.addReadOnly("state");
//
//        final boolean isApproved = ActivityStatus.APPROVED.equals(activity.getState());
//        if (isApproved) {
//            event.addReadOnly("dateAct");
//            event.addReadOnly("country");
//            event.addReadOnly("prevActivity");
//            event.addReadOnly("well");
//            event.addReadOnly("customer");
//            event.addReadOnly("contract");
//            event.addReadOnly("contractType");
//            event.addReadOnly("serviceFacility");
//            event.addReadOnly("comments");
//        }
//    }
//}
