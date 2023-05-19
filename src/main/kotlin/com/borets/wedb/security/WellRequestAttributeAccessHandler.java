//package com.borets.wedb.security;
//
//import com.borets.wedb.entity.RequestWell;
//import com.borets.wedb.entity.enums.WellRequestStatus;
//import com.borets.wedb.helper.AccessHelper;
//import com.haulmont.cuba.core.app.SetupAttributeAccessHandler;
//import com.haulmont.cuba.core.app.events.SetupAttributeAccessEvent;
//import com.haulmont.cuba.core.global.UserSessionSource;
//import org.springframework.stereotype.Component;
//
//import javax.inject.Inject;
//import java.util.Arrays;
//import java.util.Set;
//
//
//@Component("wedb_WellRequestAttributeAccessHandler")
//public class WellRequestAttributeAccessHandler implements SetupAttributeAccessHandler<RequestWell> {
//    @Inject
//    private UserSessionSource userSessionSource;
//
//    @Override
//    public boolean supports(Class clazz) {
//        return RequestWell.class.isAssignableFrom(clazz);
//    }
//
//    @Override
//    public void setupAccess(SetupAttributeAccessEvent<RequestWell> event) {
//        if (AccessHelper.isUserAdmin(userSessionSource))
//            return;
//        final RequestWell entity = event.getEntity();
//        final WellRequestStatus state = entity.getRequestStatus();
//        final boolean isAeApproval = WellRequestStatus.UNDER_AE_APPROVAL.equals(state);
//        final boolean isEditing = WellRequestStatus.EDITING.equals(state);
//        final boolean isAeRole = AccessHelper.isUserHasRole(userSessionSource, "ProcRole_AE");
//        if (isAeApproval) {
//            event.addRequired("targetRunLife");
//            final Set<String> requiredAttributes = event.getRequiredAttributes();
//            if (requiredAttributes != null) {
//                requiredAttributes.addAll(Arrays.asList("geologyFluid.watercut", "geologyFluid.oilGravity", "geologyFluid.corrosion", "geologyFluid.parafines", "geologyFluid.temperature",
//                        "geologyFluid.gasContent", "geologyFluid.scale", "geologyFluid.viscosity", "geologyFluid.solids", "geologyFluid.depthGroup", "geologyFluid.topPerfs", "geologyFluid.tvd",
//                        "geologyFluid.geometry", "geologyFluid.tubeSize", "geologyFluid.casingWeight", "geologyFluid.casingSize", "geologyFluid.applicationType", "geologyFluid.wellClass",
//                        "geologyFluid.basin", "geologyFluid.area", "geologyFluid.district", "geologyFluid.depth"));
//            }
//        }
//
//        if (!isEditing && !isAeRole) {
//            event.addReadOnly("wellToEdit");
//            final Set<String> roAttributes = event.getReadonlyAttributes();
//            if (roAttributes != null) {
//                roAttributes.addAll(Arrays.asList("wellID", "country", "area", "serviceFacility", "district", "customer", "contract", "contractType", "basin", "oilfield",
//                        "reservoir", "pad", "wellName", "wellCoordinateLatitude", "wellCoordinateLongitude", "geologyFluid.watercut", "geologyFluid.wellClass", "geologyFluid"));
//            }
//        }
//    }
//}
