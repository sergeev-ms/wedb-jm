package com.borets.wedb.web.screens.wellmap;

import com.borets.wedb.entity.CountryExt;
import com.haulmont.charts.gui.components.map.MapViewer;
import com.haulmont.charts.gui.map.model.GeoPoint;
import com.haulmont.charts.gui.map.model.Marker;
import io.jmix.ui.component.Button;
import io.jmix.ui.screen.Screen;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;
import java.math.BigDecimal;

@UiController("wedb_WellMapSpecifyScreen")
@UiDescriptor("well-map-specify-screen.xml")
public class WellMapSpecifyScreen extends Screen {

    private CountryExt country;
    private Marker marker;
    private BigDecimal latitude;
    private BigDecimal longitude;

    public BigDecimal getLatitude() {
        return latitude;
    }

    public void setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
    }

    public BigDecimal getLongitude() {
        return longitude;
    }

    public void setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
    }

    public CountryExt getCountry() {
        return country;
    }

    public void setCountry(CountryExt country) {
        this.country = country;
    }

    public Marker getMarker() {
        return marker;
    }

    @Inject
    private MapViewer mapViewer;

    @Subscribe("cancelBtn")
    private void onCancelBtnClick(Button.ClickEvent event) {
        this.close(WINDOW_DISCARD_AND_CLOSE_ACTION);
    }

    @Subscribe("okBtn")
    private void onOkBtnClick(Button.ClickEvent event) {
        this.close(WINDOW_COMMIT_AND_CLOSE_ACTION);
    }

    @Subscribe("mapViewer")
    private void onMapViewerMapClick(MapViewer.MapClickEvent event) {
        if (marker != null) {
            mapViewer.removeMarker(marker);
        }
        final GeoPoint position = event.getPosition();
        initMarker(position);
    }

    private void initMarker(GeoPoint position) {
        marker = mapViewer.createMarker(null, position, true);
        mapViewer.addMarker(marker);
    }

    @Subscribe
    private void onBeforeShow(BeforeShowEvent event) {
        mapViewer.setZoom(5);
        if (country != null && country.getLatitude() != null && country.getLatitude() != null) {
            mapViewer.setCenter(mapViewer.createGeoPoint(country.getLatitude().doubleValue(),
                    country.getLongitude().doubleValue()));
        }

        if (getLatitude() != null && getLongitude() != null) {
            final GeoPoint position = mapViewer.createGeoPoint(getLatitude().doubleValue(), getLongitude().doubleValue());
            initMarker(position);
        }
    }
}