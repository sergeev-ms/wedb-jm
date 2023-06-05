package com.borets.wedb.screen.location.reservoir;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.Reservoir;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.action.Action;
import io.jmix.ui.component.GroupTable;
import io.jmix.ui.model.CollectionLoader;
import io.jmix.ui.screen.*;

import javax.inject.Inject;

@UiController("wedb$Reservoir.browse")
@UiDescriptor("reservoir-browse.xml")
@LookupComponent("reservoirsTable")
public class ReservoirBrowse extends StandardLookup<Reservoir> {
    @Inject
    private ScreenBuilders screenBuilders;

    @Inject
    private CollectionLoader<Reservoir> reservoirsDl;
    @Inject
    private GroupTable<Reservoir> reservoirsTable;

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