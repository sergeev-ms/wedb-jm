package com.borets.wedb.screen.activities.set

import com.borets.wedb.entity.CountryExt
import com.borets.wedb.entity.Oilfield
import com.borets.wedb.entity.Well
import com.borets.wedb.entity.activities.*
import com.borets.wedb.entity.enums.ActivityStatus
import com.borets.wedb.entity.system.System
import com.borets.wedb.screen.activities.install.ActivityInstallEdit
import io.jmix.core.DataManager
import io.jmix.core.Id
import io.jmix.core.metamodel.datatype.DatatypeFormatter
import io.jmix.core.security.CurrentAuthentication
import io.jmix.ui.ScreenBuilders
import io.jmix.ui.UiComponents
import io.jmix.ui.action.Action.ActionPerformedEvent
import io.jmix.ui.action.BaseAction
import io.jmix.ui.component.*
import io.jmix.ui.component.Table.PlainTextCell
import io.jmix.ui.model.CollectionContainer
import io.jmix.ui.model.CollectionLoader
import io.jmix.ui.screen.*
import org.springframework.beans.factory.annotation.Autowired
import java.sql.Date
import java.text.DecimalFormat
import java.text.NumberFormat
import javax.inject.Inject

@Suppress("SpringJavaInjectionPointsAutowiringInspection")
@UiController("wedb_ActivitySetBrowse")
@UiDescriptor("activity-set-browse.xml")
class ActivitySetBrowse : Screen() {
    @Autowired
    lateinit var dataManager: DataManager

    @Autowired
    lateinit var currentAuthentication: CurrentAuthentication

    @Autowired
    lateinit var messageBundle: MessageBundle

    @Autowired
    lateinit var uiComponents: UiComponents

    @Autowired
    lateinit var screenBuilders: ScreenBuilders


    @Autowired
    lateinit var wellDc: CollectionContainer<Well>


    @Autowired
    lateinit var systemsDl: CollectionLoader<System>

    @Autowired
    lateinit var oilfieldDc: CollectionContainer<Oilfield>

    @Autowired
    lateinit var countryDc: CollectionContainer<CountryExt>

    @Inject
    lateinit var countryDl: CollectionLoader<CountryExt>

    @Inject
    lateinit var oilfieldDl: CollectionLoader<Oilfield>

    @Inject
    lateinit var wellDl: CollectionLoader<Well>

    @Autowired
    lateinit var systemsTable: GroupTable<System>
    @Autowired
    lateinit var instDateFrom: DateField<Date?>
    @Autowired
    lateinit var instDateTo: DateField<Date?>
    @Autowired
    lateinit var commDateFrom: DateField<Date?>
    @Autowired
    lateinit var commDateTo: DateField<Date?>
    @Autowired
    lateinit var failDateFrom: DateField<Date?>
    @Autowired
    lateinit var failDateTo: DateField<Date?>

    private var percentFormat: DecimalFormat? = null

    @Autowired
    private lateinit var datatypeFormatter: DatatypeFormatter

    @Autowired
    private lateinit var systemsDc: CollectionContainer<System>

    @Subscribe
    private fun onInit(@Suppress("UNUSED_PARAMETER") event: InitEvent) {
        percentFormat = NumberFormat.getPercentInstance(currentAuthentication.locale) as DecimalFormat
        percentFormat!!.multiplier = 100
        percentFormat!!.maximumFractionDigits = 2
    }


//    @Install(to = "activitySetsTable.ratio", subject = "formatter")
//    private fun activitySetsTableRatioFormatter(any: Any): String {
//        return percentFormat!!.format(any)
//    }


