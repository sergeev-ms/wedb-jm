package com.borets.wedb.web.activities.activity;

import com.borets.wedb.entity.CompletionTool;
import com.borets.wedb.entity.WellCasingDetail;
import com.borets.wedb.entity.WellGeologyFluid;
import com.borets.wedb.entity.WellTubingDetail;
import com.borets.wedb.entity.activities.*;
import com.borets.wedb.entity.system.System;
import com.borets.wedb.entity.system.SystemUnit;
import com.borets.wedb.screenoptions.ActivityBrowseOptions;
import io.jmix.core.DataManager;
import io.jmix.core.LoadContext;
import io.jmix.core.Metadata;
import io.jmix.core.entity.EntityValues;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.action.Action;
import io.jmix.ui.component.Filter;
import io.jmix.ui.component.GroupTable;
import io.jmix.ui.model.CollectionLoader;
import io.jmix.ui.screen.*;
import org.springframework.beans.factory.annotation.Autowired;

import javax.inject.Inject;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

@DialogMode(resizable = true, width = "1024", height = "768")
@UiController("wedb$Activity.browse")
@UiDescriptor("activity-browse.xml")
@LookupComponent("activitiesTable")
public class ActivityBrowse extends StandardLookup<Activity> {
    @Inject
    private Metadata metadata;
    @Inject
    private ScreenBuilders screenBuilders;

    @Inject
    private CollectionLoader<Activity> activitiesDl;

    @Inject
    private GroupTable<Activity> activitiesTable;
    @Inject
    private Filter filter;
    @Autowired
    private DataManager dataManager;

    private <T extends Activity> void createActivity(Class<T> activityClass) {
        screenBuilders.editor(activitiesTable)
                .newEntity(metadata.create(activityClass))
                .withListComponent(activitiesTable)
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

    @Subscribe
    public void onAfterInit(AfterInitEvent event) {
        if (event.getOptions() instanceof ActivityBrowseOptions) {
            final ActivityBrowseOptions options = (ActivityBrowseOptions) event.getOptions();
            final Function<LoadContext<Activity>, List<Activity>> loadDelegate = options.getLoadDelegate();
            if (loadDelegate != null) {
                activitiesDl.setLoadDelegate(loadDelegate);
                filter.setVisible(false);
            }
            if (options.getWell() != null) activitiesDl.setParameter("well", options.getWell());
            if (options.getLookupTypes() != null) activitiesDl.setParameter("types", options.getLookupTypes());
        }
        activitiesDl.load();
    }

//    @Subscribe("activitiesTable.processHistory")
//    private void onActivitiesTableProcessHistory(Action.ActionPerformedEvent event) {
//        final ProcTaskBrowse taskBrowse = screenBuilders.lookup(ProcTask.class, this)
//                .withScreenClass(ProcTaskBrowse.class)
//                .withLaunchMode(OpenMode.DIALOG)
//                .build();
//        taskBrowse.setEntity(activitiesTable.getSingleSelected());
//        taskBrowse.show();
//    }

    @Install(to = "activitiesTable.copyInstall", subject = "enabledRule")
    private boolean activitiesTableCopyInstallEnabledRule() {
        return activitiesTable.getSingleSelected() instanceof ActivityInstall;
    }

    @Subscribe("activitiesTable.copyInstall")
    public void onActivitiesTableCopyInstall(Action.ActionPerformedEvent event) {
        Activity activity = activitiesTable.getSingleSelected();
        if (activity instanceof ActivityInstall) {
            activity = dataManager.load(Activity.class)
                    .id(activity.getId())
                    .fetchPlan("activity-edit-view")
                    .one();
            final ActivityInstall copy = copyActivity((ActivityInstall) activity);
            screenBuilders.editor(activitiesTable)
                    .newEntity(copy)
                    .show();
        }
    }

    private ActivityInstall copyActivity(ActivityInstall source) {
        final List<String> copyProperties = List.of("country", "well", "customer", "contractType", "contract", "serviceFacility",
                "comments", "completion", "targetRunLife", "settingDepth", "deviationSettingDepth", "appEngineer", "npt");
        final ActivityInstall destination = metadata.create(ActivityInstall.class);
        copyProperties.forEach(property ->
                EntityValues.setValue(destination, property, EntityValues.getValue(source, property)));

        WellGeologyFluid.getPropertiesList().forEach(property ->
                EntityValues.setValue(destination.getGeologyFluid(), property, EntityValues.getValue(source.getGeologyFluid(), property)));


        destination.getGeologyFluid().setCasingDetails(getCopyOfCasingDetails(source.getGeologyFluid().getCasingDetails()));
        destination.getGeologyFluid().setTubingDetails(getCopyOfTubingDetails(source.getGeologyFluid().getTubingDetails()));

        destination.setSystem(copySystem(source.getSystem()));

        return destination;
    }

    private System copySystem(System source) {
        final System destination = metadata.create(System.class);
        destination.setSystemUnits(copySystemUnits(source.getSystemUnits(), destination));
        destination.setCompletionTools(copyCompletionTools(source.getCompletionTools(), destination));
        return destination;
    }

    private List<SystemUnit> copySystemUnits(List<SystemUnit> sourceList, System destinationSystem) {
        return sourceList.stream()
                .map(sourceSu -> {
                    final List<String> copyProperties = List.of("unit", "condition", "owner", "trial");
                    final SystemUnit destination = metadata.create(SystemUnit.class);
                    destination.setSystem(destinationSystem);
                    copyProperties.forEach(property ->
                            EntityValues.setValue(destination, property, EntityValues.getValue(sourceSu, property)));
                    return destination;
                })
                .collect(Collectors.toList());
    }

    private List<CompletionTool> copyCompletionTools(List<CompletionTool> sourceList, System destinationSystem) {
        return sourceList.stream()
                .map(sourceCt -> {
                    final List<String> copyProperties = List.of("type", "manufacturer", "info");
                    final CompletionTool destinationCt = metadata.create(CompletionTool.class);
                    destinationCt.setSystem(destinationSystem);
                    copyProperties.forEach(property ->
                            EntityValues.setValue(destinationCt, property, EntityValues.getValue(sourceCt, property)));
                    return destinationCt;
                })
                .collect(Collectors.toList());
    }

    private List<WellCasingDetail> getCopyOfCasingDetails(List<WellCasingDetail> sourceCasingDetails) {
        return sourceCasingDetails.stream().map(sourceCasingDetail -> {
                    final WellCasingDetail casingDetail = metadata.create(WellCasingDetail.class);
                    casingDetail.setOrder(sourceCasingDetail.getOrder());
                    casingDetail.setCasingSize(sourceCasingDetail.getCasingSize());
                    casingDetail.setCasingWeight(sourceCasingDetail.getCasingWeight());
                    casingDetail.setCasingLength(sourceCasingDetail.getCasingLength());
                    return casingDetail;
                })
                .collect(Collectors.toList());
    }

    private List<WellTubingDetail> getCopyOfTubingDetails(List<WellTubingDetail> sourceTubingDetails) {
        return sourceTubingDetails.stream().map(sourceTubingDetail -> {
                    final WellTubingDetail tubingDetail = metadata.create(WellTubingDetail.class);
                    tubingDetail.setOrder(sourceTubingDetail.getOrder());
                    tubingDetail.setTubeSize(sourceTubingDetail.getTubeSize());
                    tubingDetail.setTubeLength(sourceTubingDetail.getTubeLength());
                    return tubingDetail;
                })
                .collect(Collectors.toList());
    }
}