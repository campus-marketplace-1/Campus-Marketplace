package com.campusmarketplace.security;

public final class AccessControl {

    private AccessControl() {}

    /**
     * Returns true if {@code userRole} is at least as privileged as {@code required}.
     * ADMINISTRATOR also satisfies STUDENT checks; STUDENT never satisfies
     * ADMINISTRATOR checks. If either role is null, access is denied (deny by default).
     */
    public static boolean hasAtLeastRole(Role userRole, Role required) {
        if (userRole == null || required == null) {
            return false;
        }
        return switch (required) {
            case STUDENT -> userRole == Role.STUDENT || userRole == Role.ADMINISTRATOR;
            case ADMINISTRATOR -> userRole == Role.ADMINISTRATOR;
        };
    }
}
