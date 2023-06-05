package com.borets.wedb.screen.location.pad;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.Pad;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.action.Action;
import io.jmix.ui.component.GroupTable;
import io.jmix.ui.model.CollectionLoader;
import io.jmix.ui.screen.*;

import javax.inject.Inject;

@UiController("wedb$Pad.browse")
@UiDescriptor("pad-browse.xml")
@LookupComponent("padsTable")
public class PadBrowse extends StandardLookup<Pad> {
    @Inject
    private ScreenBuilders screenBuilders;

    @Inject
    private CollectionLoader<Pad> padsDl;
    @Inject
    private GroupTable<Pad> padsTable;

    private CountryExt country;

    public void setCountry(CountryExt country) {
        this.country = country;
    }

    @Subscribe
    private void onBeforeShow(BeforeShowEvent event) {
        if (this.country != null) {
            padsDl.setQuery(padsDl.getQuery() + " where e.country = :country");
            padsDl.setParameter("country", this.country);
        }
        padsDl.load();
    }



    @Subscribe("padsTable.create")
    private void onReservoirsTableCreate(Action.ActionPerformedEvent event) {
        screenBuilders.editor(padsTable)
                .newEntity()
                .withInitializer(pad -> {
                    if (country != null)
                        pad.setCountry(country);
                })
                .build().show();
    }
}