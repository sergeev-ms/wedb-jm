package com.borets.wedb.web.screens.widgets.map;

import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.Well;
import com.borets.wedb.helper.WellMapScreenHelper;
import com.haulmont.addon.dashboard.web.annotation.DashboardWidget;
import com.haulmont.addon.dashboard.web.annotation.WidgetParam;
import com.haulmont.charts.gui.components.map.MapViewer;
import com.haulmont.charts.gui.map.model.Marker;
import com.haulmont.cuba.core.global.DataManager;
import com.haulmont.cuba.core.global.PersistenceHelper;
import com.haulmont.cuba.core.global.View;
import com.haulmont.cuba.gui.UrlRouting;
import io.jmix.ui.WindowParam;
import io.jmix.ui.screen.ScreenFragment;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;
import org.apache.commons.collections4.CollectionUtils;

import javax.inject.Inject;
import java.util.List;
import java.util.Map;

@DashboardWidget(name = "Well Map")
@UiController("wedb_WellMapWidget")
@UiDescriptor("well-map-widget.xml")
public class WellMapWidget extends ScreenFragment {
    public static final int INITIAL_ZOOM = 2;
    public static final double INITIAL_LATITUDE = 40;
    public static final double INITIAL_LONGITUDE = 4;
    @Inject
    private DataManager dataManager;

    @Inject
    private MapViewer map;

    @WidgetParam
    @WindowParam
    public List<CountryExt> countries;
    private Map<Marker, Well> markers;
    @Inject
    private UrlRouting urlRouting;

    @Subscribe
    private void onAfterInit(AfterInitEvent event) {
        int zoom = INITIAL_ZOOM;
        double latitude = INITIAL_LATITUDE;
        double longitude = INITIAL_LONGITUDE;

        if (!CollectionUtils.isEmpty(countries) && countries.size() == 1) {
            zoom = 4;
            CountryExt country = countries.get(0);
            final boolean isGeoLoaded = PersistenceHelper.isLoaded(country, "latitude");
            if (!isGeoLoaded) {
                country = dataManager.reload(country, View.LOCAL);
            }
            if (country.getLatitude() != null && country.getLongitude() != null) {
                latitude = country.getLatitude().doubleValue();
                longitude = country.getLongitude().doubleValue();
            }
        }
        map.setZoom(zoom);
        map.setCenter(map.createGeoPoint(latitude, longitude));

        final List<Well> wells = dataManager.secure()
                .load(Well.class)
                .query("select e from wedb$Well e " +
                        "where e.wellCoordinateLatitude is not null " +
                        "and e.wellCoordinateLongitude is not null ")
                .list();
        markers = WellMapScreenHelper.initMarkers(map, wells);

        WellMapScreenHelper.initClickEvent(map, markers, urlRouting);
    }
}