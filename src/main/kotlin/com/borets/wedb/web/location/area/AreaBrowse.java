package com.borets.wedb.web.location.area;

import com.borets.wedb.entity.Area;
import com.borets.wedb.entity.CountryExt;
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

@UiController("wedb$Area.browse")
@UiDescriptor("area-browse.xml")
@LookupComponent("areasTable")
public class AreaBrowse extends StandardLookup<Area> {
    @Inject
    private CollectionLoader<Area> areaDl;

    private CountryExt country;

    public void setCountry(CountryExt country) {
        this.country = country;
    }

    @Subscribe
    private void onBeforeShow(BeforeShowEvent event) {
        if (this.country != null) {
            areaDl.setQuery(areaDl.getQuery() + " where e.country = :country");
            areaDl.setParameter("country", this.country);
        }
        areaDl.load();
    }

    @Inject
    private ScreenBuilders screenBuilders;

    @Inject
    private GroupTable<Area> areasTable;

    @Subscribe("areasTable.create")
    private void onAreaTableCreate(Action.ActionPerformedEvent event) {
        screenBuilders.editor(areasTable)
                .newEntity()
                .withInitializer(area -> {
                    if (country != null)
                        area.setCountry(country);
                })
                .build().show();
    }
}