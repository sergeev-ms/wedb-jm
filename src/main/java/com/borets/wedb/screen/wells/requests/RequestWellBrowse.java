package com.borets.wedb.screen.wells.requests;

import com.borets.wedb.entity.RequestEditWell;
import com.borets.wedb.entity.RequestNewWell;
import com.borets.wedb.entity.RequestWell;
import io.jmix.core.Metadata;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.action.Action;
import io.jmix.ui.component.Component;
import io.jmix.ui.component.GroupTable;
import io.jmix.ui.component.Table;
import io.jmix.ui.model.CollectionContainer;
import io.jmix.ui.screen.*;

import javax.inject.Inject;

@UiController("wedb$WellRequest.browse")
@UiDescriptor("request-well-browse.xml")
@LookupComponent("requestWellsTable")
public class RequestWellBrowse extends StandardLookup<RequestWell> {
    @Inject
    private ScreenBuilders screenBuilders;
    @Inject
    private Metadata metadata;
    @Inject
    private GroupTable<RequestWell> requestWellsTable;
    @Inject
    private MessageBundle messageBundle;
    @Inject
    private CollectionContainer<RequestWell> requestWellsDc;

    @Subscribe("newRequestPopBtn.newRequestBtn")
    private void onNewRequestPopBtnNewRequestBtn(Action.ActionPerformedEvent event) {
        newWellRequest(RequestNewWell.class);
    }

    @Subscribe("newRequestPopBtn.editRequestBtn")
    private void onNewRequestPopBtnEditRequestBtn(Action.ActionPerformedEvent event) {
        newWellRequest(RequestEditWell.class);
    }

    private void newWellRequest(Class<? extends RequestWell> entityClass) {
        screenBuilders.editor(requestWellsTable)
                .newEntity(metadata.create(entityClass))
                .withContainer(requestWellsDc)
                .show();
    }

    public Component requestClassColumn(RequestWell entity) {
        if (entity instanceof RequestNewWell)
            return new Table.PlainTextCell(messageBundle.getMessage("requestClassColumnNew"));
        else if (entity instanceof RequestEditWell)
            return new Table.PlainTextCell(messageBundle.getMessage("requestClassColumnEdit"));
        else throw new IllegalArgumentException("Unknown request class: " + entity.getClass());
    }
}