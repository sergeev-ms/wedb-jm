package com.borets.wedb.web.location.reservoir;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.Reservoir;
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

@UiController("wedb$Reservoir.browse")
@UiDescriptor("reservoir-browse.xml")
@LookupComponent("reservoirsTable")
@LoadDataBeforeShow
public class ReservoirBrowse extends StandardLookup<Reservoir> {
    @Inject
    private CollectionLoader<Reservoir> reservoirsDl;

    private CountryExt country;

    public void setCountry(CountryExt country) {
        this.country = country;
    }

    @Subscribe
    private void onBeforeShow(BeforeShowEvent event) {
        if (this.country != null) {
            reservoirsDl.setQuery(reservoirsDl.getQuery() + " where e.country = :country");
            reservoirsDl.setParameter("country", this.country);
        }
        reservoirsDl.load();
    }

    @Inject
    private ScreenBuilders screenBuilders;

    @Inject
    private GroupTable<Reservoir> reservoirsTable;

    @Subscribe("reservoirsTable.create")
    private void onReservoirsTableCreate(Action.ActionPerformedEvent event) {
        screenBuilders.editor(reservoirsTable)
                .newEntity()
                .withInitializer(reservoir -> {
                    if (country != null)
                        reservoir.setCountry(country);
                })
                .build().show();
    }
}