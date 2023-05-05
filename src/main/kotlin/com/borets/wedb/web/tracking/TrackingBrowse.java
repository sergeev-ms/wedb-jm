package com.borets.wedb.web.tracking;

import com.borets.wedb.entity.Tracking;
import com.borets.wedb.entity.TrackingPart;
import com.borets.wedb.entity.TrackingUnit;
import com.haulmont.cuba.gui.components.Action;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.core.Metadata;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.component.GroupTable;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;

@UiController("wedb_Tracking.browse")
@UiDescriptor("tracking-browse.xml")
@LookupComponent("trackingsTable")
@LoadDataBeforeShow
public class TrackingBrowse extends StandardLookup<Tracking> {
    @Inject
    private ScreenBuilders screenBuilders;
    @Inject
    private GroupTable<Tracking> trackingsTable;
    @Inject
    private Metadata metadata;

    @Subscribe("createTrace.partBtn")
    private void onCreateTracePartBtn(Action.ActionPerformedEvent event) {
        screenBuilders.editor(trackingsTable)
                .newEntity(metadata.create(TrackingPart.class))
                .show();
    }

    @Subscribe("createTrace.unitBtn")
    private void onCreateTraceUnitBtn(Action.ActionPerformedEvent event) {
        screenBuilders.editor(trackingsTable)
                .newEntity(metadata.create(TrackingUnit.class))
                .show();
    }


}