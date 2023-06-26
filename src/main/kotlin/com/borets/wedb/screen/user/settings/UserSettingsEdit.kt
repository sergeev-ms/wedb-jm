package com.borets.wedb.screen.user.settings

import com.borets.addon.mu.mixin.HasMeasurementSet
import com.borets.wedb.entity.User
import io.jmix.ui.component.ComboBox
import io.jmix.ui.screen.*
import org.springframework.beans.factory.annotation.Autowired
import java.util.*

@Suppress("SpringJavaInjectionPointsAutowiringInspection")
@UiController("sec\$UserSettingsEdit")
@UiDescriptor("user-settings-edit.xml")
@EditedEntityContainer("userDc")
class UserSettingsEdit : StandardEditor<User>(), HasMeasurementSet {
    @Autowired
    private lateinit var timeZoneField: ComboBox<String>

    @Subscribe
    private fun onInit(@Suppress("UNUSED_PARAMETER") event: InitEvent) {
        timeZoneField.setOptionsList(listOf(*TimeZone.getAvailableIDs()))
    }
}