    @Subscribe("searchBtn")
    private fun onSearchBtnClick(@Suppress("UNUSED_PARAMETER") event: Button.ClickEvent) {
        if (countryDc.itemOrNull != null)
            systemsDl.setParameter("country", countryDc.item)
        else systemsDl.removeParameter("country")
        if (oilfieldDc.itemOrNull != null) systemsDl.setParameter("oilfield", oilfieldDc.item) else systemsDl.removeParameter("oilfield")
        if (wellDc.itemOrNull != null) systemsDl.setParameter("well", wellDc.item) else systemsDl.removeParameter("well")
        if (instDateFrom.value != null) systemsDl.setParameter("instDateFrom", instDateFrom.value) else systemsDl.removeParameter("instDateFrom")
        if (instDateTo.value != null) systemsDl.setParameter("instDateTo", instDateTo.value) else systemsDl.removeParameter("instDateTo")
        if (commDateFrom.value != null) systemsDl.setParameter("commDateFrom", commDateFrom.value) else systemsDl.removeParameter("commDateFrom")
        if (commDateTo.value != null) systemsDl.setParameter("commDateTo", commDateTo.value) else systemsDl.removeParameter("commDateTo")
        if (failDateFrom.value != null) systemsDl.setParameter("failDateFrom", failDateFrom.value) else systemsDl.removeParameter("failDateFrom")
        if (failDateTo.value != null) systemsDl.setParameter("failDateTo", failDateTo.value) else systemsDl.removeParameter("failDateTo")
        systemsDl.load()
    }

    @Install(to = "systemsTable.install", subject = "columnGenerator")
    private fun systemsTableInstallColumnGenerator(entity: System): Component? {
        val install = entity.install
        return if (install == null) null
        else getExistingActivityLink(install, ActivityInstall::class.java, datatypeFormatter.formatDate(entity.dateInstall))
    }

    @Install(to = "systemsTable.commissioning", subject = "columnGenerator")
    private fun systemsTableCommissioningColumnGenerator(entity: System): Component? {
        val install = entity.install
        val commissioning = entity.commissioning
        val failure = entity.failure
        val pull = entity.pull
        return if (commissioning != null)
            getExistingActivityLink(commissioning, ActivityCommissioning::class.java, datatypeFormatter.formatDate(entity.dateCommissioning))
        else if (install != null && failure == null && pull == null)
            getCreateNewActivityLink(entity, install, ActivityCommissioning::class.java)
        else null
    }

    @Install(to = "systemsTable.failure", subject = "columnGenerator")
    private fun systemsTableFailureColumnGenerator(entity: System): Component? {
        val failure = entity.failure
        val commissioning = entity.commissioning
        val pull = entity.pull
        return if (failure != null)
            getExistingActivityLink(failure, ActivityFailure::class.java, datatypeFormatter.formatDate(entity.dateFailure))
        else if (commissioning != null && pull == null)
            getCreateNewActivityLink(entity, commissioning, ActivityFailure::class.java)
        else null
    }

    @Install(to = "systemsTable.pull", subject = "columnGenerator")
    private fun systemsTablePullColumnGenerator(entity: System): Component? {
        val pull = entity.pull
        val failure = entity.failure
        return if (pull != null)
            getExistingActivityLink(pull, ActivityPull::class.java, datatypeFormatter.formatDate(entity.datePull))
        else if (failure != null)
            getCreateNewActivityLink(entity, failure, ActivityPull::class.java)
        else null
    }

    private fun <T : Activity> getExistingActivityLink(activity: T, clazz: Class<T>, caption : String): LinkButton {
        return uiComponents.create(LinkButton::class.java).apply {
            if (ActivityStatus.APPROVED != activity.getState()) styleName = "unapproved"
            action = BaseAction("edit").withHandler {
                val reload = dataManager.load(Id.of(activity))
                        .fetchPlan("activity-edit-view")
                        .one()
                screenBuilders.editor(clazz, this@ActivitySetBrowse)
                        .withOpenMode(OpenMode.NEW_TAB)
                        .editEntity(reload)
                        .show()
            }
            this.caption = caption
        }
    }

