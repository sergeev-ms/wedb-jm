package com.borets.wedb.screen.screens.units.unit;

import com.borets.wedb.entity.system.SystemUnit;
import com.borets.wedb.entity.units.Unit;
import io.jmix.pivottable.action.list.PivotScreenBuilder;
import io.jmix.ui.component.Button;
import io.jmix.ui.component.GroupTable;
import io.jmix.ui.model.CollectionContainer;
import io.jmix.ui.screen.*;

import javax.inject.Inject;
import java.util.Arrays;

@UiController("wedb$UnitDetailed.browse")
@UiDescriptor("unit-detailed-browse.xml")
@LookupComponent("unitsTable")
public class UnitDetailedBrowse extends StandardLookup<Unit> {
    @Inject
    private GroupTable<SystemUnit> unitsTable;
    @Inject
    private CollectionContainer<SystemUnit> unitsDc;

    @Subscribe("showPivot")
    public void onShowPivotClick(Button.ClickEvent event) {
        PivotScreenBuilder builder = getApplicationContext()
                .getBean(PivotScreenBuilder.class, unitsTable);
        builder.withIncludedProperties(Arrays.asList("system.country", "system.install.customer", "unit.partNumber", "system.crl", "system.failReason"))
//                .withNativeJson("{\"cols\": " + messageBundle.getMessage("localizedCols") + ","
//                        + "\"rows\": " + messageBundle.getMessage("localizedRows") + "}")
                .withItems(unitsDc.getItems())
                .build()
                .show();
    }

}