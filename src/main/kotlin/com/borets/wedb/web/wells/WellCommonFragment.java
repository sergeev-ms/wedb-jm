package com.borets.wedb.web.wells;

import com.borets.wedb.entity.*;
import com.borets.wedb.web.customer.CustomerBrowse;
import com.borets.wedb.web.location.area.AreaBrowse;
import com.borets.wedb.web.location.basin.BasinBrowse;
import com.borets.wedb.web.location.district.DistrictBrowse;
import com.borets.wedb.web.location.oilfield.OilfieldBrowse;
import com.borets.wedb.web.location.pad.PadBrowse;
import com.borets.wedb.web.location.reservoir.ReservoirBrowse;
import com.borets.wedb.web.screens.wellmap.WellMapSpecifyScreen;
import com.borets.wedb.web.servicefacility.ServiceFacilityBrowse;
import com.haulmont.charts.gui.map.model.Marker;
import com.haulmont.cuba.gui.components.*;
import io.jmix.core.Entity;
import io.jmix.core.common.util.ParamsMap;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.component.Button;
import io.jmix.ui.component.EntityComboBox;
import io.jmix.ui.component.EntityPicker;
import io.jmix.ui.component.HasValue;
import io.jmix.ui.component.LinkButton;
import io.jmix.ui.component.MaskedField;
import io.jmix.ui.component.TextField;
import io.jmix.ui.model.CollectionContainer;
import io.jmix.ui.model.CollectionLoader;
import io.jmix.ui.model.InstanceContainer;
import io.jmix.ui.screen.Install;
import io.jmix.ui.screen.OpenMode;
import io.jmix.ui.screen.Screen;
import io.jmix.ui.screen.ScreenFragment;
import io.jmix.ui.screen.StandardEditor;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.Target;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;
import org.apache.commons.compress.utils.Lists;

import javax.inject.Inject;
import javax.inject.Named;
import java.math.BigDecimal;
import java.util.Map;

@UiController("wedb_WellCommonFragment")
@UiDescriptor("well-common-fragment.xml")
public class WellCommonFragment extends ScreenFragment {

    @Inject
    private ScreenBuilders screenBuilders;

    @Inject
    private InstanceContainer<WellSC> wellDc;
    @Inject
    private CollectionLoader<Area> areasDl;
    @Inject
    private CollectionContainer<Area> areasDc;
    @Inject
    private CollectionLoader<Basin> basinsDl;
    @Inject
    private CollectionContainer<Basin> basinsDc;
    @Inject
    private CollectionLoader<District> districtsDl;
    @Inject
    private CollectionContainer<District> districtsDc;
    @Inject
    private CollectionLoader<Oilfield> oilfieldsDl;
    @Inject
    private CollectionContainer<Oilfield> oilfieldsDc;
    @Inject
    private CollectionLoader<Reservoir> reservoirsDl;
    @Inject
    private CollectionContainer<Reservoir> reservoirsDc;
    @Inject
    private CollectionLoader<Pad> padsDl;
    @Inject
    private CollectionContainer<Pad> padsDc;

    @Inject
    private WellGeologyFragment geologyFragment;

    @Inject
    private EntityComboBox<District> districtField;
    @Inject
    private EntityComboBox<Area> areaField;
    @Inject
    private EntityComboBox<Basin> basinField;
    @Inject
    private EntityPicker<Customer> customerField;
    @Inject
    private EntityComboBox<Reservoir> reservoirField;
    @Inject
    private EntityComboBox<Oilfield> oilfieldField;
    @Inject
    private EntityComboBox<Pad> padField;
    @Inject
    private EntityPicker<ServiceFacility> serviceFacilityField;
    @Inject
    private TextField<String> wellIdTextField;
    @Inject
    private MaskedField<String> wellIdMaskedField;
    @Named("geologyFragment.productivityIndexField")
    private TextField<String> productivityIndexField;
    @Named("geologyFragment.bubblePressureField")
    private TextField<String> bubblePressureField;
    @Named("geologyFragment.reservoirPressureField")
    private TextField<String> reservoirPressureField;
    @Named("geologyFragment.gasContentField")
    private TextField<String> gasContentField;
    @Inject
    private TextField<BigDecimal> wellCoordinateLatitudeField;
    @Inject
    private TextField<BigDecimal> wellCoordinateLongitudeField;

