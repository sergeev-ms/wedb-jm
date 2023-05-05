package com.borets.wedb.web.screens.ft.fieldtrial

import com.borets.wedb.entity.ft.FieldTrial
import com.haulmont.cuba.gui.screen.*
import io.jmix.ui.screen.UiController
import io.jmix.ui.screen.UiDescriptor
import io.jmix.ui.screen.LookupComponent
import io.jmix.ui.screen.StandardLookup

@UiController("wedb_FieldTrial.browse")
@UiDescriptor("field-trial-browse.xml")
@LookupComponent("fieldTrialsTable")
@LoadDataBeforeShow
class FieldTrialBrowse : StandardLookup<FieldTrial>()