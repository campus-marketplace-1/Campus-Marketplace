package com.campusmarketplace.security;

public final class AccessControl {

    private AccessControl() {}

    public static boolean hasRole(Role userRole, Role required) {
        if (userRole == null || required == null) {
            return false;
        }
        if (required == Role.STUDENT) {
            return userRole == Role.STUDENT || userRole == Role.ADMINISTRATOR;
        }
        return userRole == Role.ADMINISTRATOR;
    }
}
