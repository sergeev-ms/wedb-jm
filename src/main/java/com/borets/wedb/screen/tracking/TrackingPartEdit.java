package com.borets.wedb.screen.tracking;

import com.borets.wedb.entity.TrackingPart;
import io.jmix.ui.screen.*;

@UiController("wedb_TrackingPart.edit")
@UiDescriptor("tracking-part-edit.xml")
@EditedEntityContainer("trackingPartDc")
public class TrackingPartEdit extends StandardEditor<TrackingPart> {

    @Subscribe
    private void onBeforeCommitChanges(BeforeCommitChangesEvent event) {
        getEditedEntity().setName(String.format("Tracking Part %s", getEditedEntity().getPart().getWtPartNumber()));
    }
}