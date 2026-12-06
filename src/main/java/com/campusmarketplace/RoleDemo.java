package com.campusmarketplace;

import com.campusmarketplace.security.AccessControl;
import com.campusmarketplace.security.Role;

/** Small demo of role-based access control for the Dec 15 presentation. */
public final class RoleDemo {

    private RoleDemo() {}

    /** Student action: browsing items needs at least the STUDENT role. */
    public static String studentAction(Role userRole) {
        if (!AccessControl.hasAtLeastRole(userRole, Role.STUDENT)) {
            return "DENIED: student action requires STUDENT or higher";
        }
        return "OK: item list shown";
    }

    /** Admin action: removing an item needs the ADMINISTRATOR role. */
    public static String adminAction(Role userRole) {
        if (!AccessControl.hasAtLeastRole(userRole, Role.ADMINISTRATOR)) {
            return "DENIED: admin action requires ADMINISTRATOR";
        }
        return "OK: item removed";
    }

    /** Prints the three cases shown in the demo. */
    public static void run() {
        System.out.println("--- Role check demo ---");
        System.out.println("Student  -> student action: " + studentAction(Role.STUDENT));
        System.out.println("Admin    -> admin action:   " + adminAction(Role.ADMINISTRATOR));
        System.out.println("Student  -> admin action:   " + adminAction(Role.STUDENT));
    }
}
