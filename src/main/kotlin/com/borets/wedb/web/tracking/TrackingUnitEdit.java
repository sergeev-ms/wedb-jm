package com.borets.wedb.web.tracking;

import com.borets.wedb.entity.TrackingUnit;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.core.TimeSource;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;

@UiController("wedb_TrackingUnit.edit")
@UiDescriptor("tracking-unit-edit.xml")
@EditedEntityContainer("trackingUnitDc")
@LoadDataBeforeShow
public class TrackingUnitEdit extends StandardEditor<TrackingUnit> {
    @Inject
    private TimeSource timeSource;

    @Subscribe
    private void onBeforeCommitChanges(BeforeCommitChangesEvent event) {
        getEditedEntity().setName(String.format("Tracking Unit %s", getEditedEntity().getUnit().getSerialNumber()));
    }

}