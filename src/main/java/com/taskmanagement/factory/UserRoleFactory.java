package com.taskmanagement.factory;

import com.taskmanagement.model.*;

/**
 * Factory pattern: UserRoleFactory creates different types of users based on their roles.
 * This centralizes user creation logic for role-specific user objects 
 * (Admin, Developer, Tester) and allows for easy extension.
 */
public class UserRoleFactory {

    public enum UserRole {
        ADMIN,
        DEVELOPER,
        TESTER
    }

    /**
     * Creates a user based on the specified role.
     */
    public static User createUser(UserRole role, String userId, String name, String email) {
        return switch (role) {
            case ADMIN -> new Admin(userId, name, email);
            case DEVELOPER -> new Developer(userId, name, email);
            case TESTER -> new Tester(userId, name, email);
        };
    }

    /**
     * Creates an Admin user with full system permissions.
     */
    public static User createAdmin(String userId, String name, String email) {
        return new Admin(userId, name, email);
    }

    /**
     * Creates a Developer user with specified programming language and specialization.
     */
    public static User createDeveloper(String userId, String name, String email, 
                                       String programmingLanguage, String specialization) {
        return new Developer(userId, name, email, programmingLanguage, specialization);
    }

    /**
     * Creates a Developer user with default settings.
     */
    public static User createDeveloper(String userId, String name, String email) {
        return new Developer(userId, name, email);
    }

    /**
     * Creates a Tester user with specified testing type.
     */
    public static User createTester(String userId, String name, String email, String testingType) {
        return new Tester(userId, name, email, testingType);
    }

    /**
     * Creates a Tester user with default settings (Manual testing).
     */
    public static User createTester(String userId, String name, String email) {
        return new Tester(userId, name, email);
    }

    /**
     * Creates a user from a role string.
     * Useful for parsing user role from configuration or user input.
     */
    public static User createUserFromString(String roleString, String userId, String name, String email) {
        try {
            UserRole role = UserRole.valueOf(roleString.toUpperCase());
            return createUser(role, userId, name, email);
        } catch (IllegalArgumentException e) {
            // Default to Developer if role is not recognized
            System.err.println("Unknown role: " + roleString + ". Creating Developer user.");
            return createDeveloper(userId, name, email);
        }
    }

    /**
     * Validates if a role string is valid.
     */
    public static boolean isValidRole(String roleString) {
        try {
            UserRole.valueOf(roleString.toUpperCase());
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    /**
     * Returns all available user roles.
     */
    public static UserRole[] getAvailableRoles() {
        return UserRole.values();
    }
}
