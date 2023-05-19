//package com.borets.wedb.beans;
//
//import com.borets.wedb.entity.User;
//import com.borets.wedb.service.BpmHelperService;
//import com.haulmont.bpm.entity.ProcActor;
//import com.haulmont.bpm.entity.ProcInstance;
//import com.haulmont.bpm.entity.ProcRole;
//import com.haulmont.bpm.gui.action.StartProcessAction;
//import com.haulmont.bpm.gui.procactions.ProcActionsFrame;
//import com.haulmont.bpm.service.BpmEntitiesService;
//import com.haulmont.bpm.service.ProcessRuntimeService;
//import com.haulmont.cuba.core.global.AppBeans;
//import com.haulmont.cuba.core.global.UserSessionSource;
//import com.haulmont.cuba.core.global.View;
//import com.haulmont.cuba.gui.components.AbstractEditor;
//import com.haulmont.cuba.gui.xml.layout.ComponentsFactory;
//import io.jmix.core.Metadata;
//import io.jmix.ui.action.BaseAction;
//import io.jmix.ui.component.Button;
//import io.jmix.ui.component.Frame;
//import io.jmix.ui.icon.JmixIcon;
//import org.springframework.stereotype.Component;
//
//import javax.inject.Inject;
//import java.util.HashMap;
//import java.util.Map;
//
//import static com.haulmont.cuba.gui.components.Window.COMMIT_ACTION_ID;
//
//@Component(BpmScreenHelper.NAME)
//public class BpmScreenHelper {
//    public static final String NAME = "wedb_BpmScreenHelper_New";
//    @Inject
//    private UserSessionSource userSessionSource;
//    @Inject
//    private BpmEntitiesService bpmEntitiesService;
//    @Inject
//    private ProcessRuntimeService processRuntimeService;
//
//    private static final Map<String, String> COUNTRY_STRING_MAP = Map.of(
//            "COL", "procRole_Approver_Colombia",
//            "USA", "procRole_Approver_USA",
//            "OMN", "procRole_Approver_Oman",
//            "KWT", "procRole_Approver_KWT");
//
//
//    public void initProcActionsFrame(ProcActionsFrame procActionsFrame, AbstractEditor<?> editor, String processCode) {
//        procActionsFrame.initializer()
//                .standard()
//                .setAfterCompleteTaskListener(() -> {
//                    editor.showNotification("Task completed", Frame.NotificationType.TRAY);
//                    editor.close(COMMIT_ACTION_ID);
//                })
//                .setButtonWidth("150")
//                .init(processCode, editor.getItem());
//
//        final StartProcessAction startProcessAction = procActionsFrame.getStartProcessAction();
//        if (startProcessAction != null)
//            startProcessAction.setVisible(false);
//
//        ProcInstance procInstance = procActionsFrame.getProcInstance();
//        if (!procInstance.getActive()) {
//            ComponentsFactory componentsFactory = AppBeans.get(ComponentsFactory.class);
//            final Button startButton = componentsFactory.createComponent(Button.class);
//            startButton.setCaption("Start Process");
//            startButton.setWidth("150");
//            startButton.setIconFromSet(JmixIcon.PLAY);
//            startButton.setAction(new BaseAction("startProcess") {
//                @Override
//                public void actionPerform(com.haulmont.cuba.gui.components.Component component) {
//                    super.actionPerform(component);
//                    runProcess(editor, processCode);
//                }
//            });
//            procActionsFrame.addActionButton(startButton);
//        }
//    }
//
//    private void runProcess(AbstractEditor<?> editor, String processCode) {
//        if (editor.commit()) {
//            BpmEntitiesService.ProcInstanceDetails procInstanceDetails = new BpmEntitiesService.ProcInstanceDetails(processCode)
//                    .setEntity(editor.getItem())
//                    .addProcActor(BpmHelperService.INITIATOR, userSessionSource.getUserSession().getUser());
//            ProcInstance procInstance = bpmEntitiesService.createProcInstance(procInstanceDetails);
//            processRuntimeService.startProcess(procInstance, "Process started programmatically", new HashMap<>());
//            editor.showNotification("Process Started", Frame.NotificationType.TRAY);
//            editor.close(COMMIT_ACTION_ID);
//        }
//    }
//
//    public ProcActor createProcActor(String procRoleCode, String procCode, ProcInstance procInstance, User user) {
//        final Metadata metadata = AppBeans.get(Metadata.class);
//        ProcActor procActor = metadata.create(ProcActor.class);
//        procActor.setUser(user);
//        ProcRole initiatorProcRole = bpmEntitiesService.findProcRole(procCode, procRoleCode, View.MINIMAL);
//        procActor.setProcRole(initiatorProcRole);
//        procActor.setProcInstance(procInstance);
//        return procActor;
//    }
//
//    public static String getRoleCode(String countryCode) {
//        return COUNTRY_STRING_MAP.getOrDefault(countryCode, "procRole_Approver");
//    }
//}
