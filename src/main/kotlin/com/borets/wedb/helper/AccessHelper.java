package com.borets.wedb.helper;

import com.haulmont.cuba.core.global.UserSessionSource;

import java.util.List;

public class AccessHelper {
    public static boolean isUserAdmin(UserSessionSource userSessionSource) {
        final List<String> userRoles = userSessionSource.getUserSession().getRoles();
        return userRoles.stream().anyMatch("system-full-access"::equals);
    }

    public static boolean isUserHasRole(UserSessionSource userSessionSource, String roleName) {
        return userSessionSource.getUserSession().getRoles().contains(roleName);
    }
}
