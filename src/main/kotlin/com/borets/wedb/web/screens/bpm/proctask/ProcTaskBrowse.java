package com.borets.wedb.web.screens.bpm.proctask;

import com.haulmont.bpm.entity.ProcTask;
import io.jmix.core.Entity;
import io.jmix.ui.model.CollectionLoader;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;

@UiController("bpm$ProcTask.browse")
@UiDescriptor("proc-task-browse.xml")
@LookupComponent("procTasksTable")
public class ProcTaskBrowse extends StandardLookup<ProcTask> {
    private Entity entity;

    public void setEntity(Entity entity) {
        this.entity = entity;
    }

    @Inject
    private CollectionLoader<ProcTask> procTasksDl;

    @Subscribe
    private void onBeforeShow(BeforeShowEvent event) {
        if (entity != null) {
            procTasksDl.setParameter("entityId", entity.getId());
            procTasksDl.load();
        } else throw new IllegalArgumentException("entity is null");
    }


}