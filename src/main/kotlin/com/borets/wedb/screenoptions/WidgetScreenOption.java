package com.borets.wedb.screenoptions;

import com.borets.wedb.entity.CountryExt;
import io.jmix.ui.screen.ScreenOptions;

import java.util.List;

public class WidgetScreenOption implements ScreenOptions {
    private List<CountryExt> countries;
    private Integer windowSize;

    public WidgetScreenOption() {
    }

    public WidgetScreenOption(List<CountryExt> countries, Integer windowSize) {
        this.countries = countries;
        this.windowSize = windowSize;
    }

    public List<CountryExt> getCountries() {
        return countries;
    }

    public void setCountries(List<CountryExt> countries) {
        this.countries = countries;
    }

    public Integer getWindowSize() {
        return windowSize;
    }

    public void setWindowSize(Integer windowSize) {
        this.windowSize = windowSize;
    }

}
