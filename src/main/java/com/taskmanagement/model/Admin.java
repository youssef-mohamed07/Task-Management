package com.taskmanagement.model;

import java.util.Arrays;
import java.util.List;

/**
 * Admin user role with full system permissions.
 * Can manage users, configure system settings, and oversee all tasks.
 */
public class Admin extends User {
    private boolean canManageUsers;
    private boolean canConfigureSystem;

    public Admin(String userId, String name, String email) {
        super(userId, name, email);
        this.canManageUsers = true;
        this.canConfigureSystem = true;
    }

    @Override
    public String getRole() {
        return "ADMIN";
    }

    @Override
    public List<String> getPermissions() {
        return Arrays.asList(
            "CREATE_TASK",
            "EDIT_TASK",
            "DELETE_TASK",
            "VIEW_ALL_TASKS",
            "ASSIGN_TASKS",
            "MANAGE_USERS",
            "CONFIGURE_SYSTEM",
            "VIEW_REPORTS",
            "EXPORT_DATA",
            "MANAGE_ROLES"
        );
    }

    /** Checks if admin can manage users. */
    public boolean canManageUsers() {
        return canManageUsers;
    }

    /** Sets user management permission. */
    public void setCanManageUsers(boolean canManageUsers) {
        this.canManageUsers = canManageUsers;
    }

    /** Checks if admin can configure system. */
    public boolean canConfigureSystem() {
        return canConfigureSystem;
    }

    /** Sets system configuration permission. */
    public void setCanConfigureSystem(boolean canConfigureSystem) {
        this.canConfigureSystem = canConfigureSystem;
    }

    @Override
    public String toString() {
        return "[ADMIN] " + super.toString();
    }
}
