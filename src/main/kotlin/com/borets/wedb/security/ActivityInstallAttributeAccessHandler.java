//package com.borets.wedb.security;
//
//import com.borets.wedb.entity.CountryExt;
//import com.borets.wedb.entity.activities.ActivityInstall;
//import com.borets.wedb.entity.enums.ActivityStatus;
//import com.borets.wedb.helper.AccessHelper;
//import com.haulmont.cuba.core.app.SetupAttributeAccessHandler;
//import com.haulmont.cuba.core.app.events.SetupAttributeAccessEvent;
//import com.haulmont.cuba.core.global.PersistenceHelper;
//import com.haulmont.cuba.core.global.UserSessionSource;
//import org.springframework.stereotype.Component;
//
//import javax.inject.Inject;
//
//
//@Component("wedb_ActivityInstallAttributeAccessHandler")
//public class ActivityInstallAttributeAccessHandler implements SetupAttributeAccessHandler<ActivityInstall> {
//    @Inject
//    private UserSessionSource userSessionSource;
//
//    @Override
//    public boolean supports(Class clazz) {
//        return ActivityInstall.class.isAssignableFrom(clazz);
//    }
//
//    @Override
//    public void setupAccess(SetupAttributeAccessEvent<ActivityInstall> event) {
//        final ActivityInstall activity = event.getEntity();
//        final ActivityStatus state = activity.getState();
//        if (state == ActivityStatus.UNDER_AE_APPROVAL) {
//            event.addRequired("targetRunLife");
//            event.addRequired("geologyFluid.energySource");
//            event.addRequired("appEngineer");
//        }
//
//        //заплатка
//        if (PersistenceHelper.isLoaded(activity, "country")) {
//            final CountryExt country = activity.getCountry();
//            if (country != null) {
//                if ("USA".equals(country.getCode()))
//                    event.addHidden("npt");
//                if ("OMN".equals(country.getCode()))
//                    event.addRequired("contract");
//            }
//        }
//        if (AccessHelper.isUserAdmin(userSessionSource))
//            return;
//
//        final boolean isApproved = ActivityStatus.APPROVED.equals(state);
//        if (isApproved) {
//            //well related attrs
//            event.addReadOnly("geologyFluid");
//
//            //installation details
//            event.addReadOnly("systemType");
//            event.addReadOnly("completion");
//            event.addReadOnly("targetRunLife");
//            event.addReadOnly("settingDepth");
//            event.addReadOnly("deviationSettingDepth");
//            event.addReadOnly("appEngineer");
//            event.addReadOnly("spoolerTechnician");
//            event.addReadOnly("fsTechnician");
//            event.addReadOnly("npt");
//            event.addReadOnly("installType");
//        }
//    }
//}
