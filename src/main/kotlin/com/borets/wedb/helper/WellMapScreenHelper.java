package com.borets.wedb.helper;

import com.borets.wedb.entity.ActivityLog;
import com.borets.wedb.entity.HasGeoCoordinates;
import com.borets.wedb.entity.Well;
import com.borets.wedb.entity.activities.Activity;
import com.borets.wedb.entity.activities.ActivityInstall;
import com.haulmont.charts.gui.components.map.MapViewer;
import com.haulmont.charts.gui.map.model.GeoPoint;
import com.haulmont.charts.gui.map.model.InfoWindow;
import com.haulmont.charts.gui.map.model.Marker;
import com.haulmont.charts.gui.map.model.base.MarkerImage;
import com.haulmont.cuba.core.global.*;
import com.haulmont.cuba.gui.UrlRouting;
import io.jmix.core.Entity;
import io.jmix.core.Messages;
import io.jmix.core.MetadataTools;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class WellMapScreenHelper {
    private static final String TEMPLATE_NAME_WELL_POPUP = "map_well_infowindow_template.ftlx";

    public static <T extends Entity & HasGeoCoordinates> Map<Marker, T> initMarkers(MapViewer map, List<T> entities) {
        final MetadataTools mdTools = AppBeans.get(MetadataTools.NAME);
        final Map<Marker, T> markerMap = new HashMap<>();

        entities.forEach(hasGeoCoordinates -> {
            BigDecimal latitude = hasGeoCoordinates.getLatitude();
            BigDecimal longitude = hasGeoCoordinates.getLongitude();
            GeoPoint geoPoint = map.createGeoPoint(latitude.doubleValue(), longitude.doubleValue());
            final String geoMarkerPath = hasGeoCoordinates.getGeoMarkerPath();

            MarkerImage markerImage = geoMarkerPath == null ? null : map.createMarkerImage(geoMarkerPath);
            String caption = mdTools.getInstanceName(hasGeoCoordinates);
            Marker marker = map.createMarker(caption, geoPoint, false, markerImage);

            markerMap.put(marker, hasGeoCoordinates);
            map.addMarker(marker);
        });
        return markerMap;
    }

    public static void initClickEvent(MapViewer wellsMap, Map<Marker, Well> markerWellMap, UrlRouting urlRouting) {
        wellsMap.addMarkerClickListener(markerClickEvent -> {
            final ViewRepository viewRepository = AppBeans.get(ViewRepository.NAME);
            final DataManager dataManager = AppBeans.get(DataManager.NAME);

            Marker marker = markerClickEvent.getMarker();
            Well well = markerWellMap.get(marker);
            if (well == null)
                return;

            View activityLogView = viewRepository.getView(ActivityLog.class, "activityLog-with-lookups");
            View wellView = viewRepository.getView(Well.class, "well-forMap-info");
            wellView.addProperty("activityLog", activityLogView);
            well = dataManager.reload(well, wellView);

            String caption = processTemplate(well, urlRouting);
            InfoWindow window = wellsMap.createInfoWindow(caption, marker);
            wellsMap.openInfoWindow(window);
        });
    }

    private static String processTemplate(Well well, UrlRouting urlRouting) {
        final Messages messages = AppBeans.get(Messages.NAME);

        final Map<String, Object> substitutions = new HashMap<>();

        substitutions.put("editUrl", urlRouting.getRouteGenerator().getEditorRoute(well));
        substitutions.put("entity", well);
        substitutions.put("wellType", messages.getMessage(well.getGeologyFluid().getWellClass()));
        substitutions.put("wellStatus", messages.getMessage(well.getStatus()));
        List<Activity> installList = well.getActivityLog()
                .stream()
                .filter(activityLog -> activityLog.getActivity() instanceof ActivityInstall)
                .map(ActivityLog::getActivity)
                .distinct()
                .sorted(Comparator.comparing(Activity::getDateAct))
                .collect(Collectors.toList());
        substitutions.put("installs", installList);
        return TemplateHelper.processTemplateFromFile(TEMPLATE_NAME_WELL_POPUP, substitutions);
    }
}
