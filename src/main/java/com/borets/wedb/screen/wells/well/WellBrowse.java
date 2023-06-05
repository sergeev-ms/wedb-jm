package com.borets.wedb.screen.wells.well;

import com.borets.addon.mu.app.MeasurementUnitsBean;
import com.borets.addon.mu.datatypes.HasType;
import com.borets.addon.mu.entity.MeasurementUnit;
import com.borets.wedb.entity.CountryExt;
import com.borets.wedb.entity.Well;
import io.jmix.core.metamodel.datatype.Datatype;
import io.jmix.core.metamodel.model.MetaPropertyPath;
import io.jmix.ui.component.GroupTable;
import io.jmix.ui.component.Table;
import io.jmix.ui.model.CollectionLoader;
import io.jmix.ui.navigation.Route;
import io.jmix.ui.screen.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;

import javax.inject.Inject;
import java.util.Arrays;
import java.util.List;

@DialogMode(resizable = true, width = "1024", height = "768")
@UiController("wedb$Well.browse")
@UiDescriptor("well-browse.xml")
@LookupComponent("wellsTable")
@Route(value = "wells")
public class WellBrowse extends StandardLookup<Well> {
    @Autowired
    ApplicationContext applicationContext;
    @Inject
    private GroupTable<Well> wellsTable;

    @Inject
    private CollectionLoader<Well> wellsDl;

    private CountryExt country;

    private List<Well> wells;

    public void setCountry(CountryExt country) {
        this.country = country;
    }

    public List<Well> getWells() {
        return wells;
    }

    public void setWells(List<Well> wells) {
        this.wells = wells;
    }

    @Subscribe
    private void onAfterInit(AfterInitEvent event) {
        List<String> lenFields = Arrays.asList("geologyFluid.length", "geologyFluid.tvd", "geologyFluid.depth",
                "geologyFluid.topPerfs", "geologyFluid.reservoirPressure", "geologyFluid.productivityIndex");
        setCaptions(lenFields);
    }

    private void setCaptions(List<String> fields) {
        fields.forEach(fieldID -> {
            Table.Column column = wellsTable.getColumn(fieldID);
            if (column != null) {
                final MetaPropertyPath property = column.getMetaPropertyPathNN();
                if (property != null) {
                    final Datatype<Object> dataType = property.getRange().asDatatype();
                    if (dataType instanceof HasType) {
                        MeasurementUnit mu = applicationContext.getBean(MeasurementUnitsBean.class).getMeasurementUnit(((HasType) dataType).getType());
                        column.setCaption(String.format(
                                column.getCaption(), mu != null ? mu.getName() : null));
                    }
                }
            }
        });
    }

    @Subscribe
    private void onBeforeShow(BeforeShowEvent event) {
        if (wells != null) {
            wellsDl.setLoadDelegate(wellLoadContext -> getWells());
        }
        if (country != null) {
            wellsDl.setParameter("country", this.country);
        }
        wellsDl.load();
    }

}