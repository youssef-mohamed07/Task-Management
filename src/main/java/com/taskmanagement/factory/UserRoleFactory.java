package com.taskmanagement.factory;

import com.taskmanagement.model.*;

public class UserRoleFactory {

    public enum UserRole { ADMIN, DEVELOPER, TESTER }

    public static User create(UserRole role, String userId, String name, String email) {
        return switch (role) {
            case ADMIN -> new Admin(userId, name, email);
            case DEVELOPER -> new Developer(userId, name, email);
            case TESTER -> new Tester(userId, name, email);
        };
    }

    public static User create(String role, String userId, String name, String email) {
        return create(UserRole.valueOf(role.toUpperCase()), userId, name, email);
    }

    public static Admin createAdmin(String userId, String name, String email) {
        return new Admin(userId, name, email);
    }

    public static Developer createDeveloper(String userId, String name, String email, String language, String specialization) {
        return new Developer(userId, name, email, language, specialization);
    }

    public static Tester createTester(String userId, String name, String email, String testingType) {
        return new Tester(userId, name, email, testingType);
    }
}
