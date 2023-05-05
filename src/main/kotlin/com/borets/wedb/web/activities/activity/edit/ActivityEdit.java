package com.borets.wedb.web.activities.activity.edit;

import com.borets.wedb.beans.BpmScreenHelper;
import com.borets.wedb.entity.*;
import com.borets.wedb.entity.User;
import com.borets.wedb.entity.activities.Activity;
import com.borets.wedb.entity.activities.ActivityInstall;
import com.borets.wedb.entity.activities.representative.ClientRepresentative;
import com.borets.wedb.entity.enums.ActivityStatus;
import com.borets.wedb.entity.enums.ActivityType;
import com.borets.wedb.screenoptions.ActivityBrowseOptions;
import com.borets.wedb.service.BpmHelperService;
import com.borets.wedb.web.activities.activity.ActivityBrowse;
import com.borets.wedb.web.activities.activity.crew.CrewSelectorScreen;
import com.borets.wedb.web.activities.activity.edit.representative.RepresentativeSelectorScreen;
import com.borets.wedb.web.contract.ContractBrowse;
import com.borets.wedb.web.customer.CustomerBrowse;
import com.borets.wedb.web.servicefacility.ServiceFacilityBrowse;
import com.borets.wedb.web.wells.well.WellBrowse;
import com.haulmont.bpm.entity.ProcActor;
import com.haulmont.bpm.entity.ProcInstance;
import com.haulmont.bpm.gui.procactionsfragment.ProcActionsFragment;
import com.haulmont.cuba.core.global.Configuration;
import com.haulmont.cuba.core.global.DataManager;
import com.haulmont.cuba.core.global.View;
import com.haulmont.cuba.gui.components.*;
import com.haulmont.cuba.gui.util.OperationResult;
import com.haulmont.cuba.security.global.UserSession;
import com.haulmont.reports.gui.actions.EditorPrintFormAction;
import io.jmix.core.MetadataTools;
import io.jmix.ui.Notifications;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.action.BaseAction;
import io.jmix.ui.component.Button;
import io.jmix.ui.component.Component;
import io.jmix.ui.component.HasValue;
import io.jmix.ui.component.Label;
import io.jmix.ui.model.CollectionContainer;
import io.jmix.ui.model.CollectionLoader;
import io.jmix.ui.model.DataContext;
import io.jmix.ui.model.InstanceLoader;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.Install;
import io.jmix.ui.screen.MapScreenOptions;
import io.jmix.ui.screen.MessageBundle;
import io.jmix.ui.screen.OpenMode;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.StandardOutcome;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;
import java.util.*;
import java.util.stream.Collectors;

@UiDescriptor("activity-edit.xml")
@EditedEntityContainer("activityDc")
public abstract class ActivityEdit<T extends Activity> extends StandardEditor<T> {
    private static final String PROCESS_CODE = "activityApprovalHistoricalData";

    @Inject
    protected ScreenBuilders screenBuilders;
    @Inject
    protected MessageBundle messageBundle;
    @Inject
    protected DataContext dataContext;
    @Inject
    protected BpmScreenHelper bpmScreenHelper;
    @Inject
    protected Notifications notifications;
    @Inject
    protected BpmHelperService bpmHelperService;
    @Inject
    protected UserSession userSession;
    @Inject
    protected MetadataTools metadataTools;
    @Inject
    protected DataManager dataManager;
    @Inject
    protected Configuration configuration;

    @Inject
    protected InstanceLoader<Activity> activityDl;
    @Inject
    protected CollectionLoader<Well> wellDl;

    @SuppressWarnings("ScreenControllerInjects")
    @Inject
    protected ProcActionsFragment procActionsFragment;
    @Inject
    protected Label<String> windowCaption;
    @Inject
    protected LookupPickerField<Well> wellField;
    @Inject
    protected PickerField<Activity> prevActivityField;
    @Inject
    protected PickerField<Customer> customerField;
    @Inject
    protected PickerField<Contract> contractField;
    @Inject
    protected PickerField<ServiceFacility> serviceFacilityField;
    @Inject
    protected Button clientRepresentativesBtn;

    @Subscribe
    protected void onAfterInit(AfterInitEvent event) {
        prevActivityField.setVisible(isPreviousActivityVisible());
    }

    @Subscribe
    public void onBeforeShow(BeforeShowEvent event) {
        activityDl.load();
    }


    @Subscribe
    protected void onAfterShow(AfterShowEvent event) {
        windowCaption.setValue(metadataTools.getInstanceName(getEditedEntity()));
    }

