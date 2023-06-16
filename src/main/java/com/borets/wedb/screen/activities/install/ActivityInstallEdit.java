package com.borets.wedb.screen.activities.install;

import com.borets.addon.mu.app.MeasurementUnitsBean;
import com.borets.addon.mu.entity.MeasurementUnit;
import com.borets.addon.mu.entity.MuType;
import com.borets.wedb.entity.*;
import com.borets.wedb.entity.activities.ActivityInstall;
import com.borets.wedb.entity.enums.*;
import com.borets.wedb.screen.activities.activity.edit.ActivityEdit;
import com.borets.wedb.screen.activities.activity.fragments.ActivityUnitsFragment;
import com.borets.wedb.screen.employee.EmployeeBrowse;
import com.borets.wedb.screen.wells.WellGeologyFragment;
import com.borets.wedb.screen.wells.well.WellBrowse;
import com.haulmont.cuba.core.global.PersistenceHelper;
import com.haulmont.cuba.core.global.Security;
import io.jmix.core.FetchPlan;
import io.jmix.core.Id;
import io.jmix.core.entity.EntityValues;
import io.jmix.ui.Notifications;
import io.jmix.ui.action.Action;
import io.jmix.ui.action.list.CreateAction;
import io.jmix.ui.action.list.RemoveAction;
import io.jmix.ui.component.*;
import io.jmix.ui.model.CollectionContainer;
import io.jmix.ui.model.CollectionLoader;
import io.jmix.ui.model.CollectionPropertyContainer;
import io.jmix.ui.model.InstanceContainer;
import io.jmix.ui.navigation.Route;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;
import org.springframework.beans.factory.annotation.Autowired;

import javax.inject.Inject;
import javax.inject.Named;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

@Route(value = "install")
@UiController("wedb$ActivityInstall.edit")
@UiDescriptor("activity-install-edit.xml")
@EditedEntityContainer("activityDc")
public class ActivityInstallEdit extends ActivityEdit<ActivityInstall> {

    @Autowired
    private MeasurementUnitsBean measurementUnitsBean;
    @Inject
    private Security security;

    @Inject
    private ActivityUnitsFragment unitsFragment;

    @Inject
    private InstanceContainer<ActivityInstall> activityDc;

    @Inject
    private CollectionContainer<CompletionTool> completionsDc;

    @Inject
    private CollectionLoader<Employee> employeesDl;
    @Inject
    private CollectionPropertyContainer<WellCasingDetail> casingDetailsDc;
    @Inject
    private CollectionPropertyContainer<WellTubingDetail> tubingDetailsDc;
    @Inject
    private CollectionLoader<Manufacturer> manufacturerDl;
    @Inject
    private CollectionLoader<CompletionToolType> completionsTypesDl;

    @Named("cToolsTable")
    private Table<CompletionTool> cToolsTable;

    @Named("cToolsTable.createAction")
    private CreateAction<CompletionTool> cToolsTableCreateAction;
    @Named("cToolsTable.removeAction")
    private RemoveAction<CompletionTool> cToolsTableRemoveAction;
    @Inject
    private TextField<BigDecimal> settingDepthField;
    @Inject
    private EntityComboBox<Employee> appEngineerLPF;
    @Inject
    private EntityComboBox<Employee> fsTechnicianLPF;
    @Inject
    private TextField<BigDecimal> nptField;

    @Inject
    private EntityPicker<Contract> contractField;
    @Named("geologyFluidFragment.gasContentField")
    private TextField<BigDecimal> gasContentField;
    @Named("geologyFluidFragment.reservoirPressureField")
    private TextField<BigDecimal> reservoirPressureField;
    @Inject
    private ComboBox<InstallType> installTypeField;
    @Inject
    private LinkButton addCrewMemberBtn;
    @Autowired
    private WellGeologyFragment geologyFluidFragment;
    @Autowired
    private TextField<Integer> targetRunLifeField;
    @Named("geologyFluidFragment.energySourceField")
    private ComboBox<WellEnergySource> energySourceField;


