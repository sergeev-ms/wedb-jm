package com.borets.wedb.screen.main

import com.borets.wedb.entity.CountryExt
import io.jmix.core.AccessManager
import io.jmix.core.accesscontext.SpecificOperationAccessContext
import io.jmix.dashboardsui.component.Dashboard
import io.jmix.ui.ScreenTools
import io.jmix.ui.UiComponents
import io.jmix.ui.component.*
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
    private lateinit var uiComponents: UiComponents

    @Autowired
    private lateinit var countriesDc: CollectionContainer<CountryExt>
    @Autowired
    private lateinit var countriesDl: CollectionLoader<CountryExt>

    @Autowired
    private lateinit var workArea: AppWorkArea

    @Autowired
    private lateinit var drawer: Drawer

    @Autowired
    private lateinit var collapseDrawerButton: Button

    @Autowired
    private lateinit var countryMultiFiled: TagPicker<CountryExt>

    @Autowired
    private lateinit var welcomeLabel: Label<String>

    @Autowired
    private lateinit var refreshButtonDash: Button

    @Autowired
    private lateinit var contentLayout: VBoxLayout

    @Value("\${wedb.dashboards.mainDashboardId:mainDash}")
    private lateinit var mainDashCode: String

    override fun getWorkArea(): AppWorkArea = workArea

    private var dashboard : Dashboard? = null

    @Subscribe
    fun onInit(@Suppress("UNUSED_PARAMETER") event: InitEvent) {
        val accessContext = SpecificOperationAccessContext("wedb.mainDashboardAvailable")
        accessManager.applyRegisteredConstraints(accessContext)
        if (accessContext.isPermitted) {
            countriesDl.load()
            initCountryMultiField()

            dashboard = uiComponents.create(Dashboard::class.java).apply {
                setCode(mainDashCode)
            }.also {
                contentLayout.add(it)
                contentLayout.expand(it)
                @Suppress("UNCHECKED_CAST")
                it.init(mutableMapOf("countries" to countryMultiFiled.value) as Map<String, Any>?)
            }

        } else {
            welcomeLabel.value = ""
            refreshButtonDash.isEnabled = false
            contentLayout.isVisible = false
        }
    }


    @Subscribe("collapseDrawerButton")
    fun onCollapseDrawerButtonClick(@Suppress("UNUSED_PARAMETER") event: Button.ClickEvent) {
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
    fun onAfterShow(@Suppress("UNUSED_PARAMETER") event: AfterShowEvent?) {
        screenTools.run {
            openDefaultScreen(
                UiControllerUtils.getScreenContext(this@MainScreen).screens
            )
            handleRedirect()
        }
    }

    @Subscribe("searchBtn")
    fun onSearchBtnClick(@Suppress("UNUSED_PARAMETER") event: Button.ClickEvent) {
        @Suppress("UNCHECKED_CAST")
        dashboard?.refresh(mutableMapOf("countries" to countryMultiFiled.value) as Map<String, Any>?)
    }

    @Subscribe("refreshButtonDash")
    private fun onRefreshButtonDashClick(@Suppress("UNUSED_PARAMETER") event: Button.ClickEvent) {
        @Suppress("UNCHECKED_CAST")
        dashboard?.refresh(mutableMapOf("countries" to countryMultiFiled.value) as Map<String, Any>?)
    }


    private fun initCountryMultiField() {
        countryMultiFiled.value = countriesDc.items
    }
}