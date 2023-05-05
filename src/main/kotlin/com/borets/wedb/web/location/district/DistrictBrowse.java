package com.borets.wedb.web.location.district;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.District;
import com.haulmont.cuba.gui.components.Action;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.component.GroupTable;
import io.jmix.ui.model.CollectionLoader;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;

@UiController("wedb$District.browse")
@UiDescriptor("district-browse.xml")
@LookupComponent("districtsTable")
public class DistrictBrowse extends StandardLookup<District> {
    @Inject
    private CollectionLoader<District> districtsDl;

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

    @Inject
    private ScreenBuilders screenBuilders;

    @Inject
    private GroupTable<District> districtsTable;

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