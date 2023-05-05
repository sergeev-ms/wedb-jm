package com.borets.wedb.web.screens.newtech.tracker;

import com.borets.addon.pn.entity.Part;
import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.newtech.TechType;
import com.borets.wedb.entity.newtech.Tracker;
import com.borets.wedb.entity.newtech.TrackerStatus;
import com.borets.wedb.entity.units.Unit;
import com.borets.wedb.helper.UnitPartLinks;
import com.haulmont.cuba.core.global.DataManager;
import com.haulmont.cuba.gui.Dialogs;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.core.MetadataTools;
import io.jmix.core.QueryUtils;
import io.jmix.core.TimeSource;
import io.jmix.ui.Notifications;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.action.DialogAction;
import io.jmix.ui.component.Button;
import io.jmix.ui.component.DateField;
import io.jmix.ui.component.EntitySuggestionField;
import io.jmix.ui.component.Label;
import io.jmix.ui.component.ValidationException;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.Install;
import io.jmix.ui.screen.MapScreenOptions;
import io.jmix.ui.screen.MessageBundle;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;
import org.apache.commons.lang3.BooleanUtils;

import javax.inject.Inject;
import java.util.Date;
import java.util.List;
import java.util.Map;

@UiController("wedb_Tracker.edit")
@UiDescriptor("tracker-edit.xml")
@EditedEntityContainer("trackerDc")
@LoadDataBeforeShow
public class TrackerEdit extends StandardEditor<Tracker> {
    @Inject
    private DataManager dataManager;
    @Inject
    private MessageBundle messageBundle;
    @Inject
    private ScreenBuilders screenBuilders;
    @Inject
    private Notifications notifications;
    @Inject
    private MetadataTools metadataTools;
    @Inject
    private Dialogs dialogs;
    @Inject
    private TimeSource timeSource;

    @Inject
    private DateField<Date> estimatedArrivalDateField;
    @Inject
    private DateField<Date> actualArrivalField;
    @Inject
    private DateField<Date> actualInstallDateField;
    @Inject
    private DateField<Date> confirmedShipDateField;
    @Inject
    private DateField<Date> estimatedShipDateField;
    @Inject
    private DateField<Date> exwActualDateField;
    @Inject
    private DateField<Date> exwPlannedDateField;
    @Inject
    private Button setShippingStatusBtn;
    @Inject
    private Button setStockStatusBtn;
    @Inject
    private Button setInstalledStatusBtn;
    @Inject
    private EntitySuggestionField<Unit> unitField;
    @Inject
    private Label<String> windowCaption;

    private CountryExt country;
    private TechType technologyType;
    private Boolean historical;
    @Inject
    private DateField<Date> poDateField;

    @Subscribe
    public void onInit(InitEvent event) {
        unitField.setEnterActionHandler(searchString -> {
            final Part part = getEditedEntity().getPart();
            if (part != null) {
                final Class<? extends Unit> unitClass = UnitPartLinks.getUnitClass(part.getClass());
                if (unitClass != null) {
                    screenBuilders.editor(unitField)
                            .newEntity(dataManager.create(unitClass))
                            .withInitializer(unit -> {
                                unit.setCountry(getEditedEntity().getCountry());
                                unit.setSerialNumber(searchString);
                                unit.setPartNumber(getEditedEntity().getPart());
                                unit.setPartDescription(getEditedEntity().getPart().getName());
                            })
                            .show();
                }
            } else {
                notifications.create(Notifications.NotificationType.TRAY).withCaption(messageBundle.getMessage("unitField.enterAction.notification")).show();
            }
        });

    }

    @Subscribe
    public void onAfterInit(AfterInitEvent event) {
        if (event.getOptions() instanceof MapScreenOptions) {
            country = ((CountryExt) ((MapScreenOptions) event.getOptions()).getParams().get("country"));
            technologyType = ((TechType) ((MapScreenOptions) event.getOptions()).getParams().get("technologyType"));
            historical = (Boolean) ((MapScreenOptions) event.getOptions()).getParams().get("historical");
        }
    }

