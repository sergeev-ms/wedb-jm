package com.borets.wedb.web.units.unit;

import com.borets.wedb.entity.TrackingUnit;
import com.borets.wedb.entity.activities.Activity;
import com.borets.wedb.entity.units.*;
import com.borets.wedb.screenoptions.ActivityBrowseOptions;
import com.borets.wedb.web.activities.activity.ActivityBrowse;
import com.haulmont.cuba.core.global.DataManager;
import com.haulmont.cuba.gui.components.Action;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.core.Metadata;
import io.jmix.core.common.util.ParamsMap;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.component.GroupTable;
import io.jmix.ui.model.CollectionContainer;
import io.jmix.ui.model.CollectionLoader;
import io.jmix.ui.screen.DialogMode;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.MapScreenOptions;
import io.jmix.ui.screen.OpenMode;
import io.jmix.ui.screen.ScreenOptions;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;
import java.util.List;
import java.util.Map;

@DialogMode(resizable = true, width = "1024", height = "768")
@UiController("wedb$Unit.browse")
@UiDescriptor("unit-browse.xml")
@LookupComponent("unitsTable")
@LoadDataBeforeShow
public class UnitBrowse extends StandardLookup<Unit> {
    @Inject
    private ScreenBuilders screenBuilders;
    @Inject
    private Metadata metadata;
    @Inject
    private DataManager dataManager;
    @Inject
    private CollectionContainer<Unit> unitsDc;
    @Inject
    private CollectionLoader<Unit> unitsDl;
    @Inject
    private GroupTable<Unit> unitsTable;

    private List<Unit> units;

    public void setUnits(List<Unit> units) {
        this.units = units;
    }

    @SuppressWarnings("unchecked")
    @Subscribe
    public void onInit(InitEvent event) {
        final ScreenOptions options = event.getOptions();
        if (options instanceof MapScreenOptions) {
            final Map<String, Object> params = ((MapScreenOptions) options).getParams();
            final List<Unit> units = ((List<Unit>) params.get("units"));
            if (units != null)
                this.units = units;
        }
    }


    @Subscribe
    private void onBeforeShow(BeforeShowEvent event) {
        if (this.units != null)
            unitsDl.setLoadDelegate(unitLoadContext -> this.units);
        unitsDl.load();
    }

    @Subscribe("createNewBtn.newCableBtn")
    private void onCreateNewBtnNewCableBtn(Action.ActionPerformedEvent event) {
        newUnit(UnitCable.class);
    }

    @Subscribe("createNewBtn.newMleBtn")
    private void onCreateNewBtnNewMleBtn(Action.ActionPerformedEvent event) {
        newUnit(UnitMLE.class);
    }

    @Subscribe("createNewBtn.newBoltOnDhBtn")
    private void onCreateNewBtnNewBoltOnDhBtn(Action.ActionPerformedEvent event) {
        newUnit(UnitBoltDischargeHead.class);
    }

    @Subscribe("createNewBtn.newPumpBtn")
    private void onCreateNewBtnNewPumpBtn(Action.ActionPerformedEvent event) {
        newUnit(UnitPump.class);
    }

    @Subscribe("createNewBtn.newGSBtn")
    private void onCreateNewBtnNewGSBtn(Action.ActionPerformedEvent event) {
        newUnit(UnitGS.class);
    }

    @Subscribe("createNewBtn.newGHBtn")
    private void onCreateNewBtnNewGHBtn(Action.ActionPerformedEvent event) {
        newUnit(UnitGH.class);
    }

    @Subscribe("createNewBtn.newGCBtn")
    private void onCreateNewBtnNewGCBtn(Action.ActionPerformedEvent event) {
        newUnit(UnitGC.class);
    }

    @Subscribe("createNewBtn.newBoltOnIntakeBtn")
    private void onCreateNewBtnNewBoltOnIntakeBtn(Action.ActionPerformedEvent event) {
        newUnit(UnitBoltIntake.class);
    }

    @Subscribe("createNewBtn.newMotorSealBtn")
    private void onCreateNewBtnNewMotorSealBtn(Action.ActionPerformedEvent event) {
        newUnit(UnitMotorSeal.class);
    }

    @Subscribe("createNewBtn.newMotorBtn")
    private void onCreateNewBtnNewMotorBtn(Action.ActionPerformedEvent event) {
        newUnit(UnitMotor.class);
    }

    @Subscribe("createNewBtn.newSensorBtn")
    private void onCreateNewBtnNewSensorBtn(Action.ActionPerformedEvent event) {
        newUnit(UnitSensor.class);
    }

    @Subscribe("createNewBtn.newDriveBtn")
    private void onCreateNewBtnNewDriveBtn(Action.ActionPerformedEvent event) {
        newUnit(UnitDrive.class);
    }

    private <T extends Unit> void newUnit(Class<T> entityClass) {
        screenBuilders.editor(unitsTable)
                .newEntity(metadata.create(entityClass))
                .build()
                .show();
    }

    @Subscribe("unitsTable.usage")
    private void onUnitsTableUsage(Action.ActionPerformedEvent event) {
        final List<Activity> activities = dataManager.load(Activity.class)
                .query("select e from wedb$Activity e" +
                        " join e.system.systemUnits su" +
                        " where su.unit = :value")
                .view("activity-browse-view")
                .setParameters(ParamsMap.of("value", unitsDc.getItem()))
                .list();

        screenBuilders.lookup(Activity.class, this)
                .withScreenClass(ActivityBrowse.class)
                .withOpenMode(OpenMode.NEW_TAB)
                .withOptions(new ActivityBrowseOptions()
                        .withLoadDelegate(activityLoadContext -> activities))
                .show();
    }

    @Subscribe("unitsTable.newTrackingAction")
    private void onUnitsTableNewTrackingAction(Action.ActionPerformedEvent event) {
        screenBuilders.editor(TrackingUnit.class, this)
                .newEntity()
                .withInitializer(trackingUnit -> trackingUnit.setUnit(unitsDc.getItem()))
                .show();
    }


}