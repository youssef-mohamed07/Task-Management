package com.taskmanagement.service;

import com.taskmanagement.factory.UserRoleFactory;
import com.taskmanagement.model.User;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for AuthService - Authentication and Authorization.
 */
class AuthServiceTest {

    private AuthService authService;

    @BeforeEach
    void setUp() {
        AuthService.resetInstance();
        authService = AuthService.getInstance();
    }

    @AfterEach
    void tearDown() {
        authService.logout();
        AuthService.resetInstance();
    }

    @Test
    @DisplayName("Login with valid admin email")
    void testLoginAdmin() {
        boolean result = authService.login("admin@taskify.com");
        
        assertTrue(result);
        assertTrue(authService.isLoggedIn());
        assertEquals("ADMIN", authService.getCurrentUser().getRole());
    }

    @Test
    @DisplayName("Login with invalid email fails")
    void testLoginInvalidEmail() {
        boolean result = authService.login("invalid@email.com");
        
        assertFalse(result);
        assertFalse(authService.isLoggedIn());
    }

    @Test
    @DisplayName("Logout clears current user")
    void testLogout() {
        authService.login("admin@taskify.com");
        authService.logout();
        
        assertFalse(authService.isLoggedIn());
        assertNull(authService.getCurrentUser());
    }

    @Test
    @DisplayName("Admin has all permissions")
    void testAdminPermissions() {
        authService.login("admin@taskify.com");
        
        assertTrue(authService.canCreateTask());
        assertTrue(authService.canEditTask());
        assertTrue(authService.canDeleteTask());
        assertTrue(authService.canManageUsers());
    }

    @Test
    @DisplayName("Developer has limited permissions")
    void testDeveloperPermissions() {
        authService.login("john@taskify.com");
        
        assertTrue(authService.canCreateTask());
        assertFalse(authService.canDeleteTask()); // Developer can't delete
        assertFalse(authService.canManageUsers());
    }

    @Test
    @DisplayName("Register new user")
    void testRegisterUser() {
        User newUser = UserRoleFactory.createDeveloper(
            "dev-new", "New Dev", "newdev@taskify.com", "Python", "ML"
        );
        
        authService.registerUser(newUser);
        
        assertTrue(authService.findUserByEmail("newdev@taskify.com").isPresent());
    }

    @Test
    @DisplayName("Cannot register duplicate email")
    void testRegisterDuplicateEmail() {
        int initialCount = authService.getAllUsers().size();
        
        User duplicate = UserRoleFactory.createAdmin(
            "admin-dup", "Duplicate", "admin@taskify.com"
        );
        authService.registerUser(duplicate);
        
        assertEquals(initialCount, authService.getAllUsers().size());
    }

    @Test
    @DisplayName("Deactivate user requires permission")
    void testDeactivateUserPermission() {
        // Login as developer (no MANAGE_USERS permission)
        authService.login("john@taskify.com");
        
        boolean result = authService.deactivateUser("test-001");
        
        assertFalse(result);
    }

    @Test
    @DisplayName("Admin can deactivate user")
    void testAdminDeactivateUser() {
        authService.login("admin@taskify.com");
        
        boolean result = authService.deactivateUser("test-001");
        
        assertTrue(result);
        assertFalse(authService.findUserById("test-001").get().isActive());
    }
}
