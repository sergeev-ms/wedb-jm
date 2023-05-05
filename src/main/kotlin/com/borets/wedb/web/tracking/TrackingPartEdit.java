package com.borets.wedb.web.tracking;

import com.borets.wedb.entity.TrackingPart;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.core.TimeSource;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;

@UiController("wedb_TrackingPart.edit")
@UiDescriptor("tracking-part-edit.xml")
@EditedEntityContainer("trackingPartDc")
@LoadDataBeforeShow
public class TrackingPartEdit extends StandardEditor<TrackingPart> {
    @Inject
    private TimeSource timeSource;

    @Subscribe
    private void onBeforeCommitChanges(BeforeCommitChangesEvent event) {
        getEditedEntity().setName(String.format("Tracking Part %s", getEditedEntity().getPart().getWtPartNumber()));
    }
}