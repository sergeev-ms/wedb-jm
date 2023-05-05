package com.borets.wedb.web.installplan;

import com.borets.wedb.entity.InstallPlan;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.screen.Install;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb_InstallPlan.browse")
@UiDescriptor("install-plan-browse.xml")
@LookupComponent("installPlansTable")
@LoadDataBeforeShow
public class InstallPlanBrowse extends StandardLookup<InstallPlan> {
    @Install(to = "installPlansTable.wellName", subject = "valueProvider")
    private Object installPlansTableWellNameValueProvider(InstallPlan installPlan) {
        return installPlan.getWell() != null ? installPlan.getWell() : installPlan.getWellName();
    }
}