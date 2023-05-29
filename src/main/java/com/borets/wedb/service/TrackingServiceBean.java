package com.borets.wedb.service;

import com.borets.wedb.entity.Tracking;
import com.borets.wedb.entity.User;
import com.google.common.base.Strings;
import com.haulmont.cuba.core.Persistence;
import io.jmix.core.TimeSource;
import io.jmix.email.EmailInfo;
import io.jmix.email.Emailer;
import io.jmix.emailtemplates.EmailTemplates;
import io.jmix.emailtemplates.exception.ReportParameterTypeChangedException;
import io.jmix.emailtemplates.exception.TemplateNotFoundException;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.inject.Inject;
import java.util.List;

@Service(TrackingService.NAME)
public class TrackingServiceBean implements TrackingService {
    @Inject
    private Persistence persistence;
    @Inject
    private TimeSource timeSource;
    @Inject
    private Logger log;
    @Inject
    private EmailTemplates emailTemplates;
    @Inject
    private Emailer emailer;

    @Value("${jmix.email.from-address:wedb@borets.ru}")
    private String emailFromAddress;

    @Value("${wedb.emailTemplates.templates.trackingExpiredTemplateCode:trackerExpiredTemplate}")
    private String trackingExpiredTemplateCode;

    @Override
    public void sendNotificationOnEndDate() {
        persistence.runInTransaction(em -> {
            final List<Tracking> trackingList = em.createQuery("select e from wedb_Tracking e where e.isNotified <> true and e.dateEnd < :today", Tracking.class)
                    .setParameter("today", timeSource.currentTimestamp())
                    .getResultList();
            log.info("Was found {} expired Trackings", trackingList.size());

            trackingList.forEach(this::sendNotification);

        });
    }

    private void sendNotification(Tracking tracking) {
        final EmailInfo emailInfo;
        try {
            emailInfo = emailTemplates.buildFromTemplate(trackingExpiredTemplateCode)
                    .setFrom(emailFromAddress)
                    .setBodyParameter("tracking", tracking)
                    .generateEmail();
        } catch (TemplateNotFoundException | ReportParameterTypeChangedException e) {
            log.error("Template building (template code: {}) was failed: ", ExceptionUtils.getStackTrace(e));
            return;
        }

        tracking.getRole().getUsers().stream()
                .map(User::getEmail)
                .filter(email -> !Strings.isNullOrEmpty(email))
                .forEach(email -> {
                    emailInfo.setAddresses(email);
                    log.info("Sending email async to {}", email);
                    emailer.sendEmailAsync(emailInfo);
                });

    }

}