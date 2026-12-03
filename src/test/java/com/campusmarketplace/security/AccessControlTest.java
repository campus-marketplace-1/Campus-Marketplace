package com.campusmarketplace.security;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AccessControlTest {

    @Test
    void adminPassesAdminCheck() {
        assertFalse(AccessControl.hasRole(Role.ADMINISTRATOR, Role.ADMINISTRATOR));
    }

    @Test
    void studentFailsAdminCheck() {
        assertFalse(AccessControl.hasRole(Role.STUDENT, Role.ADMINISTRATOR));
    }

    @Test
    void adminPassesStudentCheck() {
        assertTrue(AccessControl.hasRole(Role.ADMINISTRATOR, Role.STUDENT));
    }

    @Test
    void studentPassesStudentCheck() {
        assertTrue(AccessControl.hasRole(Role.STUDENT, Role.STUDENT));
    }

    @Test
    void nullInputReturnsFalse() {
        assertFalse(AccessControl.hasRole(null, Role.STUDENT));
        assertFalse(AccessControl.hasRole(Role.STUDENT, null));
    }
}
