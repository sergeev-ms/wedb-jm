package com.borets.wedb.web.screens.reports.activitiescount;

import com.borets.wedb.beans.PivotSettings;
import com.borets.wedb.entity.activities.Activity;
import com.borets.wedb.screenoptions.ActivityBrowseOptions;
import com.borets.wedb.web.activities.activity.ActivityBrowse;
import com.haulmont.cuba.core.global.DataManager;
import io.jmix.pivottable.component.PivotTable;
import io.jmix.pivottable.component.PivotTableExtension;
import io.jmix.pivottable.component.impl.PivotExcelExporter;
import io.jmix.pivottable.component.impl.PivotTableExtensionImpl;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.component.Button;
import io.jmix.ui.data.DataItem;
import io.jmix.ui.screen.*;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.ObjectProvider;

import javax.inject.Inject;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@UiController("wedb_PivotActivitiesCount")
@UiDescriptor("pivot-activities-count.xml")
public class PivotActivitiesCount extends Screen {
    @Inject
    private DataManager dataManager;
    @Inject
    private ScreenBuilders screenBuilders;
    @Inject
    private PivotSettings pivotSettings;

    @Inject
    private PivotTable pivot;

    @Inject
    protected ObjectProvider<PivotExcelExporter> excelExporterObjectProvider;

    private PivotTableExtension extension;

    @Subscribe
    public void onInit(InitEvent event) {
        extension = new PivotTableExtensionImpl(pivot, excelExporterObjectProvider.getObject());

        pivotSettings.applyPivotSettings(pivot);
    }

    @Subscribe
    public void onBeforeClose(BeforeCloseEvent event) {
        pivotSettings.savePivotSettings(pivot);
    }

    @Subscribe("pivot")
    public void onPivotCellClick(PivotTable.CellClickEvent event) {
        final List<DataItem> dataItems = event.getUsedDataItems();
        if (CollectionUtils.isEmpty(dataItems))
            return;
        final List<UUID> activitiesIds = dataItems.stream()
                .map(dataItem -> ((UUID) dataItem.getValue("id")))
                .collect(Collectors.toList());
        final List<Activity> activities = dataManager.load(Activity.class)
                .ids(activitiesIds)
                .fetchPlan("activity-browse-view")
                .list();
        screenBuilders.lookup(Activity.class, this)
                .withScreenClass(ActivityBrowse.class)
                .withOpenMode(OpenMode.DIALOG)
                .withOptions(new ActivityBrowseOptions()
                        .withLoadDelegate(activityLoadContext -> activities))
                .show();
    }

    @Subscribe("excelAction")
    public void onExcelActionClick(Button.ClickEvent event) {
        extension.exportTableToXls();
    }
}