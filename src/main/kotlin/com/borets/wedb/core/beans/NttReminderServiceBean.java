package com.borets.wedb.core.beans;

import com.borets.wedb.entity.User;
import com.borets.wedb.entity.newtech.NTTResponsible;
import com.haulmont.addon.emailtemplates.core.EmailTemplatesAPI;
import com.haulmont.addon.emailtemplates.exceptions.ReportParameterTypeChangedException;
import com.haulmont.addon.emailtemplates.exceptions.TemplateNotFoundException;
import com.haulmont.cuba.core.global.DataManager;
import com.haulmont.cuba.core.global.View;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;

import javax.inject.Inject;

@Service(NttReminderService.NAME)
public class NttReminderServiceBean implements NttReminderService {
    @Inject
    private DataManager dataManager;
    @Inject
    private EmailTemplatesAPI emailTemplatesAPI;
    @Inject
    private Logger log;

    @Override
    public void sendEmails(String templateCode) {
        dataManager.load(NTTResponsible.class)
                .view(viewBuilder -> viewBuilder.add("user", View.LOCAL))
                .list()
                .stream()
                .map(NTTResponsible::getUser)
                .distinct()
                .forEach(user -> sendEmail(user, templateCode));
    }

    private void sendEmail(User user, String templateCode) {
        final String email = user.getEmail();
        if (StringUtils.isNotEmpty(email)) {
            try {
                emailTemplatesAPI.buildFromTemplate(templateCode)
                        .setBodyParameter("username", user.getName())
                        .setTo(user.getEmail())
                        .sendEmailAsync();
            } catch (TemplateNotFoundException e) {
                log.error("Template was not found");
                log.debug(ExceptionUtils.getStackTrace(e));
            } catch (ReportParameterTypeChangedException e) {
                log.debug(ExceptionUtils.getStackTrace(e));
            }
        } else {
            log.warn("The email of user {} is empty", user.getLogin());
        }
    }
}