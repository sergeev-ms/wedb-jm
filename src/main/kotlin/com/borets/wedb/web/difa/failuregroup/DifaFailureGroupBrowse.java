package com.borets.wedb.web.difa.failuregroup;

import com.borets.wedb.entity.DifaFailureGroup;
import com.haulmont.cuba.gui.screen.*;
import io.jmix.ui.screen.LookupComponent;
import io.jmix.ui.screen.StandardLookup;
import io.jmix.ui.screen.UiController;
import io.jmix.ui.screen.UiDescriptor;

@UiController("wedb$DifaFailureGroup.browse")
@UiDescriptor("difa-failure-group-browse.xml")
@LookupComponent("difaFailureGroupsTable")
@LoadDataBeforeShow
public class DifaFailureGroupBrowse extends StandardLookup<DifaFailureGroup> {
}