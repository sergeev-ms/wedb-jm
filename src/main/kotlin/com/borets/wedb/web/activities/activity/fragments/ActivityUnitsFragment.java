package com.borets.wedb.web.activities.activity.fragments;

import com.borets.wedb.entity.CompletionToolType;
import com.borets.wedb.entity.activities.Activity;
import com.borets.wedb.entity.enums.UnitCondition;
import com.borets.wedb.entity.enums.UnitOwner;
import com.borets.wedb.entity.system.SystemUnit;
import com.borets.wedb.entity.units.*;
import com.haulmont.cuba.core.global.DataManager;
import com.haulmont.cuba.core.global.View;
import com.haulmont.cuba.gui.Dialogs;
import com.haulmont.cuba.gui.RemoveOperation;
import com.haulmont.cuba.gui.components.*;
import io.jmix.core.Entity;
import io.jmix.core.Messages;
import io.jmix.core.Metadata;
import io.jmix.core.common.util.ParamsMap;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.UiComponents;
import io.jmix.ui.action.BaseAction;
import io.jmix.ui.action.DialogAction;
import io.jmix.ui.action.list.AddAction;
import io.jmix.ui.action.list.RemoveAction;
import io.jmix.ui.component.CheckBox;
import io.jmix.ui.component.ComboBox;
import io.jmix.ui.component.Component;
import io.jmix.ui.component.PopupButton;
import io.jmix.ui.component.Table;
import io.jmix.ui.component.TextField;
import io.jmix.ui.component.data.value.ContainerValueSource;
import io.jmix.ui.icon.JmixIcon;
import io.jmix.ui.model.CollectionPropertyContainer;
import io.jmix.ui.model.DataContext;
import io.jmix.ui.screen.Install;
import io.jmix.ui.screen.MapScreenOptions;
import io.jmix.ui.screen.MessageBundle;
import io.jmix.ui.screen.OpenMode;
import io.jmix.ui.screen.Screen;
import io.jmix.ui.screen.ScreenFragment;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.Target;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

import javax.inject.Inject;
import javax.inject.Named;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;

@UiController("wedb_ActivityUnitsFragment")
@UiDescriptor("activity-units-fragment.xml")
public class ActivityUnitsFragment extends ScreenFragment {
    @Inject
    private Metadata metadata;
    @Inject
    private ScreenBuilders screenBuilders;
    @Inject
    private DataContext dataContext;
    @Inject
    private UiComponents uiComponents;
    @Inject
    private Messages messages;
    @Inject
    private DataManager dataManager;
    @Inject
    private Dialogs dialogs;
    @Inject
    private MessageBundle messageBundle;

    @Inject
    private CollectionPropertyContainer<SystemUnit> systemUnitsDc;

    @Inject
    private Table<SystemUnit> unitsTable;
    @Named("unitsTable.add")
    private AddAction<SystemUnit> unitsTableAdd;
    @Named("unitsTable.remove")
    private RemoveAction<SystemUnit> unitsTableRemove;
    @Inject
    private PopupButton createNewBtn;
    @Inject
    private PopupButton createNewAdditionalBtn;
    @Inject
    private TextField<String> serialTextField;

    private Activity activity;
    private boolean editConditionColumn;

    @Subscribe(target = Target.PARENT_CONTROLLER)
    private void onBeforeShow(Screen.BeforeShowEvent event) {
        final StandardEditor<? extends Entity<?>> hostController =
                (StandardEditor<? extends Entity<?>>) getHostController();
        Entity<?> editedEntity = (hostController.getEditedEntity());
        this.activity = ((Activity) editedEntity);

        createMainActions();
        createAdditionalCreateActions();
    }

    private void createMainActions() {
        List.of(UnitCable.class, UnitMLE.class, UnitBoltDischargeHead.class, UnitPump.class, UnitGS.class,
                        UnitGH.class, UnitGC.class, UnitBoltIntake.class, UnitMotorSeal.class, UnitMotor.class,
                        UnitSensor.class, UnitDrive.class)
                .forEach(aClass -> {
                    final BaseAction action = new BaseAction(aClass.getName() + "_action")
                            .withCaption(messages.getMessage(aClass, aClass.getSimpleName()))
                            .withHandler(actionPerformedEvent -> performAction(aClass));
                    createNewBtn.addAction(action);
                });
    }


    private <T extends Unit> void performAction(Class<T> aClass) {
        performAction(aClass, unit -> unit.setCountry(activity.getCountry()));
    }

    private <T extends Unit> void performAction(Class<T> aClass, Consumer<T> unitInitializer) {
        final String serial = StringUtils.trim(serialTextField.getValue());
        if (StringUtils.isNotEmpty(serial)) {
            final List<T> existingUnits = findExistingUnit(aClass, serial);
            final Consumer<T> newUnitInitializerWithSerial = unitInitializer
                    .andThen(unit -> unit.setSerialNumber(serial));
            if (CollectionUtils.isNotEmpty(existingUnits))
                showDialog(actionPerformedEvent ->
                                newUnit(aClass, newUnitInitializerWithSerial),
                        existingUnits);

            else newUnit(aClass, newUnitInitializerWithSerial);
        } else newUnit(aClass, unitInitializer);
    }