    private CountryExt country;
    @Inject
    private LinkButton setOnMapBtn;

    @Subscribe(target = Target.PARENT_CONTROLLER)
    private void onBeforeShow(Screen.BeforeShowEvent event) {
        final Entity editedEntity = ((StandardEditor) getHostScreen()).getEditedEntity();
        this.country = ((WellSC) editedEntity).getCountry();
        loadData();
        initScreen();
    }

    @Subscribe("isGeoApproxField")
    private void onIsGeoApproxFieldValueChange(HasValue.ValueChangeEvent<Boolean> event) {
        final Boolean value = event.getValue();
        if (value != null) {
            wellCoordinateLatitudeField.setEditable(!value);
            wellCoordinateLongitudeField.setEditable(!value);
            setOnMapBtn.setVisible(value && wellDc.getItem() instanceof RequestWell);
        }
    }

    @Subscribe("setOnMapBtn")
    private void onSetOnMapBtnClick(Button.ClickEvent event) {
        final WellMapSpecifyScreen screen = screenBuilders.screen(this)
                .withScreenClass(WellMapSpecifyScreen.class)
                .withOpenMode(OpenMode.DIALOG)
                .withAfterCloseListener(afterScreenCloseEvent -> {
                    if (afterScreenCloseEvent.getCloseAction().equals(WINDOW_COMMIT_AND_CLOSE_ACTION)) {
                        final Marker marker = afterScreenCloseEvent.getScreen().getMarker();
                        if (marker != null) {
                            wellDc.getItem().setWellCoordinateLatitude(BigDecimal.valueOf(marker.getPosition().getLatitude()));
                            wellDc.getItem().setWellCoordinateLongitude(BigDecimal.valueOf(marker.getPosition().getLongitude()));
                        }
                    }
                })
                .build();
        screen.setCountry(country);
        screen.setLatitude(wellDc.getItem().getWellCoordinateLatitude());
        screen.setLongitude(wellDc.getItem().getWellCoordinateLongitude());
        screen.show();
    }

    private void loadData() {
        if (this.country != null) {
            final Map<String, Object> countryMap = ParamsMap.of("country", this.country);
            areasDl.setParameters(countryMap);
            basinsDl.setParameters(countryMap);
            districtsDl.setParameters(countryMap);
            oilfieldsDl.setParameters(countryMap);
            reservoirsDl.setParameters(countryMap);
            padsDl.setParameters(countryMap);
            areasDl.load();
            basinsDl.load();
            districtsDl.load();
            oilfieldsDl.load();
            reservoirsDl.load();
            padsDl.load();
        } else {
            areasDc.setItems(Lists.newArrayList());
            districtsDc.setItems(Lists.newArrayList());
            basinsDc.setItems(Lists.newArrayList());
            reservoirsDc.setItems(Lists.newArrayList());
            oilfieldsDc.setItems(Lists.newArrayList());
            padsDc.setItems(Lists.newArrayList());
        }
    }

    @Subscribe(id = "wellDc", target = Target.DATA_CONTAINER)
    private void onWellDcItemPropertyChange(InstanceContainer.ItemPropertyChangeEvent<WellSC> event) {
        if (!"country".equals(event.getProperty()))
            return;
        this.country = ((CountryExt) event.getValue());
        loadData();
        initScreen();

        if (event.getPrevValue() == null || event.getPrevValue().equals(event.getValue()))
            return;
        final WellSC item = wellDc.getItem();
        item.setServiceFacility(null);
        item.setCustomer(null);
        item.setArea(null);
        item.setDistrict(null);
        item.setBasin(null);
        item.setReservoir(null);
        item.setOilfield(null);
        item.setPad(null);
    }

    @Subscribe("districtField.lookup")
    private void onDistrictFieldLookup(Action.ActionPerformedEvent event) {
        final DistrictBrowse districtBrowse = screenBuilders.lookup(districtField)
                .withScreenClass(DistrictBrowse.class)
                .build();
        districtBrowse.setCountry(this.country);
        districtBrowse.show();
    }

    @Subscribe("areaField.lookup")
    private void onAreaFieldLookup(Action.ActionPerformedEvent event) {
        final AreaBrowse areaBrowse = screenBuilders.lookup(areaField)
                .withScreenClass(AreaBrowse.class)
                .build();
        areaBrowse.setCountry(this.country);
        areaBrowse.show();
    }

