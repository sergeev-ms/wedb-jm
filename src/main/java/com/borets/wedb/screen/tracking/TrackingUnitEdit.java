package com.borets.wedb.screen.tracking;

import com.borets.wedb.entity.TrackingUnit;
import io.jmix.ui.screen.*;

@UiController("wedb_TrackingUnit.edit")
@UiDescriptor("tracking-unit-edit.xml")
@EditedEntityContainer("trackingUnitDc")
public class TrackingUnitEdit extends StandardEditor<TrackingUnit> {

    @Subscribe
    private void onBeforeCommitChanges(BeforeCommitChangesEvent event) {
        getEditedEntity().setName(String.format("Tracking Unit %s", getEditedEntity().getUnit().getSerialNumber()));
    }

}