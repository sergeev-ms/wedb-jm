package com.borets.wedb.web.screens.reports.activitiescount;

import com.borets.wedb.beans.PivotSettings;
import com.borets.wedb.entity.activities.Activity;
import com.borets.wedb.screenoptions.ActivityBrowseOptions;
import com.borets.wedb.web.activities.activity.ActivityBrowse;
import com.haulmont.charts.gui.components.pivot.PivotTable;
import com.haulmont.charts.gui.components.pivot.PivotTableExtension;
import com.haulmont.charts.gui.data.DataItem;
import com.haulmont.charts.web.gui.components.pivottable.WebPivotTableExtension;
import com.haulmont.cuba.core.global.DataManager;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.component.Button;
import io.jmix.ui.screen.OpenMode;
import io.jmix.ui.screen.Screen;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;
import org.apache.commons.collections4.CollectionUtils;

import javax.inject.Inject;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@LoadDataBeforeShow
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

    private PivotTableExtension extension;

    @Subscribe
    public void onInit(InitEvent event) {
        extension = new WebPivotTableExtension(pivot);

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
                .view("activity-browse-view")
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