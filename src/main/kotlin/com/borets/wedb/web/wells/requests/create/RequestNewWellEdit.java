package com.borets.wedb.web.wells.requests.create;

import com.borets.wedb.beans.BpmScreenHelper;
import com.borets.wedb.entity.*;
import com.borets.wedb.entity.User;
import com.borets.wedb.entity.enums.*;
import com.borets.wedb.helper.WellDwhExcelHelper;
import com.borets.wedb.service.BpmHelperService;
import com.borets.wedb.web.wells.ConvertGeoScreen;
import com.haulmont.bpm.entity.ProcActor;
import com.haulmont.bpm.entity.ProcInstance;
import com.haulmont.bpm.gui.procactionsfragment.ProcActionsFragment;
import com.haulmont.chile.core.datatypes.Datatype;
import com.haulmont.chile.core.datatypes.Datatypes;
import com.haulmont.cuba.core.global.DataManager;
import com.haulmont.cuba.core.global.PersistenceHelper;
import com.haulmont.cuba.gui.util.OperationResult;
import com.haulmont.cuba.security.global.UserSession;
import io.jmix.core.common.util.ParamsMap;
import io.jmix.ui.Notifications;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.action.BaseAction;
import io.jmix.ui.component.EntityPicker;
import io.jmix.ui.component.HasValue;
import io.jmix.ui.model.InstanceLoader;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.StandardOutcome;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;
import org.apache.commons.compress.utils.Sets;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;

import javax.inject.Inject;
import java.math.BigDecimal;
import java.math.MathContext;
import java.text.ParseException;
import java.util.*;

@UiController("wedb$WellRequestNew.edit")
@UiDescriptor("request-new-well-edit.xml")
@EditedEntityContainer("wellDc")
public class RequestNewWellEdit extends StandardEditor<RequestNewWell> {
    private static final String DEFAULT_PROCESS_CODE = "wellApprovalHistoricalData";

    private static final Map<String, String> processCodes = Map.of(
            "OMN", DEFAULT_PROCESS_CODE,
            "USA", "wellApprovalHistoricalDataUsa");

    @Inject
    private Notifications notifications;
    @Inject
    private ScreenBuilders screenBuilders;
    @Inject
    private UserSession userSession;
    @Inject
    private Logger log;
    @Inject
    private DataManager dataManager;
    @Inject
    private BpmScreenHelper bpmScreenHelper;

