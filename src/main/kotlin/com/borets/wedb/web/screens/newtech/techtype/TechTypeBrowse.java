package com.borets.wedb.web.screens.newtech.techtype;

import com.borets.wedb.entity.newtech.TechType;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb_TechType.browse")
@UiDescriptor("tech-type-browse.xml")
@LookupComponent("techTypesTable")
@LoadDataBeforeShow
public class TechTypeBrowse extends StandardLookup<TechType> {
}