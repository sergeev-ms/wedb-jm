package com.borets.wedb.screen.screens.ft.successcriteria

import com.borets.wedb.entity.ft.SuccessCriterionType
import com.haulmont.cuba.gui.screen.*
import io.jmix.ui.screen.UiController
import io.jmix.ui.screen.UiDescriptor
import io.jmix.ui.screen.LookupComponent
import io.jmix.ui.screen.StandardLookup

@UiController("wedb_SuccessCriterionType.browse")
@UiDescriptor("success-criteria-type-browse.xml")
@LookupComponent("successCriteriaTable")
class SuccessCriterionTypeBrowse : StandardLookup<SuccessCriterionType>()