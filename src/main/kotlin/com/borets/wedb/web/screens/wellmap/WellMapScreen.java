package com.borets.wedb.web.screens.wellmap;

import com.borets.wedb.entity.ServiceFacility;
import com.borets.wedb.entity.Well;
import com.borets.wedb.helper.WellMapScreenHelper;
import com.haulmont.charts.gui.components.map.MapViewer;
import com.haulmont.charts.gui.map.model.GeoPoint;
import com.haulmont.charts.gui.map.model.Marker;
import com.haulmont.cuba.gui.UrlRouting;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.model.CollectionContainer;
import io.jmix.ui.screen.Screen;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.Target;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;
import java.util.Map;

@UiController("wedb_WellMapScreen")
@UiDescriptor("well-map-screen.xml")
@LoadDataBeforeShow
public class WellMapScreen extends Screen {
    @Inject
    private UrlRouting urlRouting;

    @Inject
    private CollectionContainer<Well> wellsDc;
    @Inject
    private CollectionContainer<ServiceFacility> serviceFacilitiesDc;
    @Inject
    private MapViewer wellsMap;

    private Map<Marker, Well> markerWellMap;

    @Subscribe
    private void onBeforeShow(BeforeShowEvent event) {
        wellsMap.setZoom(2);
        GeoPoint center = wellsMap.createGeoPoint(40, 4);
        wellsMap.setCenter(center);
    }

    @Subscribe
    private void onAfterShow(AfterShowEvent event) {
        WellMapScreenHelper.initClickEvent(wellsMap, markerWellMap, urlRouting);
    }

    @Subscribe(id = "wellsDc", target = Target.DATA_CONTAINER)
    private void onWellsDcCollectionChange(CollectionContainer.CollectionChangeEvent<Well> event) {
        initMap();
    }

    private void initMap() {
        wellsMap.clearMarkers();
        markerWellMap = WellMapScreenHelper.initMarkers(wellsMap, wellsDc.getItems());
        WellMapScreenHelper.initClickEvent(wellsMap, markerWellMap, urlRouting);

        WellMapScreenHelper.initMarkers(wellsMap, serviceFacilitiesDc.getItems());
    }
}