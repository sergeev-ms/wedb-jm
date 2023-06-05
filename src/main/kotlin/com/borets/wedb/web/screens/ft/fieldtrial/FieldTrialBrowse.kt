package com.borets.wedb.screen.screens.ft.fieldtrial

import com.borets.wedb.entity.ft.FieldTrial
import com.haulmont.cuba.gui.screen.*
import io.jmix.ui.screen.LookupComponent
import io.jmix.ui.screen.StandardLookup
import io.jmix.ui.screen.UiController
import io.jmix.ui.screen.UiDescriptor

@UiController("wedb_FieldTrial.browse")
@UiDescriptor("field-trial-browse.xml")
@LookupComponent("fieldTrialsTable")
class FieldTrialBrowse : StandardLookup<FieldTrial>()