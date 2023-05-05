package com.borets.wedb.web.wells.well;

import com.borets.wedb.entity.RequestEditWell;
import com.borets.wedb.entity.Well;
import com.borets.wedb.entity.activities.*;
import com.borets.wedb.entity.enums.WellRemovalReason;
import com.haulmont.charts.gui.components.map.MapViewer;
import com.haulmont.charts.gui.map.model.GeoPoint;
import com.haulmont.charts.gui.map.model.Marker;
import com.haulmont.charts.gui.map.model.Polyline;
import com.haulmont.charts.gui.map.model.base.MarkerImage;
import com.haulmont.charts.gui.map.model.directions.DirectionsRequest;
import com.haulmont.charts.gui.map.model.directions.DirectionsRoute;
import com.haulmont.charts.gui.map.model.directions.DirectionsStatus;
import com.haulmont.charts.gui.map.model.directions.TravelMode;
import com.haulmont.cuba.gui.components.Action;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.component.Button;
import io.jmix.ui.component.ComboBox;
import io.jmix.ui.component.DateField;
import io.jmix.ui.model.InstanceLoader;
import io.jmix.ui.navigation.Route;
import io.jmix.ui.screen.EditedEntityContainer;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;
import java.math.BigDecimal;
import java.util.Date;

@UiController("wedb$Well.edit")
@UiDescriptor("well-edit.xml")
@EditedEntityContainer("wellDc")
@Route(value = "well/edit", parentPrefix = "well")
public class WellEdit extends StandardEditor<Well> {
    @Inject
    private ScreenBuilders screenBuilders;

    @Inject
    private InstanceLoader<Well> wellDl;
    @Inject
    private DateField<Date> removalDateField;
    @Inject
    private ComboBox<WellRemovalReason> removalReasonField;

    @Inject
    private MapViewer map;

    @Subscribe
    private void onBeforeShow(BeforeShowEvent event) {
        //Загрузка перенесена сюда, поскольку при открытии по ссылке данные еще не перезагружены с edit-view
        wellDl.load();
        initMap();
        initFields();
    }

    private void initFields() {
        removalDateField.setVisible(getEditedEntity().getRemovalDate() != null);
        removalReasonField.setVisible(getEditedEntity().getRemovalDate() != null);
    }

    private void initMap() {
        if (getEditedEntity().getWellCoordinateLatitude() == null || getEditedEntity().getWellCoordinateLongitude() == null)
            return;
        double latitude = getEditedEntity().getWellCoordinateLatitude().doubleValue();
        double longitude = getEditedEntity().getWellCoordinateLongitude().doubleValue();
        GeoPoint geoPoint = map.createGeoPoint(latitude, longitude);
        String captionTemplate = "%s (%s)";
        Marker marker = map.createMarker(String.format(captionTemplate, getEditedEntity().getWellName(), getEditedEntity().getWellID()), geoPoint, false);
        map.addMarker(marker);

        MarkerImage sfImage = map.createMarkerImage("VAADIN/images/spanner2.png");
        sfImage.setScaledSize(map.createSize(25, 25));
        final BigDecimal sfCoordinateLat = getEditedEntity().getServiceFacility().getCoordinateLatitude();
        final BigDecimal sfCoordinateLong = getEditedEntity().getServiceFacility().getCoordinateLongitude();
        if (sfCoordinateLat != null && sfCoordinateLong != null) {
            GeoPoint sfGeoPoint = map.createGeoPoint(sfCoordinateLat.doubleValue(), sfCoordinateLong.doubleValue());
            Marker sfMarker = map.createMarker(getEditedEntity().getServiceFacility().getName(), sfGeoPoint, false);
            sfMarker.setIcon(sfImage);
            map.addMarker(sfMarker);
            final DirectionsRequest request = map.createDirectionsRequest(sfGeoPoint, geoPoint, TravelMode.DRIVING);
            map.route(request, (result, status) -> {
                if (DirectionsStatus.OK.equals(status) && result.getRoutes() != null && !result.getRoutes().isEmpty()) {
                    final DirectionsRoute route = result.getRoutes().get(0);
                    final Polyline polyline = map.createPolyline(route.getOverviewPath());
                    polyline.setStrokeWeight(4);
                    polyline.setStrokeColor("LightCoral");
                    polyline.setStrokeOpacity(0.8);
                    map.addPolyline(polyline);
                    map.openInfoWindow(map.createInfoWindow("Distance from Service Facility: " + result
                            .getRoutes().get(0).getLegs().get(0).getDistance().getText(), marker));
                }
            });
        }

        GeoPoint center = map.createGeoPoint(latitude, longitude);
        map.setCenter(center);
        map.setZoom(9);
    }


    private <T extends Activity> void createActivity(Class<T> activityClass) {
        screenBuilders.editor(activityClass, this)
                .newEntity()
                .withInitializer(activity -> activity.setWell(getEditedEntity()))
                .build()
                .show();
    }

    @Subscribe("newActivityBtn.newInstallActivity")
    private void onNewActivityBtnNewInstallActivity(Action.ActionPerformedEvent event) {
        createActivity(ActivityInstall.class);
    }

    @Subscribe("newActivityBtn.newCommissioningActivity")
    private void onNewActivityBtnNewCommissioningActivity(Action.ActionPerformedEvent event) {
        createActivity(ActivityCommissioning.class);
    }

    @Subscribe("newActivityBtn.newFailureActivity")
    private void onNewActivityBtnNewFailureActivity(Action.ActionPerformedEvent event) {
        createActivity(ActivityFailure.class);
    }

    @Subscribe("newActivityBtn.newPullActivity")
    private void onNewActivityBtnNewPullActivity(Action.ActionPerformedEvent event) {
        createActivity(ActivityPull.class);
    }

    @Subscribe("newActivityBtn.newTestingActivity")
    private void onNewActivityBtnNewTestingActivity(Action.ActionPerformedEvent event) {
        createActivity(ActivityTesting.class);
    }

    @Subscribe("newActivityBtn.newDifaActivity")
    private void onNewActivityBtnNewDifaActivity(Action.ActionPerformedEvent event) {
        createActivity(ActivityDIFA.class);
    }

    @Subscribe("newActivityBtn.newOutActivity")
    private void onNewActivityBtnNewOutActivity(Action.ActionPerformedEvent event) {
        createActivity(ActivityOut.class);
    }

    @Subscribe("editRequestBtn")
    private void onEditRequestBtnClick(Button.ClickEvent event) {
        screenBuilders.editor(RequestEditWell.class, this)
                .withInitializer(request -> request.setWellToEdit(getEditedEntity()))
                .build()
                .show();
    }
}