package com.borets.wedb.web.activities.difa;

import com.borets.wedb.config.ExternalSystemsConfig;
import com.borets.wedb.entity.activities.ActivityDIFA;
import com.borets.wedb.entity.enums.ActivityStatus;
import com.borets.wedb.entity.enums.ActivityType;
import com.borets.wedb.entity.system.SystemUnit;
import com.borets.wedb.web.activities.activity.edit.ActivityEdit;
import com.haulmont.cuba.gui.screen.*;
import com.haulmont.cuba.web.AppUI;
import io.jmix.core.Messages;
import io.jmix.ui.UiComponents;
import io.jmix.ui.component.Button;
import io.jmix.ui.component.CheckBox;
import io.jmix.ui.component.TabSheet;
import io.jmix.ui.component.Table;
import io.jmix.ui.component.data.value.ContainerValueSource;
import io.jmix.ui.model.CollectionPropertyContainer;
import io.jmix.ui.model.InstanceContainer;
import io.jmix.ui.navigation.Route;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.Target;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;
import javax.inject.Named;
import java.util.Set;

@Route(value = "difa")
@UiController("wedb$ActivityDIFA.edit")
@UiDescriptor("activity-difa-edit.xml")
@EditedEntityContainer("activityDc")
@LoadDataBeforeShow
public class ActivityDIFAEdit extends ActivityEdit<ActivityDIFA> {
    @Inject
    private UiComponents uiComponents;
    @Inject
    private Messages messages;

    @Inject
    private CollectionPropertyContainer<SystemUnit> systemUnitsDc;

    @Inject
    private TabSheet tabSheet;
    @Named("unitsTable")
    private Table<SystemUnit> unitsTable;


    @Override
    public void onBeforeShow(BeforeShowEvent event) {
        super.onBeforeShow(event);

        tabSheet.getTab("unitTab").setVisible(false);

        final boolean isEditing = ActivityStatus.EDITING.equals(getEditedEntity().getState());
        unitsTable.addGeneratedColumn("dismantledColumn", systemUnit -> {
            final CheckBox checkBox = uiComponents.create(CheckBox.class);
            checkBox.setEditable(isEditing);
            checkBox.setEnabled(!systemUnit.getFailed());
            checkBox.setWidthAuto();
            checkBox.setValueSource((new ContainerValueSource<>(unitsTable.getInstanceContainer(systemUnit), "dismantled")));
            return checkBox;
        });
        unitsTable.getColumn("dismantledColumn").setCaption(messages.getMessage(SystemUnit.class, "SystemUnit.dismantled"));

        unitsTable.addGeneratedColumn("failedColumn", systemUnit -> {
            final CheckBox checkBox = uiComponents.create(CheckBox.class);
            checkBox.setEditable(isEditing);
            checkBox.setEnabled(!systemUnit.getFirstFailed());
            checkBox.setWidthAuto();
            checkBox.setValueSource((new ContainerValueSource<>(unitsTable.getInstanceContainer(systemUnit), "failed")));
            return checkBox;
        });
        unitsTable.getColumn("failedColumn").setCaption(messages.getMessage(SystemUnit.class, "SystemUnit.failed"));

        unitsTable.addGeneratedColumn("firstFailedColumn", systemUnit -> {
            final CheckBox checkBox = uiComponents.create(CheckBox.class);
            checkBox.setEditable(isEditing);
            checkBox.setWidthAuto();
            checkBox.setValueSource((new ContainerValueSource<>(unitsTable.getInstanceContainer(systemUnit), "firstFailed")));
            return checkBox;
        });
        unitsTable.getColumn("firstFailedColumn").setCaption(messages.getMessage(SystemUnit.class, "SystemUnit.firstFailed"));
    }


    @Subscribe(id = "activityDc", target = Target.DATA_CONTAINER)
    private void onActivityDcItemPropertyChange(InstanceContainer.ItemPropertyChangeEvent<ActivityDIFA> event) {
        final String property = event.getProperty();
        if (event.getValue() != null && "unit".equals(property) && event.getValue() != event.getPrevValue()) {
            systemUnitsDc.getItems().stream()
                    .filter(systemUnit -> systemUnit.getUnit().equals(event.getValue()))
                    .findFirst()
                    .ifPresent(systemUnit -> systemUnitsDc.getDisconnectedItems().add(systemUnit));
        }
    }

    @Subscribe(id = "systemUnitsDc", target = Target.DATA_CONTAINER)
    public void onSystemUnitsDcItemPropertyChange(InstanceContainer.ItemPropertyChangeEvent<SystemUnit> event) {
        if (event.getValue() != null && "failed".equals(event.getProperty()) && ((boolean) event.getValue())) {
            event.getItem().setDismantled(true);
            unitsTable.repaint();
        }
        if (event.getValue() != null && "firstFailed".equals(event.getProperty()) && ((boolean) event.getValue())) {
            event.getItem().setDismantled(true);
            event.getItem().setFailed(true);

            systemUnitsDc.getItems().forEach(systemUnit -> {
                if (!systemUnit.equals(event.getItem()))
                    systemUnit.setFirstFailed(false);
            });

            unitsTable.repaint();
        }
    }

    @Subscribe("ehsSearchBtn")
    private void onEhsSearchBtnClick(Button.ClickEvent event) {
        final String linkTemplate = configuration.getConfig(ExternalSystemsConfig.class).getEhsSearchLink();
        final String link = String.format(linkTemplate, getEditedEntity().getEhsNumber());
        AppUI.getCurrent().getWebBrowserTools().showWebPage(link, null);
    }

    @Override
    protected Set<ActivityType> getLookupTypeSet() {
        return Set.of(ActivityType.PULL);
    }
}