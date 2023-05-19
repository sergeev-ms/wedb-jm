package com.borets.wedb.web.screens.wellmap;

import com.borets.wedb.entity.ServiceFacility;
import com.borets.wedb.entity.Well;
import com.haulmont.cuba.gui.screen.LoadDataBeforeShow;
import io.jmix.ui.model.CollectionContainer;
import io.jmix.ui.navigation.UrlRouting;
import io.jmix.ui.screen.*;

import javax.inject.Inject;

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
//    @Inject
//    private MapViewer wellsMap;
//
//    private Map<Marker, Well> markerWellMap;

    @Subscribe
    private void onBeforeShow(BeforeShowEvent event) {
//        wellsMap.setZoom(2);
//        GeoPoint center = wellsMap.createGeoPoint(40, 4);
//        wellsMap.setCenter(center);
    }

    @Subscribe
    private void onAfterShow(AfterShowEvent event) {
//        WellMapScreenHelper.initClickEvent(wellsMap, markerWellMap, urlRouting);
    }

    @Subscribe(id = "wellsDc", target = Target.DATA_CONTAINER)
    private void onWellsDcCollectionChange(CollectionContainer.CollectionChangeEvent<Well> event) {
        initMap();
    }

    private void initMap() {
//        wellsMap.clearMarkers();
//        markerWellMap = WellMapScreenHelper.initMarkers(wellsMap, wellsDc.getItems());
//        WellMapScreenHelper.initClickEvent(wellsMap, markerWellMap, urlRouting);
//
//        WellMapScreenHelper.initMarkers(wellsMap, serviceFacilitiesDc.getItems());
    }
}