    private fun <T : Activity> getCreateNewActivityLink(system: System, prevActivity: Activity, clazz: Class<T>): LinkButton {
        val linkButton = uiComponents.create(LinkButton::class.java).apply {
            caption = messageBundle.getMessage("linkButton.caption")
        }
        linkButton.action = BaseAction("create")
                .withHandler {
                    val systemReloaded = dataManager.load(Id.of(system))
                            .fetchPlan("system-with-units-view")
                            .one()
                    screenBuilders.editor(clazz, this@ActivitySetBrowse)
                            .newEntity()
                            .withOpenMode(OpenMode.NEW_TAB)
                            .withInitializer { activity: T ->
                                activity.country = system.country
                                activity.system = systemReloaded
                                activity.well = system.well
                                activity.customer = system.install?.customer
                                activity.contract = system.install?.contract
                                activity.setContractType(system.install?.getContractType())
                                activity.prevActivity = prevActivity
                            }
                            .build()
                            .apply {
                                addAfterCloseListener {
//                                    if (it.closeAction == WINDOW_COMMIT_AND_CLOSE_ACTION)
//                                        kvEntity.setValue(StringUtils.uncapitalize(clazz.simpleName), (screen as StandardEditor<*>).editedEntity) }
                                }
                            }
                            .run { show() }
                }
        return linkButton
    }

    @Subscribe("systemsTable.edit")
    private fun onSystemsTableEdit(@Suppress("UNUSED_PARAMETER") event: ActionPerformedEvent) {
        val well: Well = systemsTable.singleSelected!!.well!!
        screenBuilders.editor(Well::class.java, this)
                .editEntity(well)
                .show()
    }


    @Install(to = "systemsTable", subject = "iconProvider")
    private fun systemsTableIconProvider(system: System): Any {
        val currentRunlife = system.crl
        val targetRunLife = system.install?.targetRunLife

        var imagePath = GREY_IMAGE_PATH
        if (currentRunlife != null && targetRunLife != null) {
            val ratio = currentRunlife.toFloat() / targetRunLife.toFloat()
            imagePath = if (ratio < 1 && (system.datePull != null || system.dateFailure != null))
                RED_IMAGE_PATH
            else if (ratio >= 1) GREEN_IMAGE_PATH
            else YELLOW_IMAGE_PATH
        }
        return imagePath
    }

    @Subscribe("expandAllBtn")
    private fun onExpandAllBtnClick(@Suppress("UNUSED_PARAMETER") event: Button.ClickEvent) {
        systemsTable.expandAll()
    }

    @Subscribe("collapseAllBtn")
    private fun onCollapseAllBtnClick(@Suppress("UNUSED_PARAMETER") event: Button.ClickEvent) {
        systemsTable.collapseAll()
    }

    @Subscribe("refreshBtn")
    private fun onRefreshBtnClick(@Suppress("UNUSED_PARAMETER") event: Button.ClickEvent) {
        systemsDl.load()
    }

    @Subscribe("systemsTable.newInstall")
    private fun onSystemsTableNewInstall(@Suppress("UNUSED_PARAMETER") event: ActionPerformedEvent) {
        val installEdit = screenBuilders.editor(ActivityInstall::class.java, this)
                .withScreenClass(ActivityInstallEdit::class.java)
                .withOpenMode(OpenMode.NEW_TAB)
                .newEntity()
                .build()
        installEdit.apply {
            addAfterCloseListener {
                if (WINDOW_COMMIT_AND_CLOSE_ACTION == it.closeAction) {
                    val activity = this.editedEntity
                    systemsDc.mutableItems.add(activity.system)
                }
            }
        }.run { show() }
    }

    @Install(to = "systemsTable.ratio", subject = "columnGenerator")
    private fun systemsTableRatioColumnGenerator(system: System): Component? {
        val crl = system.crl
        val trl = system.install?.targetRunLife
        return if (crl != null && trl != null) {
            PlainTextCell(percentFormat!!.format(crl.toFloat() / trl.toFloat()))
        } else null
    }

    companion object {
        const val GREY_IMAGE_PATH = "images/circle-16-grey.png"
        const val RED_IMAGE_PATH = "images/circle-16-red.png"
        const val GREEN_IMAGE_PATH = "images/circle-16-green.png"
        const val YELLOW_IMAGE_PATH = "images/circle-16-yellow.png"
    }


}