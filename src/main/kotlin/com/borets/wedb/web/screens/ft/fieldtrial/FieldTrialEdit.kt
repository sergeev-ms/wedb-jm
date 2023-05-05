package com.borets.wedb.web.screens.ft.fieldtrial

import com.borets.wedb.entity.activities.ActivityCommissioning
import com.borets.wedb.entity.activities.ActivityFailure
import com.borets.wedb.entity.activities.ActivityInstall
import com.borets.wedb.entity.activities.ActivityPull
import com.borets.wedb.entity.enums.UnitTestingResult
import com.borets.wedb.entity.ft.*
import com.borets.wedb.entity.newtech.TechType
import com.borets.wedb.entity.system.System
import com.borets.wedb.web.system.SystemLookup
import com.haulmont.cuba.gui.components.*
import com.haulmont.cuba.gui.screen.*
import javax.inject.Inject
import io.jmix.ui.component.ComboBox
import io.jmix.ui.component.EntityPicker
import io.jmix.core.EntityStates
import io.jmix.core.MetadataTools
import io.jmix.ui.ScreenBuilders
import io.jmix.ui.UiComponents
import io.jmix.ui.component.Label
import io.jmix.ui.component.LinkButton
import io.jmix.ui.component.DataGrid
import io.jmix.ui.component.TextArea
import io.jmix.ui.component.TextField
import io.jmix.ui.component.HasValue
import io.jmix.ui.component.Component
import io.jmix.ui.component.ValidationErrors
import io.jmix.ui.icon.JmixIcon
import io.jmix.ui.model.CollectionContainer
import io.jmix.ui.model.DataContext
import io.jmix.ui.model.InstanceContainer
import io.jmix.ui.screen.UiController
import io.jmix.ui.screen.UiDescriptor
import io.jmix.ui.screen.EditedEntityContainer
import io.jmix.ui.screen.StandardEditor
import io.jmix.ui.screen.MessageBundle
import io.jmix.ui.screen.Subscribe
import io.jmix.ui.screen.Target
import io.jmix.ui.screen.Install
import io.jmix.ui.screen.ScreenOptions
import io.jmix.ui.screen.MapScreenOptions
import io.jmix.ui.screen.OpenMode
import io.jmix.ui.screen.Target

@UiController("wedb_FieldTrial.edit")
@UiDescriptor("field-trial-edit.xml")
@EditedEntityContainer("fieldTrialDc")
@LoadDataBeforeShow
class FieldTrialEdit : StandardEditor<FieldTrial>() {
    @Inject
    private lateinit var metadataTools: MetadataTools

    @Inject
    private lateinit var screenBuilders: ScreenBuilders

    @Inject
    private lateinit var dataContext: DataContext

    @Inject
    private lateinit var uiComponents: UiComponents

    @Inject
    private lateinit var entityStates: EntityStates

    @Inject
    private lateinit var messageBundle: MessageBundle

    @Inject
    private lateinit var successCriteriaDc: CollectionContainer<SuccessCriterion>

    @Inject
    private lateinit var trialResultsDc: CollectionContainer<TrialResultDetail>

    @Inject
    private lateinit var successCriterionTypeOptionsDc: CollectionContainer<SuccessCriterionType>

    @Inject
    private lateinit var successCriterionOptionsField: ComboBox<SuccessCriterionType>

    @Inject
    private lateinit var windowCaption: Label<String>

    @Inject
    private lateinit var systemField: EntityPicker<System>

    @Inject
    private lateinit var installLink: LinkButton

    @Inject
    private lateinit var commissioningLink: LinkButton

    @Inject
    private lateinit var failureLink: LinkButton

    @Inject
    private lateinit var pullLink: LinkButton

    @Inject
    private lateinit var successCriteriaTable: DataGrid<SuccessCriterion>

    @Inject
    private lateinit var trialResultsTable: DataGrid<TrialResultDetail>

    private var trialResultTextAreaMap: MutableMap<TrialResultDetail, TextArea<*>> = mutableMapOf()

    @Inject
    private lateinit var technologyTypeField: ComboBox<TechType>

    @Inject
    private lateinit var typeField: ComboBox<TrialType>

    @Inject
    private lateinit var npdNumberField: TextField<String>

