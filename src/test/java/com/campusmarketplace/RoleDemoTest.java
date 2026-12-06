package com.campusmarketplace;

import com.campusmarketplace.security.Role;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RoleDemoTest {

    @Test
    void studentCanDoStudentAction() {
        assertEquals("OK: item list shown", RoleDemo.studentAction(Role.STUDENT));
    }

    @Test
    void adminCanDoAdminAction() {
        assertEquals("OK: item removed", RoleDemo.adminAction(Role.ADMINISTRATOR));
    }

    @Test
    void studentCannotDoAdminAction() {
        assertEquals("DENIED: admin action requires ADMINISTRATOR",
                RoleDemo.adminAction(Role.STUDENT));
    }

    @Test
    void nullRoleIsDeniedForBothActions() {
        assertEquals("DENIED: student action requires STUDENT or higher",
                RoleDemo.studentAction(null));
        assertEquals("DENIED: admin action requires ADMINISTRATOR",
                RoleDemo.adminAction(null));
    }
}