    @Subscribe("basinField.lookup")
    private void onBasinFieldLookup(Action.ActionPerformedEvent event) {
        final BasinBrowse basinBrowse = screenBuilders.lookup(basinField)
                .withScreenClass(BasinBrowse.class)
                .build();
        basinBrowse.setCountry(this.country);
        basinBrowse.show();
    }

    @Subscribe("reservoirField.lookup")
    private void onReservoirFieldLookup(Action.ActionPerformedEvent event) {
        final ReservoirBrowse reservoirBrowse = screenBuilders.lookup(reservoirField)
                .withScreenClass(ReservoirBrowse.class)
                .build();
        reservoirBrowse.setCountry(this.country);
        reservoirBrowse.show();
    }

    @Subscribe("oilfieldField.lookup")
    private void onOilfieldFieldLookup(Action.ActionPerformedEvent event) {
        final OilfieldBrowse ofBrowse = screenBuilders.lookup(oilfieldField)
                .withScreenClass(OilfieldBrowse.class)
                .build();
        ofBrowse.setCountry(this.country);
        ofBrowse.show();
    }

    @Subscribe("padField.lookup")
    private void onPadFieldLookup(Action.ActionPerformedEvent event) {
        final PadBrowse padBrowse = screenBuilders.lookup(padField)
                .withScreenClass(PadBrowse.class)
                .build();
        padBrowse.setCountry(this.country);
        padBrowse.show();
    }

    @Subscribe("serviceFacilityField.lookup")
    private void onServiceFacilityFieldLookup(Action.ActionPerformedEvent event) {
        final ServiceFacilityBrowse sfBrowse = screenBuilders.lookup(serviceFacilityField)
                .withScreenClass(ServiceFacilityBrowse.class)
                .build();
        sfBrowse.setCountry(this.country);
        sfBrowse.show();
    }

    @Subscribe("customerField.lookup")
    private void onCustomerFieldLookup(Action.ActionPerformedEvent event) {
        final CustomerBrowse customerBrowse = screenBuilders.lookup(customerField)
                .withScreenClass(CustomerBrowse.class)
                .build();
        customerBrowse.setCountry(this.country);
        customerBrowse.show();
    }

    @Subscribe("countryField")
    private void onCountryFieldValueChange(HasValue.ValueChangeEvent<CountryExt> event) {
        initScreen();
    }

    @Subscribe("areaField")
    public void onAreaFieldValueChange(HasValue.ValueChangeEvent<Area> event) {
        final Area area = event.getValue();
        if (event.isUserOriginated() && area != null && !area.equals(event.getPrevValue()))
            wellDc.getItem().setServiceFacility(area.getServiceFacility());
    }


    private void initScreen() {
        if (this.country == null)
            return;
        final String countryCode = this.country.getCode();
        switch (countryCode) {
            case "OMN": {
                bubblePressureField.setRequired(true);
                reservoirPressureField.setRequired(true);
                districtField.setRequired(true);
                wellIdTextField.setVisible(true);
                wellIdMaskedField.setVisible(false);
                productivityIndexField.setRequired(true);
                gasContentField.setRequired(true);
                break;
            }
            case "USA": {
                bubblePressureField.setRequired(false);
                reservoirPressureField.setRequired(false);
                districtField.setRequired(false);
                wellIdTextField.setVisible(false);
                wellIdMaskedField.setVisible(true);
                productivityIndexField.setRequired(false);
                gasContentField.setRequired(false);
                break;
            }
            case "KWT": {
                bubblePressureField.setRequired(false);
                reservoirPressureField.setRequired(true);
                districtField.setRequired(false);
                wellIdTextField.setVisible(true);
                wellIdMaskedField.setVisible(false);
                productivityIndexField.setRequired(true);
                gasContentField.setRequired(false);
                break;
            }
            default:
                wellIdTextField.setVisible(true);
                wellIdMaskedField.setVisible(false);
        }
    }

    public WellGeologyFragment getGeologyFragment() {
        return geologyFragment;
    }

    @Install(to = "countryField", subject = "optionIconProvider")
    private String countryFieldOptionIconProvider(CountryExt country) {
        String iconPath = null;
        if (country != null) {
            iconPath = country.getPicture();
        }
        return iconPath;
    }
}