package com.borets.wedb.screen.main

import com.borets.wedb.entity.CountryExt
import com.haulmont.cuba.gui.components.TokenList
import io.jmix.core.AccessManager
import io.jmix.core.FetchPlan
import io.jmix.core.Metadata
import io.jmix.core.accesscontext.SpecificOperationAccessContext
import io.jmix.dashboards.model.parameter.Parameter
import io.jmix.dashboards.model.parameter.type.EntityListParameterValue
import io.jmix.dashboards.model.parameter.type.EntityParameterValue
import io.jmix.dashboardsui.component.Dashboard
import io.jmix.ui.Notifications
import io.jmix.ui.ScreenTools
import io.jmix.ui.component.AppWorkArea
import io.jmix.ui.component.Button
import io.jmix.ui.component.Label
import io.jmix.ui.component.VBoxLayout
import io.jmix.ui.component.Window.HasWorkArea
import io.jmix.ui.component.mainwindow.Drawer
import io.jmix.ui.icon.JmixIcon
import io.jmix.ui.model.CollectionContainer
import io.jmix.ui.model.CollectionLoader
import io.jmix.ui.navigation.Route
import io.jmix.ui.screen.*
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.beans.factory.annotation.Value

@UiController("wedb_MainScreen")
@UiDescriptor("main-screen.xml")
@Route(path = "main", root = true)
open class MainScreen : Screen(), HasWorkArea {

    @Autowired
    private lateinit var screenTools: ScreenTools

    @Autowired
    private lateinit var accessManager: AccessManager

    @Autowired
    private lateinit var metadata: Metadata

    @Autowired
    private lateinit var notifications: Notifications

    @Autowired
    private lateinit var messageBundle: MessageBundle

    @Autowired
    private lateinit var countriesDc: CollectionContainer<CountryExt>
    @Autowired
    private lateinit var countriesDl: CollectionLoader<CountryExt>

    @Autowired
    private lateinit var workArea: AppWorkArea

    @Autowired
    private lateinit var mainDash: Dashboard

    @Autowired
    private lateinit var drawer: Drawer

    @Autowired
    private lateinit var collapseDrawerButton: Button

    @Autowired
    private lateinit var countryMultiFiled: TokenList<CountryExt>

    @Autowired
    private lateinit var welcomeLabel: Label<String>

    @Autowired
    private lateinit var refreshButtonDash: Button

    @Autowired
    private lateinit var contentLayout: VBoxLayout

    @Value("\${wedb.dashboards.emptyDashboardId:empty-dash}")
    private lateinit var emptyDashCode: String

    @Value("\${wedb.dashboards.mainDashboardId:mainDash}")
    private lateinit var mainDashCode: String

    override fun getWorkArea(): AppWorkArea = workArea

    @Subscribe
    private fun onInit(event: InitEvent) {
        val accessContext = SpecificOperationAccessContext("wedb.mainDashboardAvailable")
        accessManager.applyRegisteredConstraints(accessContext)
        if (accessContext.isPermitted) {
            mainDash.setCode(mainDashCode)
            countriesDl.load()
            initCountryMultiField()
            setDashboardParameters()
        } else {
            mainDash.setCode(emptyDashCode)
            welcomeLabel.value = ""
            refreshButtonDash.isEnabled = false
            contentLayout.isVisible = false
        }
    }


    @Subscribe("collapseDrawerButton")
    private fun onCollapseDrawerButtonClick(event: Button.ClickEvent) {
        drawer.run {
            toggle()
            if (isCollapsed) {
                collapseDrawerButton.setIconFromSet(JmixIcon.CHEVRON_RIGHT)
            } else {
                collapseDrawerButton.setIconFromSet(JmixIcon.CHEVRON_LEFT)
            }
        }
    }

    @Subscribe
    fun onAfterShow(event: AfterShowEvent?) {
        screenTools.run {
            openDefaultScreen(
                UiControllerUtils.getScreenContext(this@MainScreen).screens
            )
            handleRedirect()
        }
    }

    @Subscribe("searchBtn")
    private fun onSearchBtnClick(event: Button.ClickEvent) {
        if (!setDashboardParameters()) return
        mainDash.refresh()
    }


    @Suppress("JmixIncorrectCreateEntity")
    private fun setDashboardParameters(): Boolean {
        val countries = countryMultiFiled.value


        if (countries.isNullOrEmpty()) {
            notifications.create(Notifications.NotificationType.WARNING)
                .withCaption(messageBundle.getMessage("countryMultiFiled.required")).show()
            return false
        } else {
            //        When dashboard add-on bug fix, then uncomment this and remove all other
            //        mainDash.refresh(ParamsMap.of("countries", countries));

            val parameter = metadata.create(Parameter::class.java).apply {
                alias = "countries"
                name = "Countries"
            }

            val entityParameterValues = countries.map {
                EntityParameterValue(
                    metadata.getClass(it).name,
                    it.id.toString(),
                    FetchPlan.INSTANCE_NAME
                )
            }.toList()

            val entityListParameterValue = EntityListParameterValue(entityParameterValues)
            parameter.value = entityListParameterValue
            mainDash.setXmlParameters(mutableListOf(parameter))
            return true
        }
    }

    private fun initCountryMultiField() {
        countryMultiFiled.setValue(countriesDc.items)
    }
}