package com.borets.wedb.web.installplan

import com.borets.wedb.entity.InstallPlan
import com.haulmont.cuba.core.global.DataManager
import com.haulmont.cuba.gui.screen.*
import com.haulmont.cuba.security.global.UserSession
import java.text.SimpleDateFormat
import java.time.temporal.ChronoUnit
import java.util.*
import javax.inject.Inject
import io.jmix.ui.ScreenBuilders
import io.jmix.ui.UiComponents
import io.jmix.ui.component.Button
import io.jmix.ui.component.Calendar
import io.jmix.ui.component.ComponentContainer
import io.jmix.ui.component.Label
import io.jmix.ui.component.Calendar
import io.jmix.ui.action.BaseAction
import io.jmix.ui.component.calendar.EntityCalendarEvent
import io.jmix.ui.icon.JmixIcon
import io.jmix.ui.model.CollectionContainer
import io.jmix.ui.screen.UiController
import io.jmix.ui.screen.UiDescriptor
import io.jmix.ui.screen.Screen
import io.jmix.ui.screen.Subscribe
import io.jmix.ui.screen.OpenMode

@UiController("wedb_InstallPlanScreen")
@UiDescriptor("install-plan-screen.xml")
@LoadDataBeforeShow
class InstallPlanScreen : Screen() {
    @Inject
    private lateinit var dataManager: DataManager

    @Inject
    private lateinit var screenBuilders: ScreenBuilders

    @Inject
    private lateinit var userSession: UserSession

    @Inject
    private lateinit var uiComponents: UiComponents

    @Inject
    private lateinit var installPlanDc: CollectionContainer<InstallPlan>

    private lateinit var sdf: SimpleDateFormat
    private val calendarHolders: MutableList<CalendarHolder> = mutableListOf()

    @Subscribe
    private fun onInit(@Suppress("UNUSED_PARAMETER") event: InitEvent) {
        sdf = SimpleDateFormat("MMMM yyyy", userSession.locale)

        calendarHolders.addAll(
            listOf(
                CalendarHolder("calendar1", "calendarControlsContainer1"),
//            CalendarHolder("calendar2", "calendarControlsContainer2")
            )
        )
    }

    @Subscribe
    private fun onAfterInit(@Suppress("UNUSED_PARAMETER") event: AfterInitEvent) {
        calendarHolders[0].redrawCalendar()
//        calendarHolders[1].forwardMonth()
    }

    @Subscribe("showBrowserScreenBtn")
    private fun onShowBrowserScreenBtnClick(@Suppress("UNUSED_PARAMETER") event: Button.ClickEvent) {
        screenBuilders.screen(this)
            .withScreenClass(InstallPlanBrowse::class.java)
            .withOpenMode(OpenMode.NEW_TAB)
            .show()
    }