    @Subscribe("countryField")
    protected void onCountryFieldValueChange(HasValue.ValueChangeEvent<CountryExt> event) {
        if (event.getValue() != null) {
            wellDl.setParameter("country", event.getValue());
            wellDl.load();

            initProcActionFrame();
        }
    }

    @Install(to = "countryField", subject = "optionIconProvider")
    private String countryFieldOptionIconProvider(CountryExt country) {
        String iconPath = null;
        if (country != null) {
            iconPath = country.getPicture();
        }
        return iconPath;
    }

    @Subscribe("wellField.lookup")
    protected void onCountryFieldLookup(Action.ActionPerformedEvent event) {
        if (getEditedEntity() instanceof ActivityInstall) return;
        WellBrowse wellBrowse = screenBuilders.lookup(wellField)
                .withScreenClass(WellBrowse.class)
                .build();
        wellBrowse.setCountry(getEditedEntity().getCountry());
        wellBrowse.show();
    }

    @Subscribe("prevActivityField.lookup")
    private void onPrevActivityFieldLookup(Action.ActionPerformedEvent event) {
        final List<Activity> activities = dataManager.load(Activity.class)
                .query("select e from wedb$Activity e where e.well = :well and " +
                        "e.typeAct in :types order by e.dateAct DESC, e.createTs DESC")
                .parameter("well", getEditedEntity().getWell())
                .parameter("types", getLookupTypeSet())
                .view(viewBuilder -> viewBuilder
                        .addAll("serviceFacility", "customer", "country", "well", "author", "contractType", "contract")
                        .add("system", systemVb -> systemVb
                                .add("systemUnits", systemUnitsVb -> systemUnitsVb
                                        .add("unit", unitVb -> unitVb
                                                .add("partNumber")
                                                .add("additionalType", View.MINIMAL)
                                        )
                                )
                                .add("completionTools", completionToolsVb ->
                                        completionToolsVb.addAll("type", "manufacturer", "info"))
                        )
                )
                .list();
        screenBuilders.lookup(prevActivityField)
                .withScreenClass(ActivityBrowse.class)
                .withOptions(new ActivityBrowseOptions().withLoadDelegate(lc -> activities))
                //вариант (1.b)
                .withSelectHandler(activityCollection -> {
                    activityCollection.stream().findFirst().ifPresent(prevActivity -> {
                        prevActivityField.setValue(prevActivity);
                        fillFromPrevActivity(prevActivity);
                    });
                })
                .show();
    }

    @Subscribe("customerField.lookup")
    private void onCustomerFieldLookup(Action.ActionPerformedEvent event) {
        final CustomerBrowse customerBrowse = screenBuilders.lookup(customerField)
                .withScreenClass(CustomerBrowse.class)
                .build();

        customerBrowse.setCountry(getEditedEntity().getCountry());
        customerBrowse.show();
    }

    @Subscribe("contractField.lookup")
    private void onContractFieldLookup(Action.ActionPerformedEvent event) {
        final ContractBrowse contractBrowse = screenBuilders.lookup(contractField)
                .withScreenClass(ContractBrowse.class)
                .build();

        contractBrowse.setCustomer(getEditedEntity().getCustomer());
        contractBrowse.show();
    }

    @Subscribe("serviceFacilityField.lookup")
    private void onServiceFacilityLookup(Action.ActionPerformedEvent event) {
        final ServiceFacilityBrowse contractBrowse = screenBuilders.lookup(serviceFacilityField)
                .withScreenClass(ServiceFacilityBrowse.class)
                .build();

        contractBrowse.setCountry(getEditedEntity().getCountry());
        contractBrowse.show();
    }

    protected void initAddCrewMemberBtn(Button addCrewMemberBtn) {
        //Init action
        addCrewMemberBtn.setAction(new BaseAction("addCrewMemberAction")
                .withHandler(actionPerformedEvent ->
                        screenBuilders.screen(this)
                                .withScreenClass(CrewSelectorScreen.class)
                                .withOptions(new MapScreenOptions(Map.of("activity", getEditedEntity())))
                                .withOpenMode(OpenMode.DIALOG)
                                .show()
                ));

        //Init caption
        final boolean containerExists = getScreenData().getContainerIds().stream().anyMatch("crewDc"::equals);
        if (containerExists) {
            final CollectionContainer<Employee> crewDc = getScreenData().getContainer("crewDc");
            crewDc.addCollectionChangeListener(e -> {
                final int size = e.getSource().getItems().size();
                final String caption = String.format(messageBundle.getMessage("addCrewMemberBtn.caption"), "(" + size + ")");
                addCrewMemberBtn.setCaption(caption);
                final String description = crewDc.getItems().stream()
                        .map(Employee::getName)
                        .collect(Collectors.joining("\n"));
                addCrewMemberBtn.setDescription(description);
            });
        }
    }

