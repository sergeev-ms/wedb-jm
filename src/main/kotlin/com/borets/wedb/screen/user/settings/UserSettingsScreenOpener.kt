package com.borets.wedb.screen.user.settings

import com.borets.wedb.entity.User
import io.jmix.core.security.CurrentAuthentication
import io.jmix.ui.AppUI
import io.jmix.ui.ScreenBuilders
import org.springframework.stereotype.Component
import javax.inject.Inject

@Component("wedb_UserSettingsScreenOpener")
class UserSettingsScreenOpener(private val screenBuilders: ScreenBuilders) {
    @Inject
    private lateinit var currentAuthentication: CurrentAuthentication

    fun openCurrentUserSettings() {
        screenBuilders.editor(User::class.java, AppUI.getCurrent()!!.topLevelWindowNN.frameOwner)
                .withScreenClass(UserSettingsEdit::class.java)
                .editEntity(currentAuthentication.user as User)
                .show()
    }
}