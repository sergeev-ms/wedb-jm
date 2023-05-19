//package com.borets.wedb.security;
//
//import com.borets.wedb.entity.enums.UnitStatus;
//import com.borets.wedb.entity.units.Unit;
//import com.borets.wedb.helper.AccessHelper;
//import com.haulmont.cuba.core.app.SetupAttributeAccessHandler;
//import com.haulmont.cuba.core.app.events.SetupAttributeAccessEvent;
//import com.haulmont.cuba.core.global.UserSessionSource;
//import org.springframework.stereotype.Component;
//
//import javax.inject.Inject;
//
//
//@Component("wedb_UnitAttributeAccessHandler")
//public class UnitAttributeAccessHandler implements SetupAttributeAccessHandler<Unit> {
//    @Inject
//    private UserSessionSource userSessionSource;
//
//    @Override
//    public boolean supports(Class clazz) {
//        return Unit.class.isAssignableFrom(clazz);
//    }
//
//    @Override
//    public void setupAccess(SetupAttributeAccessEvent<Unit> event) {
//        if (AccessHelper.isUserAdmin(userSessionSource))
//            return;
//
//        event.addReadOnly("status");
//
//        final Unit entity = event.getEntity();
//        if (UnitStatus.READY.equals(entity.getStatus()))
//            return;
//
//        event.addReadOnly("serialNumber")
//                .addReadOnly("partNumber")
//                .addReadOnly("partDescription")
//                .addReadOnly("own")
//                .addReadOnly("manufacturer")
//                .addReadOnly("unitType")
//                .addReadOnly("systemType")
//                .addReadOnly("cableLength")
//                .addReadOnly("cableNumOfSplices")
//                .addReadOnly("panelType")
//                .addReadOnly("unitCondition")
//                .addReadOnly("unitSize")
//                .addReadOnly("materialSpec")
//                .addReadOnly("rotation")
//                .addReadOnly("shaftMaterial")
//                .addReadOnly("cableType")
//                .addReadOnly("armorType")
//                .addReadOnly("conductorType")
//                .addReadOnly("insulationType")
//                .addReadOnly("voltage")
//                .addReadOnly("power")
//                .addReadOnly("enclosureDesign")
//                .addReadOnly("flowrate")
//                .addReadOnly("rubberType")
//                .addReadOnly("bearingsScheme")
//                .addReadOnly("length")
//                .addReadOnly("mleType")
//                .addReadOnly("sectionType")
//                .addReadOnly("tempResistance")
//                .addReadOnly("unitCurrent")
//                .addReadOnly("motorType")
//                .addReadOnly("capability")
//                .addReadOnly("configuration")
//                .addReadOnly("assemblyType")
//                .addReadOnly("stageMaterial")
//                .addReadOnly("stageCount")
//                .addReadOnly("series");
//    }
//}
