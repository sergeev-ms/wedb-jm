package com.borets.wedb.screen.login

import com.vaadin.ui.Dependency
import io.jmix.core.MessageTools
import io.jmix.core.Messages
import io.jmix.securityui.authentication.AuthDetails
import io.jmix.securityui.authentication.LoginScreenSupport
import io.jmix.ui.JmixApp
import io.jmix.ui.Notifications
import io.jmix.ui.action.Action
import io.jmix.ui.component.*
import io.jmix.ui.navigation.Route
import io.jmix.ui.screen.*
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.beans.factory.annotation.Value
import org.springframework.security.authentication.BadCredentialsException
import org.springframework.security.authentication.DisabledException
import org.springframework.security.authentication.LockedException
import java.util.*

@Suppress("SpringJavaInjectionPointsAutowiringInspection")
@UiController("wedb_BrandLogin")
@UiDescriptor("brand-login-screen.xml")
@Route(path = "login", root = true)
open class BrandLoginScreen : Screen() {
    @Autowired
    private lateinit var app: JmixApp
    @Autowired
    private lateinit var notifications: Notifications
    @Autowired
    private lateinit var messages: Messages
    @Autowired
    private lateinit var messageTools: MessageTools
    @Autowired
    private lateinit var loginScreenSupport: LoginScreenSupport

    @Autowired
    private lateinit var logoImage: Image<*>
    @Autowired
    private lateinit var usernameField: TextField<String>
    @Autowired
    private lateinit var passwordField: PasswordField
    @Autowired
    private lateinit var rememberMeCheckBox: CheckBox
    @Autowired
    private lateinit var localesField: ComboBox<Locale>
    @Value("\${ui.login.defaultUsername:}")
    private lateinit var defaultUsername: String
    @Value("\${ui.login.defaultPassword:}")
    private lateinit var defaultPassword: String

    private val log = LoggerFactory.getLogger(javaClass)

    @Subscribe
    private fun onInit(@Suppress("UNUSED_PARAMETER") event: InitEvent) {
        usernameField.focus()
        initLogoImage()
        initLocalesField()
        initDefaultCredentials()
        loadStyles()
    }

    private fun initLocalesField() {
        localesField.apply {
            setOptionsMap(messageTools.availableLocalesMap)
            value = app.locale
            addValueChangeListener(this@BrandLoginScreen::onLocalesFieldValueChangeEvent)
        }
    }

    private fun onLocalesFieldValueChangeEvent(event: HasValue.ValueChangeEvent<Locale>) {
        @Suppress("NULLABILITY_MISMATCH_BASED_ON_JAVA_ANNOTATIONS")
        app.locale = event.value
        UiControllerUtils.getScreenContext(this).screens
                .create(this.javaClass, OpenMode.ROOT)
                .show()
    }

    private fun initDefaultCredentials() {
        if (defaultUsername.isNotBlank() && "<disabled>" != defaultUsername) {
            usernameField.setValue(defaultUsername)
        } else {
            usernameField.setValue("")
        }
        if (defaultPassword.isNotBlank() && "<disabled>" != defaultPassword) {
            passwordField.value = defaultPassword
        } else {
            passwordField.value = ""
        }
    }

    @Subscribe("submit")
    private fun onSubmitActionPerformed(@Suppress("UNUSED_PARAMETER") event: Action.ActionPerformedEvent) {
        login()
    }

    private fun login() {
        val username = usernameField.value
        val password = passwordField.value
        if (username.isNullOrBlank() || password.isNullOrBlank()) {
            notifications.create(Notifications.NotificationType.WARNING)
                .withCaption(messages.getMessage(javaClass, "emptyUsernameOrPassword"))
                .show()
            return
        }
        try {
            loginScreenSupport.authenticate(
                AuthDetails.of(username, password)
                    .withLocale(localesField.value)
                    .withRememberMe(rememberMeCheckBox.isChecked), this
            )
        } catch (e: Exception) {
            when (e) {
                is BadCredentialsException,
                is DisabledException,
                is LockedException -> {
                    log.info("Login failed", e)
                    notifications.create(Notifications.NotificationType.ERROR)
                        .withCaption(messages.getMessage(javaClass, "loginFailed"))
                        .withDescription(messages.getMessage(javaClass, "badCredentials"))
                        .show()
                }
                else -> throw e
            }
        }
    }

    private fun loadStyles() {
        ScreenDependencyUtils.addScreenDependency(
            this,
            "vaadin://brand-login-screen/login.css", Dependency.Type.STYLESHEET
        )
    }

    private fun initLogoImage() {
        logoImage.setSource(RelativePathResource::class.java).path =
            "VAADIN/brand-login-screen/LevareLogoSmall.svg"
    }
}
