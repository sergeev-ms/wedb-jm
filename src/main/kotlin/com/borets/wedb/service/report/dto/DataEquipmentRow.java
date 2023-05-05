package com.borets.wedb.service.report.dto;

public class DataEquipmentRow implements MapConvertable {
    String item;
    String manufacturer;
    String series;
    String description;
    String partNumber;
    String serialNumber;
    String owned; // INSTALL
    String condition; // INSTALL
    String lengthFt; // INSTALL
    String gap; // INSTALL
    String pak; // INSTALL
    String itemComments; // PULL
    String qty; // PULL

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getSeries() {
        return series;
    }

    public void setSeries(String series) {
        this.series = series;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPartNumber() {
        return partNumber;
    }

    public void setPartNumber(String partNumber) {
        this.partNumber = partNumber;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getOwned() {
        return owned;
    }

    public void setOwned(String owned) {
        this.owned = owned;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public String getLengthFt() {
        return lengthFt;
    }

    public void setLengthFt(String lengthFt) {
        this.lengthFt = lengthFt;
    }

    public String getGap() {
        return gap;
    }

    public void setGap(String gap) {
        this.gap = gap;
    }

    public String getPak() {
        return pak;
    }

    public void setPak(String pak) {
        this.pak = pak;
    }

    public String getItemComments() {
        return itemComments;
    }

    public void setItemComments(String itemComments) {
        this.itemComments = itemComments;
    }

    public String getQty() {
        return qty;
    }

    public void setQty(String qty) {
        this.qty = qty;
    }
}
