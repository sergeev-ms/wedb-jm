package com.borets.wedb.web.installplan;

import com.borets.wedb.entity.InstallPlan;
import com.borets.wedb.entity.Oilfield;
import com.borets.wedb.entity.Well;
import com.borets.wedb.entity.activities.Activity;
import com.borets.wedb.entity.enums.ActivityType;
import com.borets.wedb.entity.enums.InstallPlanStatus;
import com.borets.wedb.entity.enums.InstallTypePlan;
import com.borets.wedb.entity.enums.UnitDriveType;
import com.borets.wedb.screenoptions.ActivityBrowseOptions;
import com.borets.wedb.web.activities.activity.ActivityBrowse;
import com.google.common.base.Strings;
import com.haulmont.cuba.gui.components.*;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.core.Messages;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.component.EntityPicker;
import io.jmix.ui.component.HasValue;
import io.jmix.ui.component.RadioButtonGroup;
import io.jmix.ui.component.TextField;
import io.jmix.ui.component.ValidationException;
import io.jmix.ui.model.DataContext;
import io.jmix.ui.model.InstanceContainer;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.Install;
import io.jmix.ui.screen.MessageBundle;
import io.jmix.ui.screen.OpenMode;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.Target;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;
import org.apache.groovy.util.Maps;

import javax.inject.Inject;
import java.util.Collections;
import java.util.Date;
import java.util.Map;
import java.util.StringJoiner;

@UiController("wedb_InstallPlan.edit")
@UiDescriptor("install-plan-edit.xml")
@EditedEntityContainer("installPlanDc")
@LoadDataBeforeShow
public class InstallPlanEdit extends StandardEditor<InstallPlan> {
    @Inject
    private MessageBundle messageBundle;
    @Inject
    private ScreenBuilders screenBuilders;
    @Inject
    private Messages messages;
    @Inject
    private RadioButtonGroup<UnitDriveType> driveTypeField;
    @Inject
    private EntityPicker<Activity> installField;
    @Inject
    private EntityPicker<Oilfield> oilfieldField;
    @Inject
    private TextField<String> wellNameField;

    private static final String EVENT_NAME_TEMPLATE = "%s, %s";
    private static final String EVENT_NAME_SURFACE_TEMPLATE = "%s, %s (%s)";
    private static final Map<InstallPlanStatus, String> STATUS_STYLE_MAP = Maps.of(
            InstallPlanStatus.DESIGN_IN_PROGRESS, "event-yellow",
            InstallPlanStatus.DESIGN_APPROVED, "event-red",
            InstallPlanStatus.EQ_ON_LOCATION, "event-blue",
            InstallPlanStatus.DONE, "event-green"
    );

    private static final Map<InstallTypePlan, String> TYPE_STYLE_MAP = Maps.of(
            InstallTypePlan.POOH, "event-italic"
    );

    @Install(to = "startDateField", subject = "validator")
    private void startDateFieldValidator(Date date) {
        if (date.compareTo(getEditedEntity().getEndDate()) > 0)
            throw new ValidationException(messageBundle.getMessage("dateValidationException"));
    }

    @Subscribe(target = Target.DATA_CONTEXT)
    private void onPreCommit(DataContext.PreCommitEvent event) {
        if (InstallTypePlan.SURFACE.equals(getEditedEntity().getInstallType()) ||
                InstallTypePlan.DOWNHOLE_AND_SURFACE.equals(getEditedEntity().getInstallType())) {
            getEditedEntity().setName(String.format(EVENT_NAME_SURFACE_TEMPLATE, getEditedEntity().getWellName()
                    , messages.getMessage(getEditedEntity().getInstallType())
                    , messages.getMessage(getEditedEntity().getDriveType())));
        } else getEditedEntity().setName(String.format(EVENT_NAME_TEMPLATE, getEditedEntity().getWellName()
                , messages.getMessage(getEditedEntity().getInstallType())));

        final String statusStyle = STATUS_STYLE_MAP.get(getEditedEntity().getStatus());
        final String typeStyle = TYPE_STYLE_MAP.get(getEditedEntity().getInstallType());
        final StringJoiner sj = new StringJoiner(" ");
        if (!Strings.isNullOrEmpty(statusStyle))
            sj.add(statusStyle);
        if (!Strings.isNullOrEmpty(typeStyle))
            sj.add(typeStyle);
        getEditedEntity().setStyleName(sj.toString());
    }

    @Subscribe("installTypeField")
    private void onInstallTypeValueChange(HasValue.ValueChangeEvent<InstallTypePlan> event) {
        final boolean isSurface = InstallTypePlan.SURFACE.equals(event.getValue())
                || InstallTypePlan.DOWNHOLE_AND_SURFACE.equals(event.getValue());
        driveTypeField.setVisible(isSurface);
    }

    @Subscribe("statusField")
    private void onStatusFieldValueChange(HasValue.ValueChangeEvent<InstallPlanStatus> event) {
        installField.setVisible(InstallPlanStatus.DONE.equals(event.getValue()));
    }

    @Subscribe("installField.lookupAction")
    private void onInstallFieldLookupAction(Action.ActionPerformedEvent event) {
        screenBuilders.lookup(installField)
                .withScreenClass(ActivityBrowse.class)
                .withOpenMode(OpenMode.DIALOG)
                .withOptions(new ActivityBrowseOptions()
                        .withWell(getEditedEntity().getWell())
                        .withLookupTypes(Collections.singleton(ActivityType.INSTALL)))
                .show();
    }

    @Subscribe(id = "installPlanDc", target = Target.DATA_CONTAINER)
    private void onInstallPlanDcItemPropertyChange(InstanceContainer.ItemPropertyChangeEvent<InstallPlan> event) {
        if ("well".equals(event.getProperty())) {
            final Well well = (Well) event.getValue();
            if (well != null) {
                getEditedEntity().setWellName(well.getWellName());
                getEditedEntity().setOilfield(well.getOilfield());
            } else {
                getEditedEntity().setWellName(null);
                getEditedEntity().setOilfield(null);
            }
        }
    }

    @Subscribe("wellField")
    private void onWellFieldValueChange(HasValue.ValueChangeEvent<Well> event) {
        wellNameField.setEditable(event.getValue() == null);
        oilfieldField.setEditable(event.getValue() == null);
    }

}