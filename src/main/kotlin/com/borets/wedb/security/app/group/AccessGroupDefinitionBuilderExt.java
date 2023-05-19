//package com.borets.wedb.security.app.group;
//
//import com.haulmont.cuba.security.app.group.AccessGroupDefinitionBuilder;
//
//import java.io.Serializable;
//import java.util.HashMap;
//
//public class AccessGroupDefinitionBuilderExt extends AccessGroupDefinitionBuilder {
//    @Override
//    public AccessGroupDefinitionBuilder withSessionAttribute(String key, Serializable value) {
//        if (sessionAttributes == null) {
//            sessionAttributes = new HashMap<>();
//        }
//        sessionAttributes.putIfAbsent(key, value);
//        return this;
//    }
//}
