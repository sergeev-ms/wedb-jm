package com.borets.wedb.web.activities.testing;

import com.borets.wedb.entity.activities.ActivityTesting;
import com.borets.wedb.entity.enums.ActivityStatus;
import com.borets.wedb.entity.enums.ActivityType;
import com.borets.wedb.entity.enums.UnitVisualCheck;
import com.borets.wedb.entity.system.SystemUnit;
import com.borets.wedb.web.activities.activity.edit.ActivityEdit;
import com.borets.wedb.web.screens.system.systemunit.SystemUnitLookup;
import com.haulmont.cuba.gui.components.Action;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.core.Messages;
import io.jmix.core.common.util.ParamsMap;
import io.jmix.ui.UiComponents;
import io.jmix.ui.action.list.AddAction;
import io.jmix.ui.action.list.ExcludeAction;
import io.jmix.ui.component.ComboBox;
import io.jmix.ui.component.Table;
import io.jmix.ui.component.data.value.ContainerValueSource;
import io.jmix.ui.model.CollectionPropertyContainer;
import io.jmix.ui.navigation.Route;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.MapScreenOptions;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;
import javax.inject.Named;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Route(value = "testing")
@UiController("wedb$ActivityTesting.edit")
@UiDescriptor("activity-testing-edit.xml")
@EditedEntityContainer("activityDc")
@LoadDataBeforeShow
public class ActivityTestingEdit extends ActivityEdit<ActivityTesting> {
    @Inject
    private UiComponents uiComponents;
    @Inject
    private Messages messages;

    @Inject
    private CollectionPropertyContainer<SystemUnit> systemUnitsDc;

    @Named("unitsTable")
    private Table<SystemUnit> unitsTable;
    @Named("unitsTable.exclude")
    private ExcludeAction<SystemUnit> unitsTableExclude;
    @Named("unitsTable.add")
    private AddAction<SystemUnit> unitsTableAdd;

    @Override
    public void onBeforeShow(BeforeShowEvent event) {
        super.onBeforeShow(event);

        final boolean isEditing = ActivityStatus.EDITING.equals(getEditedEntity().getState());
        unitsTableExclude.setVisible(isEditing);
        unitsTableAdd.setVisible(isEditing);

        unitsTable.addGeneratedColumn("testingResultColumn", systemUnit -> {
            if (ActivityStatus.EDITING.equals(getEditedEntity().getState())) {
                @SuppressWarnings("unchecked") final ComboBox<UnitVisualCheck> lookupField = uiComponents.create(ComboBox.class);
                lookupField.setEditable(true);
                lookupField.setWidthFull();
                lookupField.setValueSource((new ContainerValueSource<>(unitsTable.getInstanceContainer(systemUnit), "testingResult")));
                return lookupField;
            } else {
                return new Table.PlainTextCell(systemUnit.getTestingResult() == null ? "" : messages.getMessage(systemUnit.getTestingResult()));
            }
        });
        unitsTable.getColumn("testingResultColumn").setCaption(messages.getMessage(SystemUnit.class, "SystemUnit.testingResult"));
    }

    @Override
    protected void onAfterShow(AfterShowEvent event) {
        super.onAfterShow(event);

        final List<SystemUnit> disconnectedItems = systemUnitsDc.getDisconnectedItems();
        final List<SystemUnit> notTestedUnitList = disconnectedItems.stream()
                .filter(systemUnit -> systemUnit.getTestingResult() == null)
                .collect(Collectors.toList());
        notTestedUnitList.forEach(disconnectedItems::remove);
    }

    @Subscribe("unitsTable.add")
    private void onUnitsTableAddAction(Action.ActionPerformedEvent event) {
        final List<SystemUnit> notTestedSystemUnits = getEditedEntity().getSystem().getSystemUnits();

        notTestedSystemUnits.removeAll(systemUnitsDc.getDisconnectedItems());

        screenBuilders.lookup(SystemUnit.class, this)
                .withScreenClass(SystemUnitLookup.class)
                .withOptions(new MapScreenOptions(ParamsMap.of("systemUnits", notTestedSystemUnits)))
                .withSelectHandler(systemUnits ->
                        systemUnits.forEach(systemUnit -> systemUnitsDc.getDisconnectedItems().add(systemUnit)))
                .show();
    }

    @Subscribe("unitsTable.exclude")
    public void onUnitsTableExclude(Action.ActionPerformedEvent event) {
        final List<SystemUnit> disconnectedItems = systemUnitsDc.getDisconnectedItems();
        unitsTable.getSelected().forEach(systemUnit -> {
            systemUnit.setIsTested(false);
            systemUnit.setTestingResult(null);
            disconnectedItems.remove(systemUnit);
        });

    }

    @Override
    protected Set<ActivityType> getLookupTypeSet() {
        return Set.of(ActivityType.PULL);
    }
}