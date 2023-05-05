package com.borets.wedb.screenoptions;

import io.jmix.ui.screen.ScreenOptions;

public class UnitEditScreenOption implements ScreenOptions {
    public String serialNumber;

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public UnitEditScreenOption withSerialNumber(final String serialNumber) {
        setSerialNumber(serialNumber);
        return this;
    }
}