    private <T extends Unit> void showDialog(Consumer<Action.ActionPerformedEvent> createActionConsumer, List<T> existingUnits) {
        dialogs.createOptionDialog(Dialogs.MessageType.WARNING)
                .withCaption(messageBundle.getMessage("Dialog.caption"))
                .withMessage(messageBundle.getMessage("Dialog.message"))
                .withActions(
                        new DialogAction(DialogAction.Type.OK)
                                .withCaption(messageBundle.getMessage("Action.Create.caption"))
                                .withDescription(messageBundle.getMessage("Action.Create.description"))
                                .withHandler(createActionConsumer),
                        new DialogAction(DialogAction.Type.OK)
                                .withCaption(messageBundle.getMessage("Action.ShowExisting.caption"))
                                .withDescription(messageBundle.getMessage("Action.ShowExisting.description"))
                                .withIcon(JmixIcon.SEARCH.source())
                                .withPrimary(true)
                                .withHandler(actionPerformedEvent -> {
                                    screenBuilders.lookup(Unit.class, this)
                                            .withOpenMode(OpenMode.THIS_TAB)
                                            .withOptions(new MapScreenOptions(ParamsMap.of("units", existingUnits)))
                                            .withSelectHandler(units -> {
                                                units.forEach(this::addSystemUnit);
                                                serialTextField.setValue(null);
                                            })
                                            .show();
                                }))
                .show();
    }

    private <T extends Unit> List<T> findExistingUnit(Class<T> aClass, String serial) {
        String queryString = String.format("select e from %s e where e.serialNumber = :serial", metadata.getClassNN(aClass).getName());
        return dataManager.load(aClass)
                .query(queryString)
                .parameter("serial", serial)
                .view(viewBuilder -> viewBuilder
                        .add("partNumber")
                        .add("additionalType", View.MINIMAL)
                        .add("systemUnits", vbSu ->
                                vbSu.add("system", vbSystem ->
                                        vbSystem.add("dateInstall")
                                ))
                )
                .list();
    }


    private <T extends Unit> void newUnit(Class<T> entityClass, Consumer<T> newUnitInitializer) {
        final Screen screen = screenBuilders.editor(entityClass, this)
                .newEntity(metadata.create(entityClass))
                .withParentDataContext(dataContext)
                .withInitializer(newUnitInitializer)
                .build();
        screen.addAfterCloseListener(afterCloseEvent -> {
            if (afterCloseEvent.getCloseAction().equals(WINDOW_COMMIT_AND_CLOSE_ACTION)) {
                @SuppressWarnings("unchecked") final T editedEntity = ((StandardEditor<T>) screen).getEditedEntity();
                addSystemUnit(editedEntity);
                serialTextField.setValue(null);
            }
        });
        screen.show();
    }

    private <T extends Unit> void addSystemUnit(T unit) {
        final SystemUnit systemUnit = dataContext.create(SystemUnit.class);
        systemUnit.setUnit(unit);
        systemUnit.setSystem(activity.getSystem());
        final UnitCondition unitCondition = unit.getUnitCondition();
        if (unitCondition != null)
            systemUnit.setCondition(unitCondition);
        final UnitOwner own = unit.getOwn();
        if (own != null)
            systemUnit.setOwner(own);

        systemUnit.setOrder(systemUnitsDc.getItems().size() + 1);

        systemUnitsDc.getMutableItems().add(systemUnit);
    }

    public void setUnitsActionsVisibility(boolean visibility) {
        unitsTableAdd.setVisible(false);
        unitsTableRemove.setVisible(visibility);
        createNewBtn.setVisible(visibility);
        serialTextField.setVisible(visibility);
        createNewAdditionalBtn.setVisible(visibility);
        editConditionColumn = visibility;
    }

    @Install(to = "unitsTable.condition", subject = "columnGenerator")
    private Component unitsTableConditionColumnGenerator(SystemUnit systemUnit) {
        if (editConditionColumn) {
            @SuppressWarnings("unchecked") final ComboBox<UnitCondition> lookupField = uiComponents.create(ComboBox.class);
            lookupField.setEditable(true);
            lookupField.setWidth("110px");
            lookupField.setValueSource((new ContainerValueSource<>(unitsTable.getInstanceContainer(systemUnit), "condition")));
            return lookupField;
        } else {
            return new Table.PlainTextCell(systemUnit.getCondition() == null ? "" : messages.getMessage(systemUnit.getCondition()));
        }
    }