    @Subscribe
    private fun onAfterInit(event: AfterInitEvent) {
        typeField.addValueChangeListener {
            if (it.value == TrialType.QUALIFICATION) {
                technologyTypeField.isVisible = true
                npdNumberField.isRequired = false
            } else {
                technologyTypeField.isVisible = false
                npdNumberField.isRequired = true
                editedEntity.technologyType = null
            }
        }
    }


    @Subscribe
    private fun onAfterShow(@Suppress("UNUSED_PARAMETER") event: AfterShowEvent) {
        windowCaption.value = metadataTools.getInstanceName(editedEntity)
        if (entityStates.isNew(editedEntity)) {
            successCriterionTypeOptionsDc.items.map {
                dataContext.create(TrialResultDetail::class.java).apply {
                    this.criteriaType = it
                    this.fieldTrial = editedEntity
                }
            }.forEach { trialResultsDc.mutableItems.add(it) }
        }
    }

    @Subscribe(id = "systemDc", target = Target.DATA_CONTAINER)
    private fun onSystemDcItemChange(event: InstanceContainer.ItemChangeEvent<System>) {
        initRelatedObjects(event.item)
    }

    @Install(to = "trackersTable.add", subject = "screenOptionsSupplier")
    private fun trackersTableAddScreenOptionsSupplier(): ScreenOptions {
        return if (editedEntity.country == null) MapScreenOptions(emptyMap())
        else MapScreenOptions(mapOf(Pair("country", editedEntity.country)))
    }


    @Install(to = "trackersTable.create", subject = "screenOptionsSupplier")
    private fun trackersTableCreateScreenOptionsSupplier(): ScreenOptions {
        val options = MapScreenOptions(hashMapOf<String, Any>())
        editedEntity.country?.let { options.params["country"] = it }
        editedEntity.technologyType?.let { options.params["technologyType"] = it }
        return options
    }

    @Install(to = "trialResultField", subject = "optionIconProvider")
    private fun trialResultFieldOptionIconProvider(unitTestingResult: UnitTestingResult?): String {
        return if (unitTestingResult == UnitTestingResult.PASSED) {
            CubaIcon.CHECK.source()
        } else CubaIcon.REMOVE.source()
    }

    @Subscribe("systemField.lookup")
    private fun onSystemFieldLookup(@Suppress("UNUSED_PARAMETER") event: Action.ActionPerformedEvent) {
        screenBuilders.lookup(systemField)
            .withScreenClass(SystemLookup::class.java)
            .withOptions(
                MapScreenOptions(
                    mapOf(
                        Pair("country", editedEntity.country),
                        Pair("well", editedEntity.well)
                    )
                )
            )
            .show()
    }

    private fun initRelatedObjects(item: System?) {
        if (item == null) {
            installLink.caption = null
            commissioningLink.caption = null
            failureLink.caption = null
            pullLink.caption = null
        }

        item?.install?.let { activity ->
            installLink.caption = metadataTools.getInstanceName(activity)
            installLink.addClickListener {
                screenBuilders.editor(ActivityInstall::class.java, this)
                    .editEntity(activity)
                    .withOpenMode(OpenMode.NEW_TAB)
                    .show()
            }
        }
        item?.commissioning?.let { activity ->
            commissioningLink.caption = metadataTools.getInstanceName(activity)
            commissioningLink.addClickListener {
                screenBuilders.editor(ActivityCommissioning::class.java, this)
                    .editEntity(activity)
                    .withOpenMode(OpenMode.NEW_TAB)
                    .show()
            }
        }
        item?.failure?.let { activity ->
            failureLink.caption = metadataTools.getInstanceName(activity)
            failureLink.addClickListener {
                screenBuilders.editor(ActivityFailure::class.java, this)
                    .editEntity(activity)
                    .withOpenMode(OpenMode.NEW_TAB)
                    .show()
            }
        }
        item?.pull?.let { activity ->
            pullLink.caption = metadataTools.getInstanceName(activity)
            pullLink.addClickListener {
                screenBuilders.editor(ActivityPull::class.java, this)
                    .editEntity(activity)
                    .withOpenMode(OpenMode.NEW_TAB)
                    .show()
            }
        }
    }

