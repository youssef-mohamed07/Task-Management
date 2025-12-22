package com.taskmanagement.factory;

import com.taskmanagement.model.*;

/**
 * Factory for creating different types of users based on their role.
 * Implements the Factory design pattern.
 */
public class UserRoleFactory {

    /**
     * Enum defining available user roles.
     */
    public enum UserRole { ADMIN, DEVELOPER, TESTER }

    /**
     * Creates a user with the specified role.
     */
    public static User create(UserRole role, String userId, String name, String email) {
        return switch (role) {
            case ADMIN -> new Admin(userId, name, email);
            case DEVELOPER -> new Developer(userId, name, email);
            case TESTER -> new Tester(userId, name, email);
        };
    }

    /**
     * Creates a user from a role string.
     */
    public static User create(String role, String userId, String name, String email) {
        return create(UserRole.valueOf(role.toUpperCase()), userId, name, email);
    }

    /**
     * Creates an admin user.
     */
    public static Admin createAdmin(String userId, String name, String email) {
        return new Admin(userId, name, email);
    }

    /**
     * Creates a developer user with specialization details.
     */
    public static Developer createDeveloper(String userId, String name, String email, String language, String specialization) {
        return new Developer(userId, name, email, language, specialization);
    }

    /**
     * Creates a tester user with testing type.
     */
    public static Tester createTester(String userId, String name, String email, String testingType) {
        return new Tester(userId, name, email, testingType);
    }
}
