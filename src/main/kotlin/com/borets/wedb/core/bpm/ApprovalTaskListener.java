//package com.borets.wedb.core.bpm;
//
//import com.borets.wedb.entity.RequestWell;
//import com.borets.wedb.entity.User;
//import com.borets.wedb.entity.activities.Activity;
//import com.google.common.base.Strings;
//import com.haulmont.cuba.core.global.AppBeans;
//import com.haulmont.cuba.core.global.DataManager;
//import io.jmix.core.Metadata;
//import org.activiti.engine.delegate.DelegateTask;
//import org.activiti.engine.delegate.Expression;
//import org.activiti.engine.delegate.TaskListener;
//import org.activiti.engine.task.IdentityLink;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//
//import java.util.HashSet;
//import java.util.Set;
//import java.util.UUID;
//import java.util.function.Function;
//import java.util.stream.Collectors;
//
//public class ApprovalTaskListener implements TaskListener {
//
//    private static final Logger log = LoggerFactory.getLogger(ApprovalTaskListener.class);
//    private static final String TEMPLATE_PATH_ACTIVITY = "com/borets/wedb/templates/new_task_email_template.html";
//    private static final String TEMPLATE_PATH_WELL = "com/borets/wedb/templates/well_task_email_template.html";
//    private Expression emailBodyTemplate;
//
//    private DataManager dataManager = AppBeans.get(DataManager.class);
//    private Metadata metadata = AppBeans.get(Metadata.class);
//    private EmailProcessor emailProcessor = AppBeans.get(EmailProcessor.class);
//
//    @Override
//    public void notify(DelegateTask delegateTask) {
//        final String eventName = delegateTask.getEventName();
//        log.info("EventName: {}", eventName);
//        final Set<Object> userIds = new HashSet<>();
//        if ("create".equals(eventName)) {
//            delegateTask.getCandidates().stream()
//                    .map((Function<IdentityLink, Object>) IdentityLink::getUserId)
//                    .collect(Collectors.toCollection(() -> userIds));
//        } else {
//            if (delegateTask.getAssignee() != null)
//                userIds.add(delegateTask.getAssignee());
//        }
//
//        final Set<User> users = userIds.stream().map(id ->
//                        dataManager.load(User.class)
//                                .id(UUID.fromString(((String) id)))
//                                .one())
//                .collect(Collectors.toSet());
//        users.forEach(user -> {
//            if (!Strings.isNullOrEmpty(user.getEmail())) {
//                UUID entityId = (UUID) delegateTask.getVariable("entityId");
//                String entityClassName = delegateTask.getVariable("entityName", String.class);
//
//                String templatePath = null;
//                final Class entityClass = metadata.getClassNN(entityClassName).getJavaClass();
//                if (entityClass.getSuperclass().equals(RequestWell.class))
//                    templatePath = TEMPLATE_PATH_WELL;
//                else if (entityClass.getSuperclass().equals(Activity.class))
//                    templatePath = TEMPLATE_PATH_ACTIVITY;
//
//                if (templatePath != null) {
//                    String emailBodyTemplateValue = (String) emailBodyTemplate.getValue(delegateTask);
//                    emailProcessor.SendEmailByAddress(user.getEmail(), delegateTask.getName(), emailBodyTemplateValue, templatePath, entityId, entityClassName);
//                } else log.error("templatePath is not defined for the entity");
//            } else log.error("Email for user {} is not defined", user);
//        });
//    }
//}
