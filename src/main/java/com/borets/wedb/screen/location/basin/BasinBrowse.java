package com.borets.wedb.screen.location.basin;

import com.borets.wedb.entity.Basin;
import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.District;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.action.Action;
import io.jmix.ui.component.GroupTable;
import io.jmix.ui.model.CollectionLoader;
import io.jmix.ui.screen.*;

import javax.inject.Inject;

@UiController("wedb$Basin.browse")
@UiDescriptor("basin-browse.xml")
@LookupComponent("basinsTable")
public class BasinBrowse extends StandardLookup<Basin> {
    @Inject
    private CollectionLoader<District> basinDl;

    private CountryExt country;

    public void setCountry(CountryExt country) {
        this.country = country;
    }

    @Subscribe
    private void onBeforeShow(BeforeShowEvent event) {
        if (this.country != null) {
            basinDl.setQuery(basinDl.getQuery() + " where e.country = :country");
            basinDl.setParameter("country", this.country);
        }
        basinDl.load();
    }

    @Inject
    private ScreenBuilders screenBuilders;

    @Inject
    private GroupTable<Basin> basinsTable;

    @Subscribe("basinsTable.create")
    private void onBasinsTableCreate(Action.ActionPerformedEvent event) {
        screenBuilders.editor(basinsTable)
                .newEntity()
                .withInitializer(basin -> {
                    if (country != null)
                        basin.setCountry(country);
                })
                .build().show();
    }
}