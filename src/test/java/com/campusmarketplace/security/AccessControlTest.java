package com.campusmarketplace.security;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AccessControlTest {

    @Test
    void adminPassesAdminCheck() {
        assertTrue(AccessControl.hasAtLeastRole(Role.ADMINISTRATOR, Role.ADMINISTRATOR));
    }

    @Test
    void studentFailsAdminCheck() {
        assertFalse(AccessControl.hasAtLeastRole(Role.STUDENT, Role.ADMINISTRATOR));
    }

    @Test
    void adminPassesStudentCheck() {
        assertTrue(AccessControl.hasAtLeastRole(Role.ADMINISTRATOR, Role.STUDENT));
    }

    @Test
    void studentPassesStudentCheck() {
        assertTrue(AccessControl.hasAtLeastRole(Role.STUDENT, Role.STUDENT));
    }

    @Test
    void nullUserRoleIsDenied() {
        assertFalse(AccessControl.hasAtLeastRole(null, Role.STUDENT));
    }

    @Test
    void nullRequiredRoleIsDenied() {
        assertFalse(AccessControl.hasAtLeastRole(Role.STUDENT, null));
    }
}
