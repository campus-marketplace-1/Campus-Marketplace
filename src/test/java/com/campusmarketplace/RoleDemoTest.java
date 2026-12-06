package com.campusmarketplace;

import com.campusmarketplace.security.Role;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RoleDemoTest {

    @Test
    void studentCanDoStudentAction() {
        assertTrue(RoleDemo.studentAction(Role.STUDENT).startsWith("OK"));
    }

    @Test
    void adminCanDoAdminAction() {
        assertTrue(RoleDemo.adminAction(Role.ADMINISTRATOR).startsWith("OK"));
    }

    @Test
    void studentCannotDoAdminAction() {
        assertTrue(RoleDemo.adminAction(Role.STUDENT).startsWith("DENIED"));
    }

    @Test
    void nullRoleIsDeniedForBothActions() {
        assertTrue(RoleDemo.studentAction(null).startsWith("DENIED"));
        assertTrue(RoleDemo.adminAction(null).startsWith("DENIED"));
    }
}
