package com.borets.wedb.beans;

import com.google.gson.Gson;
import com.haulmont.charts.gui.components.pivot.PivotTable;
import com.haulmont.charts.gui.pivottable.model.Renderers;
import com.haulmont.cuba.security.app.UserSettingService;
import io.jmix.ui.screen.Screen;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import javax.inject.Inject;
import java.util.List;
import java.util.Map;

@Component(PivotSettings.NAME)
public class PivotSettings {
    public static final String NAME = "wedb_PivotSettings";
    public static final String COLUMNS = "columns";
    public static final String ROWS = "rows";
    public static final String RENDERERS = "renderers";
    public static final String EXCLUSIONS = "exclusions";

    @Inject
    private UserSettingService userSettingService;

    @SuppressWarnings("unchecked")
    public void applyPivotSettings(PivotTable pivot) {
        final String columnsSetting = userSettingService.loadSetting(getSettingName(pivot, COLUMNS));
        final Gson gson = new Gson();
        if (StringUtils.isNotBlank(columnsSetting)) {
            final List<String> columnList = gson.fromJson(columnsSetting, List.class);
            pivot.setColumns(columnList);
        }
        final String rowsSetting = userSettingService.loadSetting(getSettingName(pivot, ROWS));
        if (StringUtils.isNotBlank(rowsSetting)) {
            final List<String> rowList = gson.fromJson(rowsSetting, List.class);
            pivot.setRows(rowList);
        }
        final String renderersSetting = userSettingService.loadSetting(getSettingName(pivot, RENDERERS));
        if (StringUtils.isNotBlank(renderersSetting)) {
            final Renderers renderers = gson.fromJson(renderersSetting, Renderers.class);
            pivot.setRenderers(renderers);
        }
        final String exclusionsSetting = userSettingService.loadSetting(getSettingName(pivot, EXCLUSIONS));
        if (StringUtils.isNotBlank(exclusionsSetting)) {
            final Map<String, List<String>> exclusions = gson.fromJson(exclusionsSetting, Map.class);
            if (exclusions != null && !exclusions.isEmpty())
                pivot.setExclusions(exclusions);
        }
    }

    public void savePivotSettings(PivotTable pivot) {
        final Gson gson = new Gson();
        final String columns = gson.toJson(pivot.getColumns());
        userSettingService.saveSetting(getSettingName(pivot, COLUMNS), columns);

        final String rows = gson.toJson(pivot.getRows());
        userSettingService.saveSetting(getSettingName(pivot, ROWS), rows);

        final String renderers = gson.toJson(pivot.getRenderers());
        userSettingService.saveSetting(getSettingName(pivot, RENDERERS), renderers);

        final String exclusionsSetting = gson.toJson(pivot.getExclusions()); //filters applied
        userSettingService.saveSetting(getSettingName(pivot, EXCLUSIONS), exclusionsSetting);
    }

    private String getSettingName(PivotTable pivot, String propertyName) {
        return ((Screen) pivot.getFrame().getFrameOwner()).getId() + "_" + propertyName;
    }
}
