package com.borets.wedb.web.screens.newtech.tracker;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.newtech.Tracker;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.core.common.util.ParamsMap;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.component.Button;
import io.jmix.ui.component.GroupTable;
import io.jmix.ui.model.CollectionLoader;
import io.jmix.ui.navigation.Route;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.MapScreenOptions;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;

@Route("ntt-browser")
@UiController("wedb_Tracker.browse")
@UiDescriptor("tracker-browse.xml")
@LookupComponent("trackersTable")
@LoadDataBeforeShow
public class TrackerBrowse extends StandardLookup<Tracker> {
    @Inject
    private ScreenBuilders screenBuilders;

    @Inject
    private CollectionLoader<Tracker> trackersDl;

    @Inject
    private GroupTable<Tracker> trackersTable;

    @Subscribe
    public void onAfterInit(AfterInitEvent event) {
        if (event.getOptions() instanceof MapScreenOptions) {
            CountryExt country = ((CountryExt) ((MapScreenOptions) event.getOptions()).getParams().get("country"));
            if (country != null)
                trackersDl.setParameter("country", country);
        }
    }

    @Subscribe("createHistoricalBtn")
    public void onCreateHistoricalBtnClick(Button.ClickEvent event) {
        screenBuilders.editor(trackersTable)
                .newEntity()
                .withOptions(new MapScreenOptions(ParamsMap.of("historical", true)))
                .show();
    }
}