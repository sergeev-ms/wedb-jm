package com.borets.wedb.helper

import com.borets.wedb.security.FullAccessRole
import io.jmix.core.security.CurrentAuthentication
import io.jmix.security.role.assignment.RoleAssignmentProvider
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.stereotype.Component

@Component
open class AccessHelper {
    @Autowired
    private lateinit var currentAuthentication: CurrentAuthentication

    @Autowired
    @Qualifier("sec_DatabaseRoleAssignmentProvider")
    private lateinit var roleAssignmentProvider: RoleAssignmentProvider

    fun isUserAdmin(): Boolean {
        val user = currentAuthentication.user
        return roleAssignmentProvider.getAssignmentsByUsername(user.username)
                .any { it.roleCode == FullAccessRole.CODE }
    }

}
