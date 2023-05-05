package com.borets.wedb.web.wells;

import com.borets.addon.mu.entity.MeasurementUnit;
import com.borets.addon.mu.entity.MuType;
import com.borets.addon.mu.service.MeasurementService;
import com.borets.wedb.entity.WellGeologyFluid;
import com.borets.wedb.web.screens.wellgeologyfluid.CasingDetailsEdit;
import io.jmix.ui.ScreenBuilders;
import io.jmix.ui.component.Button;
import io.jmix.ui.component.TextField;
import io.jmix.ui.model.DataContext;
import io.jmix.ui.model.InstanceContainer;
import io.jmix.ui.screen.MapScreenOptions;
import io.jmix.ui.screen.OpenMode;
import io.jmix.ui.screen.ScreenFragment;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@UiController("wedb_WellGeologyFragment")
@UiDescriptor("well-geology-fragment.xml")
public class WellGeologyFragment extends ScreenFragment {
    @Inject
    private MeasurementService measurementService;
    @Inject
    private DataContext dataContext;
    @Inject
    private ScreenBuilders screenBuilders;

    @Inject
    private InstanceContainer<WellGeologyFluid> geologyFluidDc;

    @Inject
    private TextField<BigDecimal> lengthField;
    @Inject
    private TextField<BigDecimal> tvdField;
    @Inject
    private TextField<BigDecimal> depthField;
    @Inject
    private TextField<BigDecimal> topPerfsField;
    @Inject
    private TextField<BigDecimal> temperatureField;
    @Inject
    private TextField<BigDecimal> productivityIndexField;
    @Inject
    private TextField<BigDecimal> gasOilRatioField;
    @Inject
    private TextField<BigDecimal> bottomPressureField;
    @Inject
    private TextField<BigDecimal> bubblePressureField;
    @Inject
    private TextField<BigDecimal> reservoirPressureField;
    @Inject
    private TextField<BigDecimal> glrField;

    @Subscribe
    private void onAfterInit(AfterInitEvent event) {
        setFieldsCaption();
    }

    private void setFieldsCaption() {
        final List<TextField<BigDecimal>> fieldsLength = List.of(lengthField, tvdField, depthField, topPerfsField);
        setFieldCaption(fieldsLength, MuType.LENGTH);

        List<TextField<BigDecimal>> fieldsPressure = List.of(bottomPressureField, bubblePressureField, reservoirPressureField);
        setFieldCaption(fieldsPressure, MuType.PRESSURE);

        setFieldCaption(List.of(temperatureField), MuType.TEMPERATURE);
        setFieldCaption(List.of(productivityIndexField), MuType.PROD_INDEX);
        setFieldCaption(List.of(gasOilRatioField, glrField), MuType.GAS_OIL_RATIO);
    }

    private void setFieldCaption(List<TextField<BigDecimal>> fieldsLength, MuType type) {
        MeasurementUnit measurementUnit = measurementService.getMeasurementUnit(type);
        fieldsLength.forEach(field -> {
            if (field == null || measurementUnit == null)
                return;
            String caption = field.getCaption();
            field.setCaption(String.format(caption, measurementUnit.getName()));
        });
    }

    @Subscribe("constructionDetailsBtn")
    public void onConstructionDetailsBtnClick(Button.ClickEvent event) {
        screenBuilders.editor(WellGeologyFluid.class, this)
                .withScreenClass(CasingDetailsEdit.class)
                .withOpenMode(OpenMode.DIALOG)
                .withParentDataContext(dataContext)
                .withOptions(new MapScreenOptions(Map.of(CasingDetailsEdit.entityVariableName, geologyFluidDc.getItem())))
                .show();
    }
}