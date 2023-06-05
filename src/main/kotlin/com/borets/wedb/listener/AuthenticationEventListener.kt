package com.borets.wedb.listener

import io.jmix.core.session.SessionData
import org.springframework.beans.factory.ObjectProvider
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.context.event.EventListener
import org.springframework.security.authentication.event.InteractiveAuthenticationSuccessEvent
import org.springframework.stereotype.Component

@Component("wedb_AuthenticationEventListener")
open class AuthenticationEventListener {
    @Autowired
    private lateinit var sessionDataProvider: ObjectProvider<SessionData>

    @EventListener
    open fun onInteractiveAuthenticationSuccess(event: InteractiveAuthenticationSuccessEvent) {
        val principal = event.authentication.principal
        sessionDataProvider.getObject().setAttribute("author", principal)
    }
}
