package com.borets.wedb.screen.wells.well;

import com.borets.wedb.entity.RequestEditWell;
import com.borets.wedb.entity.Well;
import com.borets.wedb.entity.activities.*;
import com.borets.wedb.entity.enums.WellRemovalReason;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.action.Action;
import io.jmix.ui.component.Button;
import io.jmix.ui.component.ComboBox;
import io.jmix.ui.component.DateField;
import io.jmix.ui.model.InstanceLoader;
import io.jmix.ui.navigation.Route;
import io.jmix.ui.screen.*;
import org.springframework.beans.factory.annotation.Autowired;

import javax.inject.Inject;
import java.util.Date;

@UiController("wedb$Well.edit")
@UiDescriptor("well-edit.xml")
@EditedEntityContainer("wellDc")
@Route(value = "wells/edit", parentPrefix = "wells")
public class WellEdit extends StandardEditor<Well> {
    @Inject
    private ScreenBuilders screenBuilders;

    @Autowired
    private InstanceLoader<Well> wellDl;

    @Inject
    private DateField<Date> removalDateField;
    @Inject
    private ComboBox<WellRemovalReason> removalReasonField;


    @Subscribe
    private void onBeforeShow(BeforeShowEvent event) {
        //Загрузка перенесена сюда, поскольку при открытии по ссылке данные еще не перезагружены с edit-view
        wellDl.load();
        initFields();
    }

    private void initFields() {
        removalDateField.setVisible(getEditedEntity().getRemovalDate() != null);
        removalReasonField.setVisible(getEditedEntity().getRemovalDate() != null);
    }

    private <T extends Activity> void createActivity(Class<T> activityClass) {
        screenBuilders.editor(activityClass, this)
                .newEntity()
                .withInitializer(activity -> activity.setWell(getEditedEntity()))
                .build()
                .show();
    }

    @Subscribe("newActivityBtn.newInstallActivity")
    private void onNewActivityBtnNewInstallActivity(Action.ActionPerformedEvent event) {
        createActivity(ActivityInstall.class);
    }

    @Subscribe("newActivityBtn.newCommissioningActivity")
    private void onNewActivityBtnNewCommissioningActivity(Action.ActionPerformedEvent event) {
        createActivity(ActivityCommissioning.class);
    }

    @Subscribe("newActivityBtn.newFailureActivity")
    private void onNewActivityBtnNewFailureActivity(Action.ActionPerformedEvent event) {
        createActivity(ActivityFailure.class);
    }

    @Subscribe("newActivityBtn.newPullActivity")
    private void onNewActivityBtnNewPullActivity(Action.ActionPerformedEvent event) {
        createActivity(ActivityPull.class);
    }

    @Subscribe("newActivityBtn.newTestingActivity")
    private void onNewActivityBtnNewTestingActivity(Action.ActionPerformedEvent event) {
        createActivity(ActivityTesting.class);
    }

    @Subscribe("newActivityBtn.newDifaActivity")
    private void onNewActivityBtnNewDifaActivity(Action.ActionPerformedEvent event) {
        createActivity(ActivityDIFA.class);
    }

    @Subscribe("newActivityBtn.newOutActivity")
    private void onNewActivityBtnNewOutActivity(Action.ActionPerformedEvent event) {
        createActivity(ActivityOut.class);
    }

    @Subscribe("editRequestBtn")
    private void onEditRequestBtnClick(Button.ClickEvent event) {
        screenBuilders.editor(RequestEditWell.class, this)
                .withInitializer(request -> request.setWellToEdit(getEditedEntity()))
                .build()
                .show();
    }
}