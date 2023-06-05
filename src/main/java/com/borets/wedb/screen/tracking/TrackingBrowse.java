package com.borets.wedb.screen.tracking;

import com.borets.wedb.entity.Tracking;
import com.borets.wedb.entity.TrackingPart;
import com.borets.wedb.entity.TrackingUnit;
import io.jmix.core.Metadata;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.action.Action;
import io.jmix.ui.component.GroupTable;
import io.jmix.ui.screen.*;

import javax.inject.Inject;

@UiController("wedb_Tracking.browse")
@UiDescriptor("tracking-browse.xml")
@LookupComponent("trackingsTable")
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