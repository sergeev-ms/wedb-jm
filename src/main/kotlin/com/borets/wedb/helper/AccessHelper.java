package com.borets.wedb.helper;

import com.haulmont.cuba.core.global.UserSessionSource;
import com.haulmont.cuba.security.entity.UserRole;

import java.util.List;

public class AccessHelper {
    public static boolean isUserAdmin(UserSessionSource userSessionSource) {
        final List<UserRole> userRoles = userSessionSource.getUserSession().getUser().getUserRoles();
        return userRoles.stream().map(UserRole::getRoleName).anyMatch("system-full-access"::equals);
    }

    public static boolean isUserHasRole(UserSessionSource userSessionSource, String roleName) {
        return userSessionSource.getUserSession().getRoles().contains(roleName);
    }
}