    @Override
    public void onBeforeShow(BeforeShowEvent event) {
        super.onBeforeShow(event);

        //Загружаем самостоятельно, поскольку открытие по ссылке не работает "корректно".
        manufacturerDl.load();
        completionsTypesDl.load();

        unitsFragment.setUnitsActionsVisibility(isEditingAllowed());
        cToolsTableCreateAction.setVisible(isEditingAllowed());
        cToolsTableRemoveAction.setVisible(isEditingAllowed());
        cToolsTable.setEnabled(isEditingAllowed());

        wellField.addValidator(well -> {
            final List<WellStatus> okStatuses = List.of(WellStatus.READY, WellStatus.STOPPED, WellStatus.OUT);
            if (!okStatuses.contains(well.getStatus())) {
                throw new ValidationException(messageBundle.getMessage("notificationWellIsInstalled"));
            }
        });
        setCaptionsForFields();
    }

    @Override
    protected void onAfterInit(AfterInitEvent event) {
        super.onAfterInit(event);
        super.initAddRepresentativeCaption();
        super.initAddRepresentativeBtn();
        super.initPrintReportBtn();
        super.initAddCrewMemberBtn(addCrewMemberBtn);
    }

    @Override
    protected void onAfterShow(AfterShowEvent event) {
        super.onAfterShow(event);
        wellField.addValueChangeListener(wellValueChangeEvent -> {
            try {
                wellField.validate();
            } catch (ValidationException e) {
                notifications.create(Notifications.NotificationType.TRAY).withCaption(messageBundle.getMessage("notificationWellIsInstalled")).show();
            }
        });
    }

    @Override
    protected void onCountryFieldLookup(Action.ActionPerformedEvent event) {
        final WellBrowse wellBrowse = screenBuilders.lookup(wellField)
                .withScreenClass(WellBrowse.class)
                .withSelectValidator(wellValidationContext -> {
                    final boolean isReady = wellValidationContext
                            .getSelectedItems().stream()
                            .allMatch(well -> WellStatus.READY.equals(well.getStatus())
                                    || WellStatus.STOPPED.equals(well.getStatus()));
                    if (!isReady)
                        notifications.create(Notifications.NotificationType.WARNING)
                                .withCaption(messageBundle.getMessage("notificationWellIsInstalled"))
                                .show();
                    return isReady;
                })
                .build();
        wellBrowse.setCountry(getEditedEntity().getCountry());
        wellBrowse.show();
    }

    @Override
    protected void onCountryFieldValueChange(HasValue.ValueChangeEvent<CountryExt> event) {
        super.onCountryFieldValueChange(event);

        final CountryExt country = event.getValue();
        if (country != null) {
            initScreen(country);
            if (PersistenceHelper.isNew(getEditedEntity()))
                initDefaultValues(country);
            employeesDl.setParameter("country", event.getValue());
            employeesDl.load();
        }
    }

