package com.borets.wedb.web.wells;

import io.jmix.ui.component.Button;
import io.jmix.ui.component.TextField;
import io.jmix.ui.component.ValidationErrors;
import io.jmix.ui.screen.DialogMode;
import io.jmix.ui.screen.Screen;
import io.jmix.ui.screen.ScreenValidation;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;

@DialogMode(width = "300", height = "170", forceDialog = true)
@UiController("wedb_ConvertGeoScreen")
@UiDescriptor("convert-geo-screen.xml")
public class ConvertGeoScreen extends Screen {
    @Inject
    private ScreenValidation screenValidation;
    @Inject
    private TextField<String> latDegreeField;
    @Inject
    private TextField<String> latMinuteField;
    @Inject
    private TextField<String> latSecondField;
    @Inject
    private TextField<String> lonDegreeField;
    @Inject
    private TextField<String> lonMinuteField;
    @Inject
    private TextField<String> lonSecondField;
    private double lat;
    private double lon;

    @Subscribe("okBtn")
    public void onOkBtnClick(Button.ClickEvent event) {
        final ValidationErrors validationErrors = screenValidation.validateUiComponents(this.getWindow());
        if (!validationErrors.isEmpty()) {
            screenValidation.showValidationErrors(this, validationErrors);
            return;
        }
        lat = convertCoordinate(latDegreeField.getValue(), latMinuteField.getValue(), latSecondField.getValue());
        lon = convertCoordinate(lonDegreeField.getValue(), lonMinuteField.getValue(), lonSecondField.getValue());

        this.close(WINDOW_COMMIT_AND_CLOSE_ACTION);
    }

    private double convertCoordinate(String degree, String minute, String second) {
        double result;
        final double deg = Double.parseDouble(degree);
        final double min = Double.parseDouble(minute) / 60;
        final double sec = Double.parseDouble(second) / 3600;
        if (deg >= 0)
            result = deg + min + sec;
        else result = deg - min - sec;
        return result;
    }

    public double getLat() {
        return lat;
    }

    public double getLon() {
        return lon;
    }
}