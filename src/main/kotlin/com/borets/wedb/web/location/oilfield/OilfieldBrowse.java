package com.borets.wedb.web.location.oilfield;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.Oilfield;
import com.haulmont.cuba.gui.components.Action;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.component.GroupTable;
import io.jmix.ui.model.CollectionLoader;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;

@UiController("wedb$Oilfield.browse")
@UiDescriptor("oilfield-browse.xml")
@LookupComponent("oilfieldsTable")
@LoadDataBeforeShow
public class OilfieldBrowse extends StandardLookup<Oilfield> {
    @Inject
    private CollectionLoader<Oilfield> oilfieldsDl;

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

    @Inject
    private ScreenBuilders screenBuilders;

    @Inject
    private GroupTable<Oilfield> oilfieldsTable;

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