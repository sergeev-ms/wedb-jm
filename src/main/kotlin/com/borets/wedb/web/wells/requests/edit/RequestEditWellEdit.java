package com.borets.wedb.web.wells.requests.edit;

import com.borets.wedb.beans.BpmScreenHelper;
import com.borets.wedb.entity.*;
import com.borets.wedb.entity.enums.WellRemovalReason;
import com.borets.wedb.entity.enums.WellRequestStatus;
import com.borets.wedb.service.BpmHelperService;
import com.borets.wedb.web.wells.ConvertGeoScreen;
import com.haulmont.bpm.entity.ProcActor;
import com.haulmont.bpm.entity.ProcInstance;
import com.haulmont.bpm.gui.procactionsfragment.ProcActionsFragment;
import com.haulmont.cuba.core.global.*;
import com.haulmont.cuba.gui.util.OperationResult;
import com.haulmont.cuba.security.global.UserSession;
import io.jmix.core.QueryUtils;
import io.jmix.ui.Notifications;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.action.BaseAction;
import io.jmix.ui.component.ComboBox;
import io.jmix.ui.component.DateField;
import io.jmix.ui.component.EntityPicker;
import io.jmix.ui.component.HasValue;
import io.jmix.ui.model.CollectionPropertyContainer;
import io.jmix.ui.model.DataContext;
import io.jmix.ui.model.InstanceLoader;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.Install;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.StandardOutcome;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;
import org.apache.commons.compress.utils.Sets;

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
    private UserSession userSession;
    @Inject
    private ScreenBuilders screenBuilders;
    @Inject
    private DataContext dataContext;
    @Inject
    private DataManager dataManager;
    @Inject
    private BpmScreenHelper bpmScreenHelper;

    @Inject
    private InstanceLoader<RequestEditWell> wellDl;
    @Inject
    private CollectionPropertyContainer<WellTubingDetail> tubingDetailsDc;
    @Inject
    private CollectionPropertyContainer<WellCasingDetail> casingDetailsDc;

    @Inject
    private ProcActionsFragment procActionsFragment;
    @Inject
    private DateField<Date> removalDateField;
    @Inject
    private ComboBox<WellRemovalReason> removalReasonField;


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
                                    getEditedEntity().setWellCoordinateLatitude(BigDecimal.valueOf(e.getScreen().getLat()).round(mc));
                                    getEditedEntity().setWellCoordinateLongitude(BigDecimal.valueOf(e.getScreen().getLon()).round(mc));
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

    @Subscribe("commonFragment.countryField")
    private void onCountryFieldValueChange(EntityPicker.ValueChangeEvent<CountryExt> event) {
        initProcActionFrame();
    }

    @Install(to = "wellToEditField", subject = "searchExecutor")
    private List<Well> wellToEditFieldSearchExecutor(String searchString, Map<String, Object> searchParams) {
        return dataManager.load(Well.class)
                .query("select e from wedb$Well e " +
                        "where e.wellName like :searchString or e.wellID like :searchString " +
                        "order by e.wellName")
                .parameter("searchString", "%" + QueryUtils.escapeForLike(searchString) + "%")
                .view(View.MINIMAL)
                .list();
    }

    @Subscribe("wellToEditField")
    private void onWellToEditFieldValueChange(HasValue.ValueChangeEvent<Well> event) {
        if (PersistenceHelper.isNew(getEditedEntity()) && event.getValue() != null)
            onChangeWell(event.getValue());
    }

    private void onChangeWell(Well well) {
        Well wellReloaded = dataManager.reload(well, ViewBuilder.of(Well.class)
                .addView(View.LOCAL)
                .add("serviceFacility", View.MINIMAL)
                .add("serviceFacility", View.MINIMAL)
                .add("customer", View.MINIMAL)
                .add("area", View.MINIMAL)
                .add("district", View.MINIMAL)
                .add("basin", View.MINIMAL)
                .add("oilfield", View.MINIMAL)
                .add("reservoir", View.MINIMAL)
                .add("pad", View.LOCAL)
                .add("country", View.LOCAL)
                .add("geologyFluid", gfVb ->
                        gfVb.addView(View.LOCAL)
                                .add("casingDetails", View.LOCAL)
                                .add("tubingDetails", View.LOCAL))
                .build()
        );

        Well.getAttributeNamesToCopy().forEach(attrName ->
                getEditedEntity().setValue(attrName, wellReloaded.getValue(attrName))
        );

        WellGeologyFluid.getPropertiesList().forEach(property ->
                getEditedEntity().getGeologyFluid()
                        .setValue(property, wellReloaded.getGeologyFluid().getValue(property), true));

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

    private void initProcActionFrame() {
        final boolean isApproved = WellRequestStatus.APPROVED.equals(getEditedEntity().getRequestStatus());
        final String processCode = processCodes.getOrDefault(getEditedEntity().getCountry().getCode(), DEFAULT_PROCESS_CODE);
        procActionsFragment.initializer()
                .standard()
                .setButtonWidth("150")
                .setStartProcessEnabled(!isApproved)
                .setAfterCompleteTaskListener(() -> {
                    notifications.create(Notifications.NotificationType.TRAY).withCaption("Task completed").show();
                    this.close(StandardOutcome.COMMIT);
                })
                .setBeforeStartProcessPredicate(() -> {
                    if (commitChanges().equals(OperationResult.success())) {
                        final ProcInstance procInstance = procActionsFragment.getProcInstance();
                        final ProcActor initiator = bpmScreenHelper.createProcActor(BpmHelperService.INITIATOR, processCode, procInstance, userSession.getUser());
                        procInstance.setProcActors(Sets.newHashSet(initiator));
                        return true;
                    } else return false;
                })
                .setAfterStartProcessListener(() -> {
                    notifications.create(Notifications.NotificationType.TRAY).withCaption("Process started").show();
                    this.close(StandardOutcome.COMMIT);
                })
                .init(processCode, getEditedEntity());
    }
}