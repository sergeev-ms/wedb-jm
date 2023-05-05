package com.borets.wedb.web.activities.failure;

import com.borets.wedb.config.ExternalSystemsConfig;
import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.Employee;
import com.borets.wedb.entity.activities.ActivityFailure;
import com.borets.wedb.entity.enums.ActivityFailureReason;
import com.borets.wedb.entity.enums.ActivityFailureType;
import com.borets.wedb.entity.enums.ActivityType;
import com.borets.wedb.web.activities.activity.edit.ActivityEdit;
import com.borets.wedb.web.employee.EmployeeBrowse;
import com.haulmont.cuba.gui.components.*;
import com.haulmont.cuba.web.AppUI;
import io.jmix.ui.component.Button;
import io.jmix.ui.component.ComboBox;
import io.jmix.ui.component.EntityComboBox;
import io.jmix.ui.component.HasValue;
import io.jmix.ui.model.CollectionLoader;
import io.jmix.ui.navigation.Route;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;
import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

@Route(value = "failure")
@UiController("wedb$ActivityFailure.edit")
@UiDescriptor("activity-failure-edit.xml")
@EditedEntityContainer("activityDc")
public class ActivityFailureEdit extends ActivityEdit<ActivityFailure> {
    @Inject
    private CollectionLoader<Employee> employeesDl;

    @Inject
    private EntityComboBox<Employee> fsTechnicianField;
    @Inject
    private ComboBox<ActivityFailureReason> reasonField;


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

    @Subscribe("ehsSearchBtn")
    private void onEhsSearchBtnClick(Button.ClickEvent event) {
        final String linkTemplate = configuration.getConfig(ExternalSystemsConfig.class).getEhsSearchLink();
        final String link = String.format(linkTemplate, getEditedEntity().getEhsNumber());
        AppUI.getCurrent().getWebBrowserTools().showWebPage(link, null);
    }

    @Subscribe("typeRadioBG")
    public void onTypeRadioBGValueChange(HasValue.ValueChangeEvent<ActivityFailureType> event) {
        final ActivityFailureType type = event.getValue();
        if (type == null)
            return;
        switch (type) {
            case DWO: {
                if (event.isUserOriginated())
                    reasonField.setOptionsList(Arrays.stream(ActivityFailureReason.values())
                            .filter(activityFailureReason -> activityFailureReason.equals(ActivityFailureReason.CLIENT_DECISION) ||
                                    activityFailureReason.equals(ActivityFailureReason.MISS_RUN))
                            .collect(Collectors.toList()));
                if (event.isUserOriginated())
                    reasonField.setValue(ActivityFailureReason.CLIENT_DECISION);
            }
            break;
            case FAILURE: {
                reasonField.setOptionsList(Arrays.stream(ActivityFailureReason.values())
                        .filter(activityFailureReason -> !(activityFailureReason.equals(ActivityFailureReason.CLIENT_DECISION) ||
                                activityFailureReason.equals(ActivityFailureReason.MISS_RUN)))
                        .collect(Collectors.toList()));
                if (event.isUserOriginated())
                    reasonField.setValue(null);
                break;
            }
        }
    }

    @Override
    protected Set<ActivityType> getLookupTypeSet() {
        return Set.of(ActivityType.COMMISSIONING, ActivityType.STOP);
    }
}