package com.borets.wedb.screen.servicefacility;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.ServiceFacility;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.action.Action;
import io.jmix.ui.component.GroupTable;
import io.jmix.ui.model.CollectionLoader;
import io.jmix.ui.screen.*;

import javax.inject.Inject;
import java.util.Map;

@UiController("wedb$ServiceFacility.browse")
@UiDescriptor("service-facility-browse.xml")
@LookupComponent("serviceFacilitiesTable")
public class ServiceFacilityBrowse extends StandardLookup<ServiceFacility> {
    @Inject
    private ScreenBuilders screenBuilders;

    @Inject
    private CollectionLoader<ServiceFacility> serviceFacilitiesDl;

    @Inject
    private GroupTable<ServiceFacility> serviceFacilitiesTable;

    private CountryExt country;

    public void setCountry(CountryExt country) {
        this.country = country;
    }

    @Subscribe
    public void onAfterInit(AfterInitEvent event) {
        if (event.getOptions() instanceof MapScreenOptions) {
            final Map<String, Object> params = ((MapScreenOptions) event.getOptions()).getParams();
            final CountryExt country = ((CountryExt) params.get("country"));
            if (country != null)
                this.country = country;
        }
    }

    @Subscribe
    private void onBeforeShow(BeforeShowEvent event) {
        if (this.country != null) serviceFacilitiesDl.setParameter("country", this.country);
        serviceFacilitiesDl.load();
    }

    @Subscribe("serviceFacilitiesTable.create")
    private void onReservoirsTableCreate(Action.ActionPerformedEvent event) {
        screenBuilders.editor(serviceFacilitiesTable)
                .newEntity()
                .withInitializer(serviceFacility -> {
                    if (country != null)
                        serviceFacility.setCountry(country);
                })
                .build().show();
    }
}