    inner class CalendarHolder(
        componentId: String,
        controlsContainerId: String
    ) {

        val component: Calendar<Date>
        val calendar: java.util.Calendar
        val componentContainer: ComponentContainer
        private val label: Label<String>

        val backMonthBtn: Button
        val backYearBtn: Button
        val forwardMonthBtn: Button
        val forwardYearBtn: Button

        init {
            @Suppress("UNCHECKED_CAST")
            component = this@InstallPlanScreen.window.getComponentNN(componentId) as Calendar<Date>
            initComponent()

            componentContainer = this@InstallPlanScreen.window.getComponentNN(controlsContainerId) as ComponentContainer
            calendar = GregorianCalendar()

            backYearBtn = initBackYearBtn().also { componentContainer.add(it) }
            backMonthBtn = initBackMonthBtn().also { componentContainer.add(it) }
            label = initLabel().also { componentContainer.add(it) }
            forwardMonthBtn = initForwardMonthBtn().also { componentContainer.add(it) }
            forwardYearBtn = initForwardYearBtn().also { componentContainer.add(it) }

        }

        private fun initComponent() {
            component.timeZone = TimeZone.getDefault()

            component.addDateClickListener {} //NOP
            component.addEventClickListener {
                val entity = it.entity as InstallPlan
                screenBuilders.editor(InstallPlan::class.java, this@InstallPlanScreen)
                    .editEntity(entity)
                    .withOpenMode(OpenMode.DIALOG)
                    .withContainer(installPlanDc)
                    .show()
            }
            component.addEventMoveListener {
                val calendarEvent = it.calendarEvent as EntityCalendarEvent<*, Date>
                val installPlan = calendarEvent.entity as InstallPlan
                val between =
                    ChronoUnit.MILLIS.between(installPlan.startDate.toInstant(), installPlan.endDate.toInstant())
                installPlan.startDate = it.newStart
                installPlan.endDate = Date(it.newStart.time + between)
                dataManager.commit(installPlan)
                installPlanDc.replaceItem(installPlan)

            }
            component.addRangeSelectListener { rangeSelectEvent ->
                screenBuilders.editor(InstallPlan::class.java, this@InstallPlanScreen)
                    .newEntity()
                    .withLaunchMode(OpenMode.DIALOG)
                    .withInitializer {
                        it.startDate = rangeSelectEvent.start
                        it.endDate = rangeSelectEvent.end
                    }
                    .withContainer(installPlanDc)
                    .show()
            }
        }

        private fun initBackYearBtn(): Button {
            return uiComponents.create(Button::class.java).apply {
                styleName = "icon-only"
                icon = CubaIcon.ANGLE_DOUBLE_LEFT.source()
                action = BaseAction("backYearAction")
                    .withHandler { backYear() }
            }
        }

        private fun initBackMonthBtn(): Button {
            return uiComponents.create(Button::class.java).apply {
                styleName = "icon-only"
                icon = CubaIcon.ANGLE_LEFT.source()
                action = BaseAction("backMonthAction")
                    .withHandler { backMonth() }
            }
        }

        private fun initLabel(): Label<String> {
            @Suppress("UnstableApiUsage")
            return uiComponents.create(Label.TYPE_STRING).apply {
                styleName = "bold align-center"
                alignment = Component.Alignment.MIDDLE_CENTER
                setWidth("110px")
                value = sdf.format(calendar.time)
            }
        }

        private fun initForwardMonthBtn(): Button {
            return uiComponents.create(Button::class.java).apply {
                styleName = "icon-only"
                icon = CubaIcon.ANGLE_RIGHT.source()
                action = BaseAction("forwardMonthAction")
                    .withHandler { forwardMonth() }
            }
        }

        private fun initForwardYearBtn(): Button {
            return uiComponents.create(Button::class.java).apply {
                styleName = "icon-only"
                icon = CubaIcon.ANGLE_DOUBLE_RIGHT.source()
                action = BaseAction("forwardYearAction")
                    .withHandler { forwardYear() }
            }
        }

        fun backMonth() {
            calendar.add(java.util.Calendar.MONTH, -1)
            redrawCalendar()
        }

        fun backYear() {
            calendar.add(java.util.Calendar.YEAR, -1)
            redrawCalendar()
        }

        fun forwardMonth() {
            calendar.add(java.util.Calendar.MONTH, 1)
            redrawCalendar()
        }

        fun forwardYear() {
            calendar.add(java.util.Calendar.YEAR, 1)
            redrawCalendar()
        }

        fun redrawCalendar() {
            val actualMinimum = calendar.getActualMinimum(java.util.Calendar.DAY_OF_MONTH)
            calendar[java.util.Calendar.DAY_OF_MONTH] = actualMinimum
            component.startDate = calendar.time

            val actualMaximum = calendar.getActualMaximum(java.util.Calendar.DAY_OF_MONTH)
            calendar[java.util.Calendar.DAY_OF_MONTH] = actualMaximum

            GregorianCalendar().apply {
                this.time = calendar.time
                this.add(java.util.Calendar.WEEK_OF_MONTH, 3)
            }.let {
                component.endDate = it.time
            }

            label.value = sdf.format(calendar.time)
        }
    }
}