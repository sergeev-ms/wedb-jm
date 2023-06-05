package com.borets.wedb.beans;

import com.haulmont.cuba.core.app.CubaFileStorage;
import com.haulmont.cuba.core.entity.FileDescriptor;
import com.haulmont.cuba.core.global.DataManager;
import com.haulmont.cuba.core.global.FileStorageException;
import com.haulmont.cuba.gui.export.ByteArrayDataProvider;
import com.haulmont.cuba.gui.export.ExportDisplay;
import com.haulmont.cuba.gui.export.ExportFormat;
import io.jmix.core.Messages;
import io.jmix.ui.Notifications;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.slf4j.Logger;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.inject.Inject;
import java.util.UUID;


@Component(UserManualExport.NAME)
public class UserManualExport {
    public static final String NAME = "wedb_UserManualExport";
    @Inject
    private ExportDisplay exportDisplay;
    @Inject
    private Messages messages;
    @Inject
    private DataManager dataManager;
    @Inject
    private Logger log;
    @Autowired
    private ObjectProvider<Notifications> notificationsProvider;
    @Autowired
    private CubaFileStorage fileStorage;

    @Value("${wedb.manual.ntManualFileDescriptorId}")
    private UUID ntFileId;

    @Value("${wedb.manual.boretsKpiFileDescriptorId}")
    private UUID kpiFileId;


    public void ntUserManual() {
        show(ntFileId, "BoretsFields_NT_UserManual.pdf");
    }

    public void boretsKpiManual() {
        show(kpiFileId, "Borets_KPI.pdf");
    }

    private void show(UUID fileDescriptorId, String resourceName) {
        final Notifications notifications = notificationsProvider.getIfAvailable();

        if (fileDescriptorId == null) {
            notifications.create(Notifications.NotificationType.WARNING)
                    .withCaption(messages.getMessage("com.borets.wedb.screen/wedb_UserManualExport.notification.descriptorIsNull"))
                    .show();
            return;
        }

        dataManager.load(FileDescriptor.class)
                .id(fileDescriptorId)
                .optional()
                .ifPresent(fileDescriptor -> {
                    try {
                        byte[] bytes = fileStorage.loadFile(fileDescriptor);
                        exportDisplay.show(new ByteArrayDataProvider(bytes), resourceName, ExportFormat.PDF);
                    } catch (FileStorageException e) {
                        log.debug(ExceptionUtils.getStackTrace(e));
                        notifications.create(Notifications.NotificationType.ERROR)
                                .withCaption(messages.getMessage("com.borets.wedb.screen/wedb_UserManualExport.notification.fileNotExists"))
                                .show();
                    }
                });
    }
}