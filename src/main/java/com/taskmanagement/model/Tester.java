package com.taskmanagement.model;

import java.util.Arrays;
import java.util.List;

/**
 * Tester user role for quality assurance and testing tasks.
 * Can create test cases, report bugs, and verify fixes.
 */
public class Tester extends User {
    private String testingType; // e.g., "Manual", "Automation", "Both"
    private List<String> testingTools;
    private int bugsFound;

    public Tester(String userId, String name, String email) {
        super(userId, name, email);
        this.testingType = "Manual";
        this.testingTools = Arrays.asList("JUnit");
        this.bugsFound = 0;
    }

    public Tester(String userId, String name, String email, String testingType) {
        super(userId, name, email);
        this.testingType = testingType;
        this.testingTools = Arrays.asList("JUnit", "Selenium");
        this.bugsFound = 0;
    }

    @Override
    public String getRole() {
        return "TESTER";
    }

    @Override
    public List<String> getPermissions() {
        return Arrays.asList(
            "CREATE_BUG",
            "VIEW_ASSIGNED_TASKS",
            "UPDATE_TASK_STATUS",
            "COMMENT_ON_TASKS",
            "CREATE_TEST_CASES",
            "VERIFY_FIXES",
            "VIEW_TEST_RESULTS",
            "REPORT_ISSUES"
        );
    }

    /** Gets the testing type (Manual, Automation, Both). */
    public String getTestingType() {
        return testingType;
    }

    /** Sets the testing type. */
    public void setTestingType(String testingType) {
        this.testingType = testingType;
    }

    /** Gets the list of testing tools used. */
    public List<String> getTestingTools() {
        return testingTools;
    }

    /** Sets the list of testing tools. */
    public void setTestingTools(List<String> testingTools) {
        this.testingTools = testingTools;
    }

    /** Gets the total bugs found by this tester. */
    public int getBugsFound() {
        return bugsFound;
    }

    /** Increments the bugs found counter. */
    public void incrementBugsFound() {
        this.bugsFound++;
    }

    /** Sets the bugs found count. */
    public void setBugsFound(int bugsFound) {
        this.bugsFound = bugsFound;
    }

    @Override
    public String toString() {
        return String.format("[QA] %s [%s Testing - Bugs Found: %d]", 
            super.toString(), testingType, bugsFound);
    }
}
