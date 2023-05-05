package com.borets.wedb.service;

import com.borets.wedb.config.EmailTemplateConfig;
import com.borets.wedb.entity.Tracking;
import com.borets.wedb.entity.User;
import com.google.common.base.Strings;
import com.haulmont.addon.emailtemplates.core.EmailTemplatesAPI;
import com.haulmont.addon.emailtemplates.exceptions.ReportParameterTypeChangedException;
import com.haulmont.addon.emailtemplates.exceptions.TemplateNotFoundException;
import com.haulmont.addon.emailtemplates.service.EmailTemplatesService;
import com.haulmont.cuba.core.Persistence;
import com.haulmont.cuba.core.app.EmailerConfig;
import io.jmix.core.TimeSource;
import io.jmix.email.EmailInfo;
import io.jmix.email.Emailer;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.slf4j.Logger;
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
    private EmailTemplateConfig emailTemplateConfig;
    @Inject
    private EmailTemplatesService emailTemplatesService;
    @Inject
    private EmailTemplatesAPI emailTemplatesAPI;
    @Inject
    private EmailerConfig emailerConfig;
    @Inject
    private Emailer emailerAPI;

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
        final String templateCode = emailTemplateConfig.getTrackingExpiredTemplateCode();

        final EmailInfo emailInfo;
        try {
            emailInfo = emailTemplatesAPI.buildFromTemplate(templateCode)
                    .setFrom(emailerConfig.getFromAddress())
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
                    emailerAPI.sendEmailAsync(emailInfo);
                });

    }

}