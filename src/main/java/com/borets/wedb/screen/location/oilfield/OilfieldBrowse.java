package com.borets.wedb.screen.location.oilfield;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.Oilfield;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.action.Action;
import io.jmix.ui.component.GroupTable;
import io.jmix.ui.model.CollectionLoader;
import io.jmix.ui.screen.*;

import javax.inject.Inject;

@UiController("wedb$Oilfield.browse")
@UiDescriptor("oilfield-browse.xml")
@LookupComponent("oilfieldsTable")
public class OilfieldBrowse extends StandardLookup<Oilfield> {
    @Inject
    private ScreenBuilders screenBuilders;

    @Inject
    private CollectionLoader<Oilfield> oilfieldsDl;
    @Inject
    private GroupTable<Oilfield> oilfieldsTable;

    private CountryExt country;

    public void setCountry(CountryExt country) {
        this.country = country;
    }

    @Subscribe
    private void onBeforeShow(BeforeShowEvent event) {
        if (this.country != null) {
            oilfieldsDl.setQuery(oilfieldsDl.getQuery() + " where e.country = :country");
            oilfieldsDl.setParameter("country", this.country);
        }
        oilfieldsDl.load();
    }


    @Subscribe("oilfieldsTable.create")
    private void onReservoirsTableCreate(Action.ActionPerformedEvent event) {
        screenBuilders.editor(oilfieldsTable)
                .newEntity()
                .withInitializer(oilfield -> {
                    if (country != null)
                        oilfield.setCountry(country);
                })
                .build().show();
    }
}