    @Subscribe
    private void onInitEntity(InitEntityEvent<ActivityInstall> event) {
        activityDc.addItemPropertyChangeListener(e -> {
            if (!"well".equals(e.getProperty()))
                return;
            List<String> attrNamesToCopy = Arrays.asList("customer", "serviceFacility");
            Well well = ((Well) e.getValue());
            if (well != null) {
                well = dataManager.load(Id.of(well))
                        .fetchPlan(fetchPlanBuilder ->
                                fetchPlanBuilder.addFetchPlan(FetchPlan.LOCAL)
                                        .add("serviceFacility", FetchPlan.INSTANCE_NAME)
                                        .add("customer", FetchPlan.INSTANCE_NAME)
                                        .add("country", FetchPlan.LOCAL)
                                        .add("geologyFluid", vb ->
                                                vb.addFetchPlan(FetchPlan.LOCAL)
                                                        .add("casingDetails", FetchPlan.LOCAL)
                                                        .add("tubingDetails", FetchPlan.LOCAL))
                        )
                        .one();
                for (String property : attrNamesToCopy) {
                    EntityValues.setValue(getEditedEntity(), property, EntityValues.getValue(well, property), true);
                }
                for (String property : WellGeologyFluid.getPropertiesList()) {
                    EntityValues.setValue(getEditedEntity().getGeologyFluid(), property, EntityValues.getValue(well.getGeologyFluid(), property), true);
                }

                syncCasingDetailsFromWell(well.getGeologyFluid());
                syncTubingDetailsFromWell(well.getGeologyFluid());

            } else {
                attrNamesToCopy.forEach(property ->
                        EntityValues.setValue(getEditedEntity(), property, null, true));
                for (String property : WellGeologyFluid.getPropertiesList()) {
                    EntityValues.setValue(getEditedEntity().getGeologyFluid(), property, null, true);
                }
            }
        });
    }

    @Override
    protected Set<ActivityType> getLookupTypeSet() {
        return Set.of();
    }

    private void syncCasingDetailsFromWell(WellGeologyFluid wellGeologyFluid) {
        casingDetailsDc.getItems().forEach(dataContext::remove);
        casingDetailsDc.getMutableItems().clear();
        wellGeologyFluid.getCasingDetails().forEach(createFrom -> {
            final WellCasingDetail createTo = dataContext.create(WellCasingDetail.class);
            createTo.setWellGeologyFluid(getEditedEntity().getGeologyFluid());
            createTo.setOrder(createFrom.getOrder());
            createTo.setCasingSize(createFrom.getCasingSize());
            createTo.setCasingWeight(createFrom.getCasingWeight());
            createTo.setCasingLength(createFrom.getCasingLength());
            casingDetailsDc.getMutableItems().add(createTo);
        });
    }

    private void syncTubingDetailsFromWell(WellGeologyFluid wellGeologyFluid) {
        tubingDetailsDc.getItems().forEach(dataContext::remove);
        tubingDetailsDc.getMutableItems().clear();
        wellGeologyFluid.getTubingDetails().forEach(createFrom -> {
            final WellTubingDetail createTo = dataContext.create(WellTubingDetail.class);
            createTo.setWellGeologyFluid(getEditedEntity().getGeologyFluid());
            createTo.setOrder(createFrom.getOrder());
            createTo.setTubeSize(createFrom.getTubeSize());
            createTo.setTubeLength(createFrom.getTubeLength());
            tubingDetailsDc.getMutableItems().add(createTo);
        });
    }

    private void initScreen(CountryExt country) {
        switch (country.getCode()) {
            case "OMN": {
                nptField.setVisible(true);
                gasContentField.setRequired(true);
                contractField.setRequired(true);
                installTypeField.setVisible(true);
                reservoirPressureField.setRequired(false);
            }
            break;
            case "KWT": {
                nptField.setVisible(false);
                gasContentField.setRequired(false);
                contractField.setRequired(true);
                installTypeField.setVisible(true);
                reservoirPressureField.setRequired(true);
            }
            break;
            case "COL": {
                nptField.setVisible(true);
                gasContentField.setRequired(false);
                contractField.setRequired(false);
                installTypeField.setVisible(false);
                reservoirPressureField.setRequired(false);
            }
            break;
            default: {
                nptField.setVisible(false);
                gasContentField.setRequired(false);
                contractField.setRequired(false);
                installTypeField.setVisible(false);
                reservoirPressureField.setRequired(false);
            }
        }
    }

