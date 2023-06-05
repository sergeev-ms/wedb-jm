package com.borets.wedb.screen.screens.system.systemunit;

import com.borets.wedb.entity.system.SystemUnit;
import io.jmix.ui.model.CollectionLoader;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.MapScreenOptions;
import io.jmix.ui.screen.ScreenOptions;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;
import java.util.List;
import java.util.Map;

@UiController("wedb_SystemUnitLookup")
@UiDescriptor("system-unit-lookup.xml")
@LookupComponent("systemUnitsTable")
public class SystemUnitLookup extends StandardLookup<SystemUnit> {

    private List<SystemUnit> units;
    @Inject
    private CollectionLoader<SystemUnit> systemUnitsDl;

    @SuppressWarnings("unchecked")
    @Subscribe
    public void onInit(InitEvent event) {
        final ScreenOptions options = event.getOptions();
        if (options instanceof MapScreenOptions) {
            final Map<String, Object> params = ((MapScreenOptions) options).getParams();
            final List<SystemUnit> units = ((List<SystemUnit>) params.get("systemUnits"));
            if (units != null)
                this.units = units;
        }
    }

    @Subscribe
    public void onBeforeShow(BeforeShowEvent event) {
        if (this.units != null)
            systemUnitsDl.setLoadDelegate(unitLoadContext -> this.units);
        systemUnitsDl.load();
    }


}