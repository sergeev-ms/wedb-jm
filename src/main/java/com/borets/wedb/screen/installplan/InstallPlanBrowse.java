package com.borets.wedb.screen.installplan;

import com.borets.wedb.entity.InstallPlan;
import io.jmix.ui.screen.*;

@UiController("wedb_InstallPlan.browse")
@UiDescriptor("install-plan-browse.xml")
@LookupComponent("installPlansTable")
public class InstallPlanBrowse extends StandardLookup<InstallPlan> {
    @Install(to = "installPlansTable.wellName", subject = "valueProvider")
    private Object installPlansTableWellNameValueProvider(InstallPlan installPlan) {
        return installPlan.getWell() != null ? installPlan.getWell() : installPlan.getWellName();
    }
}