package com.taskmanagement.service;

import com.taskmanagement.factory.UserRoleFactory;
import com.taskmanagement.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Authentication and Authorization Service.
 * Manages user sessions and permissions.
 */
public class AuthService {
    private static AuthService instance;
    private final List<User> users;
    private User currentUser;

    private AuthService() {
        this.users = new ArrayList<>();
        initializeDefaultUsers();
    }

    public static synchronized AuthService getInstance() {
        if (instance == null) {
            instance = new AuthService();
        }
        return instance;
    }

    private void initializeDefaultUsers() {
        // Create default admin user
        users.add(UserRoleFactory.createAdmin("admin-001", "System Admin", "admin@taskify.com"));
        users.add(UserRoleFactory.createDeveloper("dev-001", "John Developer", "john@taskify.com", "Java", "Backend"));
        users.add(UserRoleFactory.createTester("test-001", "Jane Tester", "jane@taskify.com", "QA"));
    }

    /**
     * Authenticates a user by email (simplified for demo).
     */
    public boolean login(String email) {
        Optional<User> user = findUserByEmail(email);
        if (user.isPresent() && user.get().isActive()) {
            currentUser = user.get();
            return true;
        }
        return false;
    }

    /**
     * Logs out the current user.
     */
    public void logout() {
        currentUser = null;
    }

    /**
     * Checks if a user is currently logged in.
     */
    public boolean isLoggedIn() {
        return currentUser != null;
    }

    /**
     * Gets the currently logged-in user.
     */
    public User getCurrentUser() {
        return currentUser;
    }

    /**
     * Checks if current user has a specific permission.
     */
    public boolean hasPermission(String permission) {
        return currentUser != null && currentUser.hasPermission(permission);
    }

    /**
     * Checks if current user can perform an action.
     */
    public boolean canCreateTask() {
        return hasPermission("CREATE_TASK");
    }

    public boolean canEditTask() {
        return hasPermission("EDIT_TASK");
    }

    public boolean canDeleteTask() {
        return hasPermission("DELETE_TASK");
    }

    public boolean canManageUsers() {
        return hasPermission("MANAGE_USERS");
    }

    /**
     * Registers a new user.
     */
    public void registerUser(User user) {
        if (findUserByEmail(user.getEmail()).isEmpty()) {
            users.add(user);
        }
    }

    /**
     * Finds a user by email.
     */
    public Optional<User> findUserByEmail(String email) {
        return users.stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }

    /**
     * Finds a user by ID.
     */
    public Optional<User> findUserById(String userId) {
        return users.stream()
                .filter(u -> u.getUserId().equals(userId))
                .findFirst();
    }

    /**
     * Gets all registered users.
     */
    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }

    /**
     * Deactivates a user.
     */
    public boolean deactivateUser(String userId) {
        if (!canManageUsers()) return false;
        
        Optional<User> user = findUserById(userId);
        if (user.isPresent()) {
            user.get().setActive(false);
            return true;
        }
        return false;
    }

    /**
     * For testing - reset instance.
     */
    public static synchronized void resetInstance() {
        instance = null;
    }
}