    @Install(to = "unitsTable.owner", subject = "columnGenerator")
    private Component unitsTableOwnerColumnGenerator(SystemUnit systemUnit) {
        if (editConditionColumn) {
            @SuppressWarnings("unchecked") final ComboBox<UnitOwner> lookupField = uiComponents.create(ComboBox.class);
            lookupField.setEditable(true);
            lookupField.setWidth("130px");
            lookupField.setValueSource((new ContainerValueSource<>(unitsTable.getInstanceContainer(systemUnit), "owner")));
            return lookupField;
        } else {
            return new Table.PlainTextCell(messages.getMessage(systemUnit.getOwner()));
        }
    }

    @Install(to = "unitsTable.trial", subject = "columnGenerator")
    private Component unitsTableTrialColumnGenerator(SystemUnit systemUnit) {
        final CheckBox trialCheckBox = uiComponents.create(CheckBox.class);
        trialCheckBox.setWidth("20px");
        trialCheckBox.setValueSource(new ContainerValueSource<>(unitsTable.getInstanceContainer(systemUnit), "trial"));
        trialCheckBox.setEnabled(editConditionColumn);
        return trialCheckBox;
    }

    @Subscribe("unitsTable.edit")
    public void onUnitsTableEdit(Action.ActionPerformedEvent event) {
        final SystemUnit systemUnit = unitsTable.getSingleSelected();
        if (systemUnit != null) {
            final Screen editor = screenBuilders.editor(Unit.class, this)
                    .editEntity(systemUnit.getUnit())
                    .withParentDataContext(dataContext)
                    .build();

            editor.addAfterCloseListener(afterCloseEvent -> {
                if (WINDOW_COMMIT_AND_CLOSE_ACTION.equals(afterCloseEvent.getCloseAction())) {
                    //noinspection unchecked
                    systemUnit.setUnit(((StandardEditor<Unit>) editor).getEditedEntity());
                    systemUnitsDc.replaceItem(systemUnit);
                }
            });
            editor.show();
        }
    }

    private void createAdditionalCreateActions() {
        final List<CompletionToolType> completionToolTypes = dataManager.load(CompletionToolType.class)
                .query("order by e.name")
                .list();
        completionToolTypes.forEach(completionToolType -> {
            final BaseAction action = new BaseAction(completionToolType.getName() + "Action")
                    .withCaption(completionToolType.getName())
                    .withHandler(actionPerformedEvent -> {
                        performAction(UnitOther.class, unit -> {
                            unit.setCountry(activity.getCountry());
                            unit.setAdditionalType(completionToolType);
                        });
                    });
            createNewAdditionalBtn.addAction(action);
        });
    }

    @Subscribe("unitsTable.sortUp")
    public void onUnitsTableSortUp(Action.ActionPerformedEvent event) {
        final SystemUnit item = systemUnitsDc.getItem();

        checkEmptyOrder();

        final Integer currentNumber = item.getOrder();
        final Integer futureNumber = currentNumber == 1 ? 1 : currentNumber - 1;


        systemUnitsDc.getItems().stream()
                .filter(systemUnit -> futureNumber.equals(systemUnit.getOrder()))
                .findFirst()
                .ifPresent(systemUnit -> systemUnit.setOrder(currentNumber));

        item.setOrder(futureNumber);
        sortItems();

    }

    private void checkEmptyOrder() {
        final boolean emptyOrderExists = systemUnitsDc.getItems().stream()
                .anyMatch(systemUnit -> systemUnit.getOrder() == null);
        if (emptyOrderExists) {
            reorderAllUnits();
        }
    }

    private void reorderAllUnits() {
        int order = 0;
        for (SystemUnit systemUnit : systemUnitsDc.getItems()) {
            systemUnit.setOrder(++order);
        }
    }

    private void sortItems() {
        systemUnitsDc.getMutableItems().sort(Comparator.comparing(systemUnit ->
                systemUnit.getOrder() == null ? Integer.MAX_VALUE : systemUnit.getOrder()));
    }

    @Subscribe("unitsTable.sortDown")
    public void onUnitsTableSortDown(Action.ActionPerformedEvent event) {
        final SystemUnit item = systemUnitsDc.getItem();

        checkEmptyOrder();
        final int maxNumber = systemUnitsDc.getItems().size();
        final Integer currentNumber = item.getOrder();
        final Integer futureNumber = currentNumber == maxNumber ? maxNumber : currentNumber + 1;

        systemUnitsDc.getItems().stream()
                .filter(systemUnit -> futureNumber.equals(systemUnit.getOrder()))
                .findFirst()
                .ifPresent(systemUnit -> systemUnit.setOrder(currentNumber));

        item.setOrder(futureNumber);
        sortItems();
    }

    @Install(to = "unitsTable.remove", subject = "afterActionPerformedHandler")
    private void unitsTableRemoveAfterActionPerformedHandler(RemoveOperation.AfterActionPerformedEvent<SystemUnit> afterActionPerformedEvent) {
        reorderAllUnits();
    }


}