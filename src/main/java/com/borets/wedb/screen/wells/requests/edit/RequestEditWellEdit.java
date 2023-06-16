package com.borets.wedb.screen.wells.requests.edit;

import com.borets.wedb.entity.*;
import com.borets.wedb.entity.enums.WellRemovalReason;
import com.borets.wedb.entity.enums.WellRequestStatus;
import com.borets.wedb.helper.AccessHelper;
import com.borets.wedb.screen.wells.ConvertGeoScreen;
import io.jmix.core.*;
import io.jmix.core.entity.EntityValues;
import io.jmix.ui.Notifications;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.action.BaseAction;
import io.jmix.ui.component.*;
import io.jmix.ui.model.CollectionPropertyContainer;
import io.jmix.ui.model.DataContext;
import io.jmix.ui.model.InstanceLoader;
import io.jmix.ui.screen.*;
import org.springframework.beans.factory.annotation.Autowired;

import javax.inject.Inject;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Date;
import java.util.List;
import java.util.Map;

@UiController("wedb$WellRequestEdit.edit")
@UiDescriptor("request-edit-well-edit.xml")
@EditedEntityContainer("wellDc")
public class RequestEditWellEdit extends StandardEditor<RequestEditWell> {
    private static final String DEFAULT_PROCESS_CODE = "wellApprovalHistoricalData";
    private static final Map<String, String> processCodes = Map.of(
            "OMN", DEFAULT_PROCESS_CODE,
            "USA", "wellApprovalHistoricalDataUsa");

    @Inject
    private Notifications notifications;
    @Inject
    private ScreenBuilders screenBuilders;
    @Inject
    private DataContext dataContext;
    @Inject
    private DataManager dataManager;
    @Autowired
    private EntityStates entityStates;

    @Inject
    private InstanceLoader<RequestEditWell> wellDl;
    @Inject
    private CollectionPropertyContainer<WellTubingDetail> tubingDetailsDc;
    @Inject
    private CollectionPropertyContainer<WellCasingDetail> casingDetailsDc;

    @Inject
    private DateField<Date> removalDateField;
    @Inject
    private ComboBox<WellRemovalReason> removalReasonField;
    @Autowired
    private AccessHelper accessHelper;


    @Subscribe
    public void onAfterInit(AfterInitEvent event) {
        this.getWindow().addAction(new BaseAction("openConverterWindow")
                .withShortcut("CTRL-ALT-C")
                .withHandler(actionPerformedEvent -> {
                    screenBuilders.screen(this)
                            .withScreenClass(ConvertGeoScreen.class)
                            .withAfterCloseListener(e -> {
                                if (WINDOW_COMMIT_AND_CLOSE_ACTION.equals(e.getCloseAction())) {
                                    final MathContext mc = new MathContext(19);
                                    getEditedEntity().setWellCoordinateLatitude(BigDecimal.valueOf(e.getSource().getLat()).round(mc));
                                    getEditedEntity().setWellCoordinateLongitude(BigDecimal.valueOf(e.getSource().getLon()).round(mc));
                                }
                            })
                            .show();
                }));
    }

    @Subscribe
    private void onBeforeShow(BeforeShowEvent event) {
        wellDl.load();

        removalDateField.setVisible(removalDateField.getValue() != null);
        removalReasonField.setVisible(removalDateField.getValue() != null);
    }

    @Subscribe
    public void onAfterShow(AfterShowEvent event) {
        setFieldsModifications();
    }


    @Subscribe("commonFragment.countryField")
    private void onCountryFieldValueChange(EntityPicker.ValueChangeEvent<CountryExt> event) {
//        initProcActionFrame();
    }

    @Install(to = "wellToEditField", subject = "searchExecutor")
    private List<Well> wellToEditFieldSearchExecutor(String searchString, Map<String, Object> searchParams) {
        return dataManager.load(Well.class)
                .query("select e from wedb$Well e " +
                        "where e.wellName like :searchString or e.wellID like :searchString " +
                        "order by e.wellName")
                .parameter("searchString", "%" + QueryUtils.escapeForLike(searchString) + "%")
                .fetchPlan(FetchPlan.INSTANCE_NAME)
                .list();
    }