    @Subscribe
    public void onInitEntity(InitEntityEvent<Tracker> event) {
        event.getEntity().setCountry(country);
        event.getEntity().setTechType(technologyType);
        if (BooleanUtils.isTrue(historical)) {
            event.getEntity().setIsHistorical(historical);
            event.getEntity().setStatus(TrackerStatus.STOCK);
        }
    }

    @Subscribe
    public void onAfterShow(AfterShowEvent event) {
        toggleButtonsVisibility();
        windowCaption.setValue(metadataTools.getInstanceName(getEditedEntity()));
        getWindow().setCaption(metadataTools.getInstanceName(getEditedEntity()));

        setValidators();
        if (BooleanUtils.isTrue(getEditedEntity().getIsHistorical())) {
            poDateField.setRequired(false);
        }
    }

    private void toggleButtonsVisibility() {
        //Buttons visibility
        setShippingStatusBtn.setVisible(TrackerStatus.ORDERED.equals(getEditedEntity().getStatus()));
        setStockStatusBtn.setVisible(TrackerStatus.SHIPPING.equals(getEditedEntity().getStatus()));
        setInstalledStatusBtn.setVisible(TrackerStatus.STOCK.equals(getEditedEntity().getStatus()));
    }


    @Install(to = "partNumberField", subject = "searchExecutor")
    private List<Part> partNumberFieldSearchExecutor(String searchString, Map<String, Object> searchParams) {
        searchString = QueryUtils.escapeForLike(searchString);
        return dataManager.load(Part.class)
                .query("select e from pn_Part e where e.wtPartNumber like :number")
                .parameter("number", "%" + searchString + "%")
                .list();
    }

    @Subscribe("setShippingStatusBtn")
    public void onSetShippingStatusBtnClick(Button.ClickEvent event) {
        setStatusAndCommit(TrackerStatus.SHIPPING);
    }

    @Subscribe("setStockStatusBtn")
    public void onSetStockStatusBtnClick(Button.ClickEvent event) {
        setStatusAndCommit(TrackerStatus.STOCK);
    }

    @Subscribe("setInstalledStatusBtn")
    public void onSetInstalledStatusBtnClick(Button.ClickEvent event) {
        setStatusAndCommit(TrackerStatus.INSTALLED);
    }

    private void setStatusAndCommit(TrackerStatus shipping) {
        dialogs.createOptionDialog(Dialogs.MessageType.CONFIRMATION)
                .withCaption(messageBundle.getMessage("confirmationDialog.caption"))
                .withMessage(messageBundle.getMessage("confirmationDialog.message"))
                .withActions(
                        new DialogAction(DialogAction.Type.OK)
                                .withHandler(actionPerformedEvent -> {
                                    final TrackerStatus prevStatus = getEditedEntity().getStatus();
                                    getEditedEntity().setStatus(shipping);
                                    commitChanges().then(this::toggleButtonsVisibility)
                                            .otherwise(() -> getEditedEntity().setStatus(prevStatus));
                                }),
                        new DialogAction(DialogAction.Type.CANCEL))
                .show();
    }

    @Install(to = "unitField", subject = "searchExecutor")
    private List<Unit> unitFieldSearchExecutor(String searchString, Map<String, Object> searchParams) {
        return dataManager.load(Unit.class)
                .query("select e from wedb$Unit e where e.partNumber = :part and e.serialNumber like :serial")
                .parameter("part", getEditedEntity().getPart())
                .parameter("serial", "%" + searchString + "%")
                .list();
    }

