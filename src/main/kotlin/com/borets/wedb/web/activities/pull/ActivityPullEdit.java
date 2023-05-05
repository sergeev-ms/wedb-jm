package com.borets.wedb.web.activities.pull;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.Employee;
import com.borets.wedb.entity.activities.Activity;
import com.borets.wedb.entity.activities.ActivityFailure;
import com.borets.wedb.entity.activities.ActivityPull;
import com.borets.wedb.entity.enums.ActivityPullReason;
import com.borets.wedb.entity.enums.ActivityStatus;
import com.borets.wedb.entity.enums.ActivityType;
import com.borets.wedb.entity.enums.UnitVisualCheck;
import com.borets.wedb.entity.system.SystemUnit;
import com.borets.wedb.web.activities.activity.edit.ActivityEdit;
import com.borets.wedb.web.employee.EmployeeBrowse;
import com.haulmont.cuba.core.global.PersistenceHelper;
import com.haulmont.cuba.gui.components.*;
import io.jmix.core.Messages;
import io.jmix.ui.UiComponents;
import io.jmix.ui.component.ComboBox;
import io.jmix.ui.component.EntityComboBox;
import io.jmix.ui.component.HasValue;
import io.jmix.ui.component.LinkButton;
import io.jmix.ui.component.Table;
import io.jmix.ui.component.data.value.ContainerValueSource;
import io.jmix.ui.model.CollectionLoader;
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

@Route(value = "pull")
@UiController("wedb$ActivityPull.edit")
@UiDescriptor("activity-pull-edit.xml")
@EditedEntityContainer("activityDc")
public class ActivityPullEdit extends ActivityEdit<ActivityPull> {
    @Inject
    private UiComponents uiComponents;
    @Inject
    private Messages messages;
    @Inject
    private CollectionLoader<Employee> employeesDl;

    @Named("unitsFragment.unitsTable")
    private Table<SystemUnit> unitsTable;

    @Inject
    private EntityComboBox<Employee> fsTechnicianField;
    @Inject
    private LinkButton addCrewMemberBtn;

    @Override
    protected void onAfterInit(AfterInitEvent event) {
        super.onAfterInit(event);
        super.initAddRepresentativeCaption();
        super.initAddRepresentativeBtn();
        super.initPrintReportBtn();
        super.initAddCrewMemberBtn(addCrewMemberBtn);
    }

    @Override
    public void onBeforeShow(BeforeShowEvent event) {
        super.onBeforeShow(event);

        final Activity prevActivity = getEditedEntity().getPrevActivity();
        if (PersistenceHelper.isNew(getEditedEntity())) {
            //Fill-in from ActivitySet
            setPullReason(prevActivity);
        }

        unitsTable.addGeneratedColumn("visualCheckColumn", systemUnit -> {
            if (ActivityStatus.EDITING.equals(getEditedEntity().getState())) {
                @SuppressWarnings("unchecked") final ComboBox<UnitVisualCheck> lookupField = uiComponents.create(ComboBox.class);
                lookupField.setEditable(true);
                lookupField.setWidthFull();
                lookupField.setValueSource((new ContainerValueSource<>(unitsTable.getInstanceContainer(systemUnit), "visualCheck")));
                return lookupField;
            } else {
                return new Table.PlainTextCell(systemUnit.getVisualCheck() == null ? "" : messages.getMessage(systemUnit.getVisualCheck()));
            }
        });
        unitsTable.getColumn("visualCheckColumn").setCaption(messages.getMessage(SystemUnit.class, "SystemUnit.visualCheck"));
    }

    @Override
    protected void onCountryFieldValueChange(HasValue.ValueChangeEvent<CountryExt> event) {
        super.onCountryFieldValueChange(event);
        if (event.getValue() != null) {
            employeesDl.setParameter("country", event.getValue());
        }
        employeesDl.load();
    }

    @Subscribe("fsTechnicianField.lookup")
    private void onFsTechnicianLPFLookup(Action.ActionPerformedEvent event) {
        final EmployeeBrowse employeeBrowse = screenBuilders.lookup(fsTechnicianField)
                .withScreenClass(EmployeeBrowse.class)
                .build();
        employeeBrowse.setCountry(getEditedEntity().getCountry());
        employeeBrowse.show();
    }

    @Subscribe(id = "activityDc", target = Target.DATA_CONTAINER)
    private void onActivityDcItemPropertyChange(InstanceContainer.ItemPropertyChangeEvent<ActivityPull> event) {
        if (!PersistenceHelper.isNew(getEditedEntity()) || !"prevActivity".equals(event.getProperty()) || event.getValue() == null)
            return;
        final Activity activity = (Activity) event.getValue();
        setPullReason(activity);
    }

    @Override
    protected Set<ActivityType> getLookupTypeSet() {
        return Set.of(ActivityType.INSTALL, ActivityType.COMMISSIONING, ActivityType.FAILURE);
    }

    private void setPullReason(Activity activity) {
        if (activity instanceof ActivityFailure) {
            final Integer enumId = ((ActivityFailure) activity).getReason().getId();
            getEditedEntity().setPullReason(ActivityPullReason.fromId(enumId));
        }
    }
}