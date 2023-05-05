package com.borets.wedb.web.screens.ft.successcriteria

import com.borets.wedb.entity.ft.SuccessCriterionType
import com.haulmont.cuba.gui.screen.*
import io.jmix.ui.screen.UiController
import io.jmix.ui.screen.UiDescriptor
import io.jmix.ui.screen.EditedEntityContainer
import io.jmix.ui.screen.StandardEditor

@UiController("wedb_SuccessCriterionType.edit")
@UiDescriptor("success-criteria-type-edit.xml")
@EditedEntityContainer("successCriteriaDc")
@LoadDataBeforeShow
class SuccessCriteriaEdit : StandardEditor<SuccessCriterionType>()