    @Subscribe("successCriterionOptionsField")
    private fun onSuccessCriterionOptionsFieldValueChange(event: HasValue.ValueChangeEvent<SuccessCriterionType>) {
        event.value?.let { type ->
            if (!successCriteriaDc.items.map { it.type }.contains(type)) {
                val criterion = dataContext.create(SuccessCriterion::class.java)
                criterion.fieldTrial = editedEntity
                criterion.type = type
                if (successCriteriaDc.items.size == 0)
                    criterion.primary = true
                successCriteriaDc.mutableItems.add(criterion)
            }
            successCriterionOptionsField.value = null
        }
    }

    @Subscribe("successCriteriaTable.setPrimary")
    private fun onSuccessCriteriaTableSetPrimary(@Suppress("UNUSED_PARAMETER") event: Action.ActionPerformedEvent) {
        successCriteriaDc.mutableItems.forEach { it.primary = false }
        successCriteriaDc.item.primary = true
    }

    @Install(to = "successCriteriaTable.primaryColumn", subject = "columnGenerator")
    private fun successCriteriaTablePrimaryColumnColumnGenerator(event: DataGrid.ColumnGeneratorEvent<SuccessCriterion>): Component {
        @Suppress("UnstableApiUsage")
        return uiComponents.create(CheckBox::class.java).apply {
            this.setWidthAuto()
            this.value = event.item.primary
            this.addValueChangeListener { _ ->
                successCriteriaDc.mutableItems.filter { it.primary }.forEach { it.primary = false }
                event.item.primary = true
            }
        }
    }

    @Install(to = "successCriteriaTable.clarificationColumn", subject = "columnGenerator")
    private fun successCriteriaTableClarificationColumnColumnGenerator(event: DataGrid.ColumnGeneratorEvent<SuccessCriterion>): Component {
        @Suppress("UnstableApiUsage")
        return uiComponents.create(TextField.TYPE_STRING).apply {
//            this.setWidthAuto()
            this.value = event.item.description
            this.addValueChangeListener {
                event.item.description = it.value
            }
        }
    }


    @Install(to = "successCriteriaTable", subject = "rowStyleProvider")
    private fun successCriteriaTableRowStyleProvider(successCriterion: SuccessCriterion?): String? {
        return if (successCriterion?.primary == true)
            "primary-criterion"
        else null
    }


    @Install(to = "trialResultsTable.commentArea", subject = "columnGenerator")
    private fun trialResultsTableCommentAreaColumnGenerator(event: DataGrid.ColumnGeneratorEvent<TrialResultDetail>): Component {
        @Suppress("UnstableApiUsage")
        val textArea = uiComponents.create(TextArea.TYPE_STRING).apply {
            this.rows = 3
            this.setWidthFull()
            this.value = event.item.comment
            this.addValueChangeListener { event.item.comment = it.value }
            this.isEditable = event.item.isSucceed != null
        }
        trialResultTextAreaMap[event.item] = textArea
        return textArea
    }

    @Install(to = "trialResultsTable.isSucceedColumn", subject = "columnGenerator")
    private fun trialResultsTableIsSucceedColumnGenerator(event: DataGrid.ColumnGeneratorEvent<TrialResultDetail>): Component {
        @Suppress("UnstableApiUsage")
        return uiComponents.create(LookupField::class.java).apply {
            this.setWidth("100px")
            val options: Map<String, Boolean> = mapOf(Pair("Succeed", true), Pair("Failed", false))
            this.setOptionsMap(options as Map<String, Nothing>)
            this.value = event.item.isSucceed
            this.addValueChangeListener {
                event.item.isSucceed = it.value as Boolean?
                trialResultTextAreaMap[event.item]?.apply {
                    trialResultsTable.repaint()
                }
            }
        }
    }

    @Install(to = "trialResultsTable", subject = "rowStyleProvider")
    private fun trialResultsTableRowStyleProvider(trialResultDetail: TrialResultDetail?): String? {
        return if ((trialResultDetail?.isSucceed == true))
            "succeed"
        else null
    }

    @Subscribe
    private fun onValidation(event: ValidationEvent) {
        val validationErrors = ValidationErrors()

        if (editedEntity.trialResult != null) {
            val isNotSet = trialResultsDc.items.all { it.isSucceed == null }
            if (isNotSet) {
                validationErrors.add(trialResultsTable, messageBundle.getMessage("trialResultsTable.validationMessage"))
            }
        }

        if (successCriteriaDc.items.all { !it.primary })
            validationErrors.add(
                successCriteriaTable,
                messageBundle.getMessage("successCriteriaTable.validationMessage")
            )

        event.addErrors(validationErrors)
    }

}

