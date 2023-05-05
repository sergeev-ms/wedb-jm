package com.borets.wedb.web.location.pad;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.Pad;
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

@UiController("wedb$Pad.browse")
@UiDescriptor("pad-browse.xml")
@LookupComponent("padsTable")
@LoadDataBeforeShow
public class PadBrowse extends StandardLookup<Pad> {
    @Inject
    private CollectionLoader<Pad> padsDl;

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

    @Inject
    private ScreenBuilders screenBuilders;

    @Inject
    private GroupTable<Pad> padsTable;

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