//package com.borets.wedb.core.bpm;
//
//import com.borets.wedb.entity.RequestWell;
//import com.borets.wedb.entity.activities.Activity;
//import com.haulmont.cuba.core.global.*;
//import io.jmix.core.Entity;
//import io.jmix.core.Metadata;
//import io.jmix.email.EmailInfo;
//import io.jmix.email.EmailInfoBuilder;
//import io.jmix.email.Emailer;
//import org.slf4j.Logger;
//import org.springframework.stereotype.Component;
//
//import javax.inject.Inject;
//import java.io.Serializable;
//import java.util.HashMap;
//import java.util.UUID;
//
//@Component("wedb_EmailProcessor")
//public class EmailSender implements EmailProcessor {
//    @Inject
//    private DataManager dataManager;
//    @Inject
//    private Metadata metadata;
//    @Inject
//    private GlobalConfig globalConfig;
//    @Inject
//    private Logger log;
//    @Inject
//    private Emailer emailerAPI;
//
//    @Override
//    public void SendEmailByAddress(String address, String subject, String body, String templatePath, UUID entityId, String entityClassName) {
//
//        //TODO Переделать по-человечески
//        Class entityClass = metadata.getClassNN(entityClassName).getJavaClass();
//        Entity entity = null;
//        if (entityClass.getSuperclass().equals(RequestWell.class)) {
//            entity = dataManager.load(RequestWell.class)
//                    .id(entityId)
//                    .view("wellRequest-lookups")
//                    .one();
//        } else if (entityClass.getSuperclass().equals(Activity.class) || entityClass.equals(Activity.class)) {
//            entity = dataManager.load(Activity.class)
//                    .id(entityId)
//                    .view("activity-browse-view")
//                    .one();
//        }
//
//        HashMap<String, Serializable> substitutions = new HashMap<>();
//        if (entity != null) {
//            substitutions.put("webappurl", globalConfig.getWebAppUrl());
//            substitutions.put("entityclass", entity.getMetaClass().toString());
//            substitutions.put("entity", entity);
//            substitutions.put("body", body);
//
//            final EmailInfo emailInfo = EmailInfoBuilder.create()
//                    .setAddresses(address)
//                    .setCaption(subject)
//                    .setTemplatePath(templatePath)
//                    .setTemplateParameters(substitutions)
//                    .build();
//            emailerAPI.sendEmailAsync(emailInfo);
//        } else log.error("Email sending error: Not known entity");
//    }
//}