    protected void initAddRepresentativeCaption() {
        final boolean containerExists = getScreenData().getContainerIds().stream().anyMatch("clientRepresentativesDc"::equals);
        if (containerExists) {
            final CollectionContainer<ClientRepresentative> representativeDc = getScreenData().getContainer("clientRepresentativesDc");
            representativeDc.addCollectionChangeListener(e -> {
                final int size = e.getSource().getItems().size();
                final String caption = String.format(messageBundle.getMessage("addRepresentativeMemberBtn.caption"), "(" + size + ")");
                clientRepresentativesBtn.setCaption(caption);
                final String description = representativeDc.getItems().stream()
                        .map(representative -> representative.getName() + " " +
                                (representative.getPhone() == null ? "" : representative.getPhone()))
                        .collect(Collectors.joining("\n"));
                clientRepresentativesBtn.setDescription(description);
            });
        }
    }

    protected void initAddRepresentativeBtn() {
        if (clientRepresentativesBtn != null) {
            clientRepresentativesBtn.setAction(new BaseAction("addRepresentative")
                    .withHandler(actionPerformedEvent -> {
                        screenBuilders.editor(Activity.class, this)
                                .editEntity(getEditedEntity())
                                .withParentDataContext(dataContext)
                                .withScreenClass(RepresentativeSelectorScreen.class)
                                .withOpenMode(OpenMode.DIALOG)
                                .withOptions(new MapScreenOptions(Map.of("activity", getEditedEntity())))
                                .show();
                    }));
        }
    }

    protected void initPrintReportBtn() {
        final Component printActivityBtn = getWindow().getComponent("printActivityBtn");
        if (printActivityBtn instanceof Button) {
            ((Button) printActivityBtn).setAction(new EditorPrintFormAction(this, null));
        }
    }

    protected void initProcActionFrame() {
        final boolean isApproved = ActivityStatus.APPROVED.equals(getEditedEntity().getState());
        procActionsFragment.initializer()
                .standard()
                .setButtonWidth("150")
                .setStartProcessEnabled(!isApproved)
                .setAfterCompleteTaskListener(() -> {
                    notifications.create(Notifications.NotificationType.TRAY).withCaption("Task Completed");
                    this.close(StandardOutcome.COMMIT);
                })
                .setBeforeStartProcessPredicate(() -> {
                    if (commitChanges().equals(OperationResult.success())) {
                        final ProcInstance procInstance = procActionsFragment.getProcInstance();
                        final List<ProcActor> roleList = new ArrayList<>();
                        final ProcActor initiator = bpmScreenHelper.createProcActor(BpmHelperService.INITIATOR, PROCESS_CODE, procInstance, userSession.getUser());
                        roleList.add(initiator);
                        final String roleCode = BpmScreenHelper.getRoleCode(getEditedEntity().getCountry().getCode());
                        final List<User> approvers = bpmHelperService.getUsersByRoleName(roleCode);
                        approvers.forEach(user -> {
                            final ProcActor procActor = bpmScreenHelper.createProcActor("procRole_Approver", PROCESS_CODE, procInstance, user);
                            roleList.add(procActor);
                        });
                        procInstance.setProcActors(new HashSet<>(roleList));
                        return true;
                    } else return false;
                })
                .setAfterStartProcessListener(() -> {
                    notifications.create(Notifications.NotificationType.TRAY).withCaption("Process started").show();
                    this.close(StandardOutcome.COMMIT);
                })
                .init(PROCESS_CODE, getEditedEntity());
    }

    protected abstract Set<ActivityType> getLookupTypeSet();

    protected boolean isPreviousActivityVisible() {
        return true;
    }

    private void fillFromPrevActivity(Activity prevActivity) {
        getEditedEntity().setSystem(prevActivity.getSystem());
        getEditedEntity().setCustomer(prevActivity.getCustomer());
        getEditedEntity().setContractType(prevActivity.getContractType());
        getEditedEntity().setContract(prevActivity.getContract());
        getEditedEntity().setServiceFacility(prevActivity.getServiceFacility());
    }
}