    @Inject
    private InstanceLoader<RequestNewWell> wellDl;
    @Inject
    private ProcActionsFragment procActionsFragment;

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
    }

    @Subscribe("commonFragment.wellIdMaskedField")
    private void onWellIdMaskedFieldValueChange(HasValue.ValueChangeEvent<User> event) {
        if (!PersistenceHelper.isNew(getEditedEntity()))
            return;
        if (event.getValue() == null || !"USA".equals(getEditedEntity().getCountry().getCode()))
            return;
        final Optional<WellDwhExcel> wellOp = dataManager.load(WellDwhExcel.class)
                .query("select e from wedb$WellDwhExcel e where e.apiNumber = :wellId")
                .parameter("wellId", event.getValue())
                .optional();
        if (wellOp.isPresent()) {
            final WellDwhExcel wellDwhExcel = wellOp.get();
            if (!StringUtils.isEmpty(wellDwhExcel.getLatitude()))
                getEditedEntity().setWellCoordinateLatitude(new BigDecimal(wellDwhExcel.getLatitude()));
            if (!StringUtils.isEmpty(wellDwhExcel.getLongitude()))
                getEditedEntity().setWellCoordinateLongitude(new BigDecimal(wellDwhExcel.getLongitude()));
            getEditedEntity().setWellName(wellDwhExcel.getWellName());
            final Optional<Customer> customerOp = dataManager.load(Customer.class)
                    .query("select e from wedb$Customer e where e.name = :customerName")
                    .setParameters(ParamsMap.of("customerName", wellDwhExcel.getCustomerName()))
                    .optional();
            customerOp.ifPresent(getEditedEntity()::setCustomer);

            final WellClass wellClassEnum = WellDwhExcelHelper.getWellClassEnum(wellDwhExcel.getWellClass());
            getEditedEntity().getGeologyFluid().setWellClass(wellClassEnum);

            final WellApplicationType wellAppTypeEnum = WellDwhExcelHelper.getWellAppTypeEnum(wellDwhExcel.getApplicationType());
            getEditedEntity().getGeologyFluid().setApplicationType(wellAppTypeEnum);

            final WellGeometry geometryEnum = WellDwhExcelHelper.getGeometryEnum(wellDwhExcel.getGeometry());
            getEditedEntity().getGeologyFluid().setGeometry(geometryEnum);

            @SuppressWarnings("unchecked") final Datatype<BigDecimal> datatype = Datatypes.get("Length");

            final Integer tvd = wellDwhExcel.getTvd();
            if (tvd != null) {
                try {
                    getEditedEntity().getGeologyFluid().setTvd(datatype.parse(tvd.toString()));
                } catch (ParseException e) {
                    log.error(Arrays.toString(e.getStackTrace()));
                }
            }

            final Integer md = wellDwhExcel.getMd();
            if (md != null) {
                try {
                    getEditedEntity().getGeologyFluid().setLength(datatype.parse(md.toString()));
                } catch (ParseException e) {
                    log.error(Arrays.toString(e.getStackTrace()));
                }
            }

            final Integer topPerfs = wellDwhExcel.getTopPerfs();
            if (topPerfs != null) {
                try {
                    getEditedEntity().getGeologyFluid().setTopPerfs(datatype.parse(topPerfs.toString()));
                } catch (ParseException e) {
                    log.error(Arrays.toString(e.getStackTrace()));
                }
            }

            final String depthGroup = wellDwhExcel.getDepthGroup();
            if (depthGroup != null)
                getEditedEntity().getGeologyFluid().setDepthGroup(WellDepthGroup.valueOf(depthGroup));

            final Date openDate = wellDwhExcel.getOpenDate();
            if (openDate != null)
                getEditedEntity().getGeologyFluid().setAge(openDate);

            final WellTubeSize tubeSizeEnum = WellDwhExcelHelper.getTubeSizeEnum(wellDwhExcel.getTubeSize());
            getEditedEntity().getGeologyFluid().setTubeSize(tubeSizeEnum);

            final WellCasingSize casingSizeEnum = WellDwhExcelHelper.getCasingSizeEnum(wellDwhExcel.getCasingSize());
            getEditedEntity().getGeologyFluid().setCasingSize(casingSizeEnum);

            final WellCasingWeight casingWeightEnum = WellDwhExcelHelper.getCasingWeightEnum(wellDwhExcel.getCasingWeight());
            getEditedEntity().getGeologyFluid().setCasingWeight(casingWeightEnum);

        } else notifications.create(Notifications.NotificationType.WARNING)
                .withCaption("Well not found in DSI").withDescription("Please check the API number").show();
    }

    @Subscribe("commonFragment.countryField")
    private void onCountryFieldValueChange(EntityPicker.ValueChangeEvent<CountryExt> event) {
        if (PersistenceHelper.isNew(getEditedEntity()))
            initDefaultValues();
        initProcActionFrame();
    }

    private void initDefaultValues() {
        final String code = getEditedEntity().getCountry().getCode();

        switch (code) {
            case "OMN": {
                getEditedEntity().setCustomer(dataManager.load(Customer.class)
                        .id(UUID.fromString("a36a9df1-e607-5fce-6d15-4865c6e40456"))
                        .one());
                getEditedEntity().setServiceFacility(dataManager.load(ServiceFacility.class)
                        .id(UUID.fromString("6a78148e-45d5-979c-5ba3-75b6749266b4"))
                        .one());
                getEditedEntity().getGeologyFluid().setApplicationType(WellApplicationType.CONVENTIONAL);
                getEditedEntity().getGeologyFluid().setFieldType(WellFieldType.LAND);
                getEditedEntity().getGeologyFluid().setGeometry(WellGeometry.HORIZONTAL);
                getEditedEntity().getGeologyFluid().setEnergySource(WellEnergySource.GRID);
            }
            break;
            case "USA": {
                getEditedEntity().setServiceFacility(dataManager.load(ServiceFacility.class)
                        .id(UUID.fromString("6797bef1-c244-8b00-8c12-ad5157091210"))
                        .one());
                getEditedEntity().getGeologyFluid().setEnergySource(WellEnergySource.GRID);
            }
            break;
            case "KWT": {
                getEditedEntity().setServiceFacility(dataManager.load(ServiceFacility.class)
                        .id(UUID.fromString("16de8ead-3921-bef6-c261-8ded2ce2265f"))
                        .one());
                getEditedEntity().setCustomer(dataManager.load(Customer.class)
                        .id(UUID.fromString("d8f1b304-e032-e172-99ee-9db930bc768b"))
                        .one());

                getEditedEntity().getGeologyFluid().setFieldType(WellFieldType.LAND);
            }
            break;
        }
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