    @Subscribe("wellToEditField")
    private void onWellToEditFieldValueChange(HasValue.ValueChangeEvent<Well> event) {
        if (entityStates.isNew(getEditedEntity()) && event.getValue() != null)
            onChangeWell(event.getValue());
    }

    private void onChangeWell(Well well) {
        Well wellReloaded = dataManager.load(Id.of(well))
                .fetchPlan(fetchPlanBuilder ->
                        fetchPlanBuilder.addFetchPlan(FetchPlan.LOCAL)
                                .add("serviceFacility", FetchPlan.INSTANCE_NAME)
                                .add("serviceFacility", FetchPlan.INSTANCE_NAME)
                                .add("customer", FetchPlan.INSTANCE_NAME)
                                .add("area", FetchPlan.INSTANCE_NAME)
                                .add("district", FetchPlan.INSTANCE_NAME)
                                .add("basin", FetchPlan.INSTANCE_NAME)
                                .add("oilfield", FetchPlan.INSTANCE_NAME)
                                .add("reservoir", FetchPlan.INSTANCE_NAME)
                                .add("pad", FetchPlan.INSTANCE_NAME)
                                .add("country", FetchPlan.INSTANCE_NAME)
                                .add("geologyFluid", gfVb ->
                                        gfVb.addFetchPlan(FetchPlan.INSTANCE_NAME)
                                                .add("casingDetails", FetchPlan.LOCAL)
                                                .add("tubingDetails", FetchPlan.LOCAL))
                )
                .one();


        Well.Companion.getAttributeNamesToCopy().forEach(property ->
                EntityValues.setValue(getEditedEntity(), property, EntityValues.getValue(wellReloaded, property), true)
        );

        WellGeologyFluid.getPropertiesList().forEach(property ->
                EntityValues.setValue(getEditedEntity().getGeologyFluid(), property,
                        EntityValues.getValue(wellReloaded.getGeologyFluid(), property), true));

        syncCasingDetailsFromWell(wellReloaded.getGeologyFluid());
        syncTubingDetailsFromWell(wellReloaded.getGeologyFluid());
    }

    private void syncCasingDetailsFromWell(WellGeologyFluid fromWellGeologyFluid) {
        casingDetailsDc.getItems().forEach(dataContext::remove);
        casingDetailsDc.getMutableItems().clear();
        fromWellGeologyFluid.getCasingDetails().forEach(createFrom -> {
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

    protected void setFieldsModifications() {
        if (accessHelper.isUserAdmin()) return;
        if (WellRequestStatus.EDITING.equals(getEditedEntity().getRequestStatus())) return;

        getWindow().getComponents().stream()
                .filter(Component.Editable.class::isInstance)
                .forEach(component -> ((Component.Editable) component).setEditable(false));

    }

//    private void initProcActionFrame() {
//        final boolean isApproved = WellRequestStatus.APPROVED.equals(getEditedEntity().getRequestStatus());
//        final String processCode = processCodes.getOrDefault(getEditedEntity().getCountry().getCode(), DEFAULT_PROCESS_CODE);
//        procActionsFragment.initializer()
//                .standard()
//                .setButtonWidth("150")
//                .setStartProcessEnabled(!isApproved)
//                .setAfterCompleteTaskListener(() -> {
//                    notifications.create(Notifications.NotificationType.TRAY).withCaption("Task completed").show();
//                    this.close(StandardOutcome.COMMIT);
//                })
//                .setBeforeStartProcessPredicate(() -> {
//                    if (commitChanges().equals(OperationResult.success())) {
//                        final ProcInstance procInstance = procActionsFragment.getProcInstance();
//                        final ProcActor initiator = bpmScreenHelper.createProcActor(BpmHelperService.INITIATOR, processCode, procInstance, userSession.getUser());
//                        procInstance.setProcActors(Sets.newHashSet(initiator));
//                        return true;
//                    } else return false;
//                })
//                .setAfterStartProcessListener(() -> {
//                    notifications.create(Notifications.NotificationType.TRAY).withCaption("Process started").show();
//                    this.close(StandardOutcome.COMMIT);
//                })
//                .init(processCode, getEditedEntity());
//    }
}