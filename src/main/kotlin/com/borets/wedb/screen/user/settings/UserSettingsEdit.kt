package com.borets.wedb.screen.user.settings

import com.borets.addon.mu.app.MeasurementUnitsBean
import com.borets.addon.mu.entity.MeasurementUnitSet
import com.borets.wedb.entity.User
import io.jmix.core.DataManager
import io.jmix.core.FetchPlan
import io.jmix.core.LoadContext
import io.jmix.core.security.CurrentAuthentication
import io.jmix.core.session.SessionData
import io.jmix.ui.component.ComboBox
import io.jmix.ui.component.EntityComboBox
import io.jmix.ui.screen.*
import io.jmix.ui.screen.Target
import org.springframework.beans.factory.annotation.Autowired
import java.util.*

@Suppress("SpringJavaInjectionPointsAutowiringInspection")
@UiController("sec\$UserSettingsEdit")
@UiDescriptor("user-settings-edit.xml")
@EditedEntityContainer("userDc")
class UserSettingsEdit : StandardEditor<User>() {
    @Autowired
    private lateinit var currentAuthentication: CurrentAuthentication
    @Autowired
    private lateinit var dataManager: DataManager
    @Autowired
    private lateinit var sessionData: SessionData
    @Autowired
    private lateinit var measurementUnitsBean: MeasurementUnitsBean

    @Autowired
    private lateinit var timeZoneField: ComboBox<String>
    @Autowired
    private lateinit var measurementUnitSetField: EntityComboBox<MeasurementUnitSet>

    @Subscribe
    private fun onInit(@Suppress("UNUSED_PARAMETER") event: InitEvent) {
        timeZoneField.setOptionsList(listOf(*TimeZone.getAvailableIDs()))
    }

    @Subscribe
    private fun onAfterShow(@Suppress("UNUSED_PARAMETER") event: AfterShowEvent) {
        sessionData.getAttribute(MeasurementUnitsBean.MEASUREMENT_SET)?.let {
            measurementUnitSetField.value = it as MeasurementUnitSet
        }
    }

    @Install(to = "measurementSetOptionsDl", target = Target.DATA_LOADER)
    private fun measurementSetOptionsDlLoadDelegate(@Suppress("UNUSED_PARAMETER") loadContext:
                                                    LoadContext<MeasurementUnitSet>): MutableList<MeasurementUnitSet> {
        return dataManager.load(MeasurementUnitSet::class.java)
                .all()
                .fetchPlan(FetchPlan.INSTANCE_NAME)
                .list()
    }

    @Subscribe
    private fun onBeforeCommitChanges(event: BeforeCommitChangesEvent) {
        measurementUnitsBean.updateUserMuSet(currentAuthentication.user, measurementUnitSetField.value)
    }

}