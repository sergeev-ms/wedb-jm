package com.borets.wedb.screen.location.district;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.District;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.action.Action;
import io.jmix.ui.component.GroupTable;
import io.jmix.ui.model.CollectionLoader;
import io.jmix.ui.screen.*;

import javax.inject.Inject;

@UiController("wedb$District.browse")
@UiDescriptor("district-browse.xml")
@LookupComponent("districtsTable")
public class DistrictBrowse extends StandardLookup<District> {
    @Inject
    private ScreenBuilders screenBuilders;
    @Inject
    private CollectionLoader<District> districtsDl;
    @Inject
    private GroupTable<District> districtsTable;

    private CountryExt country;

    public void setCountry(CountryExt country) {
        this.country = country;
    }

    @Subscribe
    private void onBeforeShow(BeforeShowEvent event) {
        if (this.country != null) {
            districtsDl.setQuery(districtsDl.getQuery() + " where e.country = :country");
            districtsDl.setParameter("country", this.country);
        }
        districtsDl.load();
    }


    @Subscribe("districtsTable.create")
    private void onDistrictsTableCreate(Action.ActionPerformedEvent event) {
        screenBuilders.editor(districtsTable)
                .newEntity()
                .withInitializer(district -> {
                    if (country != null)
                        district.setCountry(country);
                })
                .build().show();
    }
}