    private void initDefaultValues(CountryExt country) {
        final String code = country.getCode();
        switch (code) {
            case "OMN":
            case "KWT": {
                getEditedEntity().setSystemType(ActivityInstallSystemType.ESP);
                getEditedEntity().setCompletion(ActivityInstallCompletionType.REGULAR);
                getEditedEntity().setContractType(ContractType.LEASE);
            }
            break;
            case "USA": {
                getEditedEntity().setSystemType(ActivityInstallSystemType.ESP);
                getEditedEntity().setCompletion(ActivityInstallCompletionType.REGULAR);
            }
            break;
        }
        setSingleResultFields(country);
    }

    private void setSingleResultFields(CountryExt country) {
        final List<Customer> customers = dataManager.load(Customer.class)
                .query("select e from wedb$Customer e where e.country = :country")
                .parameter("country", country)
                .list();
        if (customers.size() == 1)
            getEditedEntity().setCustomer(customers.get(0));
        final List<ServiceFacility> facilities = dataManager.load(ServiceFacility.class)
                .query("select e from wedb$ServiceFacility e where e.country = :country")
                .parameter("country", country)
                .list();
        if (facilities.size() == 1)
            getEditedEntity().setServiceFacility(facilities.get(0));
        final List<Contract> contracts = dataManager.load(Contract.class)
                .query("select e from wedb$Contract e where e.customer.country = :country")
                .parameter("country", country)
                .list();
        if (contracts.size() == 1)
            getEditedEntity().setContract(contracts.get(0));
    }

    @Subscribe("cToolsTable.createAction")
    private void onCToolsTableCreateAction(Action.ActionPerformedEvent event) {
        CompletionTool item = dataContext.create(CompletionTool.class);
        item.setSystem(getEditedEntity().getSystem());
        completionsDc.getMutableItems().add(item);
        cToolsTable.requestFocus(item, "type");
    }

    @Subscribe("appEngineerLPF.lookup")
    private void onAppEngineerLPFLookup(Action.ActionPerformedEvent event) {
        showEmployeeBrowse(appEngineerLPF);
    }

    @Subscribe("fsTechnicianLPF.lookup")
    private void onFsTechnicianLPFLookup(Action.ActionPerformedEvent event) {
        showEmployeeBrowse(fsTechnicianLPF);
    }

    private void showEmployeeBrowse(EntityComboBox<Employee> appEngineerLPF) {
        final EmployeeBrowse employeeBrowse = screenBuilders.lookup(appEngineerLPF)
                .withScreenClass(EmployeeBrowse.class)
                .build();
        employeeBrowse.setCountry(getEditedEntity().getCountry());
        employeeBrowse.show();
    }

    private void setCaptionsForFields() {
        MeasurementUnit measurementUnit = measurementUnitsBean.getMeasurementUnit(MuType.LENGTH);
        String caption = settingDepthField.getCaption();
        if (caption != null) {
            settingDepthField.setCaption(String.format(caption, measurementUnit != null ? measurementUnit.getName() : null));
        }
    }


    private boolean isEditingAllowed() {
        final boolean isAdmin = accessHelper.isUserAdmin();
        final boolean isStatusEditing = ActivityStatus.EDITING.equals(getEditedEntity().getState());
        final boolean isEditingAllowedByPermission = security.isSpecificPermitted("wedb.activityEditingAllowed");

        return isStatusEditing || isAdmin || isEditingAllowedByPermission;
    }

    @Override
    protected boolean isPreviousActivityVisible() {
        return false;
    }

    @Override
    protected void setFieldsModifications() {
        super.setFieldsModifications();

        final ActivityStatus state = getEditedEntity().getState();
        if (ActivityStatus.UNDER_AE_APPROVAL.equals(state)) {
            targetRunLifeField.setRequired(true);
            energySourceField.setRequired(true);
            appEngineerLPF.setRequired(true);

            final CountryExt country = getEditedEntity().getCountry();
            if (country != null) {
                if ("USA".equals(country.getCode())) {
                    nptField.setRequired(true);
                } else if ("OMN".equals(country.getCode())) {
                    contractField.setRequired(true);
                }
            }
        }
    }
}