    @Subscribe("noUpdatesBtn")
    public void onNoUpdatesBtnClick(Button.ClickEvent event) {
        dialogs.createOptionDialog(Dialogs.MessageType.CONFIRMATION)
                .withCaption(messageBundle.getMessage("noUpdatesDialog.caption"))
                .withMessage(messageBundle.getMessage("noUpdatesDialog.message"))
                .withActions(
                        new DialogAction(DialogAction.Type.OK)
                                .withHandler(actionPerformedEvent -> {
                                    getEditedEntity().setInfoUpdated(timeSource.currentTimestamp());
                                    closeWithCommit();
                                }),
                        new DialogAction(DialogAction.Type.CANCEL))
                .show();
    }

    private void setValidators() {
        unitField.addValidator(unit -> {
            switch (getEditedEntity().getStatus()) {
                case SHIPPING:
                case STOCK:
                case INSTALLED: {
                    if (getEditedEntity().getUnit() == null) {
                        throw new ValidationException(messageBundle.getMessage("validation.unitField"));
                    }
                }
            }
        });

        if (BooleanUtils.isFalse(getEditedEntity().getIsHistorical())) {
            exwPlannedDateField.addValidator(date -> {
                if (date != null && getEditedEntity().getPoDate() != null
                        && date.before(getEditedEntity().getPoDate()))
                    throw new ValidationException(messageBundle.getMessage("validation.exwDate"));
            });
            exwActualDateField.addValidator(date -> {
                if (date != null && getEditedEntity().getPoDate() != null
                        && date.before(getEditedEntity().getPoDate()))
                    throw new ValidationException(messageBundle.getMessage("validation.exwDate"));
            });

            estimatedShipDateField.addValidator(date -> {
                if (date != null && getEditedEntity().getExwActualDate() != null
                        && date.before(getEditedEntity().getExwActualDate()))
                    throw new ValidationException(messageBundle.getMessage("validation.shipDate"));
            });
            confirmedShipDateField.addValidator(date -> {
                if (date != null && getEditedEntity().getExwActualDate() != null
                        && date.before(getEditedEntity().getExwActualDate()))
                    throw new ValidationException(messageBundle.getMessage("validation.shipDate"));
            });

            estimatedArrivalDateField.addValidator(date -> {
                if (date != null && getEditedEntity().getExwActualDate() != null
                        && date.before(getEditedEntity().getExwActualDate()))
                    throw new ValidationException(messageBundle.getMessage("validation.arrivalDate"));
            });

            actualArrivalField.addValidator(date -> {
                if (date != null && getEditedEntity().getExwActualDate() != null
                        && date.before(getEditedEntity().getExwActualDate()))
                    throw new ValidationException(messageBundle.getMessage("validation.arrivalDate"));
            });

            actualInstallDateField.addValidator(date -> {
                if (date != null && getEditedEntity().getActualArrival() != null
                        && date.before(getEditedEntity().getActualArrival()))
                    throw new ValidationException(messageBundle.getMessage("validation.actualInstallDateField"));
            });

            //Switch statuses
            confirmedShipDateField.addValidator(date -> {
                if (TrackerStatus.SHIPPING.equals(getEditedEntity().getStatus()) && date == null)
                    throw new ValidationException(messageBundle.getMessage("validation.shipping"));

            });

            exwActualDateField.addValidator(date -> {
                if (TrackerStatus.SHIPPING.equals(getEditedEntity().getStatus()) && date == null)
                    throw new ValidationException(messageBundle.getMessage("validation.shippingExw"));
            });

        }

        actualArrivalField.addValidator(date -> {
            if (TrackerStatus.STOCK.equals(getEditedEntity().getStatus()) && getEditedEntity().getActualArrival() == null)
                throw new ValidationException(messageBundle.getMessage("validation.stock"));

        });

        actualInstallDateField.addValidator(date -> {
            if (TrackerStatus.INSTALLED.equals(getEditedEntity().getStatus()) && getEditedEntity().getActualInstallDate() == null)
                throw new ValidationException(messageBundle.getMessage("validation.install"));
        });
    }
}