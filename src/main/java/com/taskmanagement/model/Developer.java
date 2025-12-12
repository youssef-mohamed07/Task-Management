package com.taskmanagement.model;

import java.util.Arrays;
import java.util.List;

/**
 * Developer user role for software development tasks.
 * Can create, edit, and work on development-related tasks.
 */
public class Developer extends User {
    private String programmingLanguage;
    private String specialization; // e.g., "Frontend", "Backend", "Full Stack"
    private int experienceYears;

    public Developer(String userId, String name, String email) {
        super(userId, name, email);
        this.programmingLanguage = "Java";
        this.specialization = "Full Stack";
        this.experienceYears = 0;
    }

    public Developer(String userId, String name, String email, 
                     String programmingLanguage, String specialization) {
        super(userId, name, email);
        this.programmingLanguage = programmingLanguage;
        this.specialization = specialization;
        this.experienceYears = 0;
    }

    @Override
    public String getRole() {
        return "DEVELOPER";
    }

    @Override
    public List<String> getPermissions() {
        return Arrays.asList(
            "CREATE_TASK",
            "EDIT_OWN_TASK",
            "VIEW_ASSIGNED_TASKS",
            "UPDATE_TASK_STATUS",
            "COMMENT_ON_TASKS",
            "VIEW_CODE_TASKS",
            "WORK_ON_BUGS",
            "WORK_ON_FEATURES"
        );
    }

    public String getProgrammingLanguage() {
        return programmingLanguage;
    }

    public void setProgrammingLanguage(String programmingLanguage) {
        this.programmingLanguage = programmingLanguage;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(int experienceYears) {
        this.experienceYears = experienceYears;
    }

    @Override
    public String toString() {
        return String.format("💻 %s [%s - %s]", super.toString(), 
            specialization, programmingLanguage);
    }
}
