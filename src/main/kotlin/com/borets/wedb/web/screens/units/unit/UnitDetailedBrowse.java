package com.borets.wedb.web.screens.units.unit;

import com.borets.wedb.entity.system.SystemUnit;
import com.borets.wedb.entity.units.Unit;
import com.haulmont.charts.gui.components.action.list.PivotScreenBuilder;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.component.Button;
import io.jmix.ui.component.GroupTable;
import io.jmix.ui.model.CollectionContainer;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.Subscribe;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

import javax.inject.Inject;
import java.util.Arrays;

@UiController("wedb$UnitDetailed.browse")
@UiDescriptor("unit-detailed-browse.xml")
@LookupComponent("unitsTable")
@LoadDataBeforeShow
public class UnitDetailedBrowse extends StandardLookup<Unit> {
    @Inject
    private GroupTable<SystemUnit> unitsTable;
    @Inject
    private CollectionContainer<SystemUnit> unitsDc;

    @Subscribe("showPivot")
    public void onShowPivotClick(Button.ClickEvent event) {
        PivotScreenBuilder builder = getBeanLocator().getPrototype(PivotScreenBuilder.NAME, unitsTable);
        builder.withIncludedProperties(Arrays.asList("system.country", "system.install.customer", "unit.partNumber", "system.crl", "system.failReason"))
//                .withNativeJson("{\"cols\": " + messageBundle.getMessage("localizedCols") + ","
//                        + "\"rows\": " + messageBundle.getMessage("localizedRows") + "}")
                .withItems(unitsDc.getItems())
                .build()
                .show();
    }

}