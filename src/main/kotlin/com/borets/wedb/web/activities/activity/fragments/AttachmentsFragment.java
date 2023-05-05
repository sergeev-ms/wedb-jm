package com.borets.wedb.web.activities.activity.fragments;

import com.haulmont.cuba.core.entity.FileDescriptor;
import com.haulmont.cuba.gui.components.Action;
import com.haulmont.cuba.gui.export.ExportDisplay;
import com.haulmont.cuba.gui.upload.FileUploadingAPI;
import io.jmix.core.FileStorageException;
import io.jmix.ui.Notifications;
import io.jmix.ui.component.FileMultiUploadField;
import io.jmix.ui.component.Table;
import io.jmix.ui.component.UploadField;
import io.jmix.ui.model.CollectionContainer;
import io.jmix.ui.model.DataContext;
import io.jmix.ui.screen.Install;
import io.jmix.ui.screen.ScreenFragment;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;
import javax.inject.Named;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@UiController("wedb_AttachmentsFragment")
@UiDescriptor("attachments-fragment.xml")
public class AttachmentsFragment extends ScreenFragment {

    @Inject
    private FileUploadingAPI fileUploadingAPI;
    @Inject
    private Notifications notifications;
    @Inject
    private ExportDisplay exportDisplay;
    @Inject
    private DataContext dataContext;

    @Inject
    private CollectionContainer<FileDescriptor> filesDc;
    @Inject
    private Table<FileDescriptor> filesTable;
    @Inject
    private FileMultiUploadField filesMultiUpload;
    @Named("filesTable.openFile")
    private Action filesTableOpenFile;

    private static HashMap<String, String> iconMap = new HashMap<>();

    static {
        iconMap.put("xls", "font-icon:FILE_EXCEL_O");
        iconMap.put("xlsx", "font-icon:FILE_EXCEL_O");
        iconMap.put("pdf", "font-icon:FILE_PDF_O");
        iconMap.put("doc", "font-icon:FILE_WORD_O");
        iconMap.put("docx", "font-icon:FILE_WORD_O");
        iconMap.put("jpg", "font-icon:FILE_PICTURE_O");
        iconMap.put("jpeg", "font-icon:FILE_PICTURE_O");
        iconMap.put("txt", "font-icon:FILE_TEXT_O");
        iconMap.put("zip", "font-icon:FILE_ARCHIVE_O");
        iconMap.put("rar", "font-icon:FILE_ARCHIVE_O");
        iconMap.put("7z", "font-icon:FILE_ARCHIVE_O");
        iconMap.put("ppt", "font-icon:FILE_POWERPOINT_O");
        iconMap.put("pptx", "font-icon:FILE_POWERPOINT_O");
        iconMap.put("msg", "font-icon:SEND_O");
    }

    @Subscribe("filesMultiUpload")
    private void onFilesMultiUploadQueueUploadComplete(FileMultiUploadField.QueueUploadCompleteEvent event) {
        for (Map.Entry<UUID, String> entry : filesMultiUpload.getUploadsMap().entrySet()) {
            UUID fileId = entry.getKey();
            String fileName = entry.getValue();
            FileDescriptor fd = fileUploadingAPI.getFileDescriptor(fileId, fileName);
            try {
                fileUploadingAPI.putFileIntoStorage(fileId, fd);
            } catch (FileStorageException e) {
                throw new RuntimeException("Error saving file to FileStorage", e);
            }
            fd = dataContext.merge(fd);
            filesDc.getMutableItems().add(fd);
        }
        final String description = String.join("\n", filesMultiUpload.getUploadsMap().values());
        notifications.create(Notifications.NotificationType.TRAY)
                .withCaption("Uploaded files:")
                .withDescription(description)
                .show();
        filesMultiUpload.clearUploads();
        filesTable.repaint();
    }

    @Subscribe("filesMultiUpload")
    private void onFilesMultiUploadFileUploadError(UploadField.FileUploadErrorEvent event) {
        notifications.create(Notifications.NotificationType.WARNING).withCaption("File upload error").show();
    }

    @Subscribe("filesTable.openFile")
    private void onFilesTableOpenFile(Action.ActionPerformedEvent event) {
        filesTable.getSelected().forEach(exportDisplay::show);
    }

    @Subscribe
    private void onAfterInit(AfterInitEvent event) {
        filesTable.setItemClickAction(filesTableOpenFile);
    }

    @Install(to = "filesTable", subject = "iconProvider")
    private String filesTableIconProvider(FileDescriptor fileDescriptor) {
        final String icon = iconMap.get(fileDescriptor.getExtension().toLowerCase());
        return icon != null ? icon : "font-icon:FILE";
    }
}