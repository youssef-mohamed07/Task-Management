# Task Management Pro - Complete Documentation

## Table of Contents
1. [Introduction](#introduction)
2. [Architecture Overview](#architecture-overview)
3. [Design Patterns Explained](#design-patterns-explained)
4. [Features & Functionality](#features--functionality)
5. [Code Structure](#code-structure)
6. [API Reference](#api-reference)
7. [User Guide](#user-guide)
8. [Developer Guide](#developer-guide)

---

## 1. Introduction

### About the Application
**Task Management Pro** is a desktop application for managing tasks, deadlines, and team collaboration. It demonstrates **7 design patterns** in a real-world software engineering context.

### Key Features
- ✅ Task CRUD operations (Create, Read, Update, Delete)
- ✅ Multiple task types (Normal, Urgent, Recurring, Bug, Feature, Improvement)
- ✅ User role management (Admin, Developer, Tester)
- ✅ Undo/Redo functionality
- ✅ Sorting and filtering
- ✅ Real-time notifications
- ✅ Modern Swing GUI

### Technologies Used
- **Language**: Java 17+
- **GUI Framework**: Swing
- **Build Tool**: Maven (optional)
- **Architecture**: MVC (Model-View-Controller)

---

## 2. Architecture Overview

### MVC Pattern

```
┌─────────────────────────────────────────────────────┐
│                      VIEW                           │
│  ┌────────────┐  ┌──────────────┐  ┌────────────┐ │
│  │ MainFrame  │  │ TaskDialog   │  │   Dialogs  │ │
│  └────────────┘  └──────────────┘  └────────────┘ │
└─────────────────────────────────────────────────────┘
                        ↕
┌─────────────────────────────────────────────────────┐
│                   CONTROLLER                        │
│              ┌──────────────────┐                   │
│              │ TaskController   │                   │
│              └──────────────────┘                   │
└─────────────────────────────────────────────────────┘
                        ↕
┌─────────────────────────────────────────────────────┐
│                     MODEL                           │
│  ┌────────┐  ┌──────────────┐  ┌──────────────┐   │
│  │ Task   │  │ TaskManager  │  │    User      │   │
│  └────────┘  └──────────────┘  └──────────────┘   │
└─────────────────────────────────────────────────────┘
```

### Package Structure

```
com.taskmanagement
├── Main.java                       # Entry point
├── model/                          # Data models
│   ├── Task.java                   # Base task
│   ├── BugTask.java               # Bug type
│   ├── FeatureTask.java           # Feature type
│   ├── ImprovementTask.java       # Improvement type
│   └── User.java                   # User models
├── view/                           # UI components
│   ├── MainFrame.java             # Main window
│   └── TaskDialog.java            # Dialogs
├── controller/                     # Controllers
│   └── TaskController.java        # Main controller
├── service/                        # Business logic
│   ├── TaskManager.java           # Singleton
│   └── NotificationSystem.java    # Singleton
├── factory/                        # Factory patterns
│   ├── TaskFactory.java           # Task creation
│   └── UserRoleFactory.java       # User creation
└── patterns/                       # Design patterns
    ├── observer/                   # Observer pattern
    ├── strategy/                   # Strategy pattern
    ├── command/                    # Command pattern
    └── decorator/                  # Decorator pattern
```

---

## 3. Design Patterns Explained

### 3.1 Singleton Pattern

**Purpose**: Ensure only one instance exists

**Implementation 1: TaskManager**
```java
public class TaskManager {
    private static TaskManager instance;
    
    private TaskManager() { } // Private constructor
    
    public static synchronized TaskManager getInstance() {
        if (instance == null) {
            instance = new TaskManager();
        }
        return instance;
    }
}
```

**Implementation 2: NotificationSystem**
```java
public class NotificationSystem {
    private static NotificationSystem instance;
    
    private NotificationSystem() { }
    
    public static NotificationSystem getInstance() {
        if (instance == null) {
            synchronized (NotificationSystem.class) {
                if (instance == null) {
                    instance = new NotificationSystem();
                }
            }
        }
        return instance;
    }
}
```

**Benefits**:
- Single point of truth for task data
- Centralized notification system
- Prevents data inconsistency

---

### 3.2 Factory Pattern

**Purpose**: Create objects without exposing creation logic

**Implementation 1: TaskFactory**
```java
public class TaskFactory {
    public enum TaskType {
        NORMAL, URGENT, RECURRING, BUG, FEATURE, IMPROVEMENT
    }
    
    public static Task createTask(TaskType type, ...) {
        return switch (type) {
            case BUG -> new BugTask(...);
            case FEATURE -> new FeatureTask(...);
            case IMPROVEMENT -> new ImprovementTask(...);
            // ... other types
        };
    }
}
```

**Implementation 2: UserRoleFactory**
```java
public class UserRoleFactory {
    public enum UserRole {
        ADMIN, DEVELOPER, TESTER
    }
    
    public static User createUser(UserRole role, ...) {
        return switch (role) {
            case ADMIN -> new Admin(...);
            case DEVELOPER -> new Developer(...);
            case TESTER -> new Tester(...);
        };
    }
}
```

**Benefits**:
- Easy to add new task types
- Centralized object creation
- Encapsulated instantiation logic

---

### 3.3 Observer Pattern

**Purpose**: Notify dependents of state changes

**Implementation**:
```java
public interface TaskObserver {
    void onTaskAdded(Task task);
    void onTaskUpdated(Task task);
    void onTaskDeleted(Task task);
    void onTasksCleared();
}

// TaskManager maintains observers
public class TaskManager {
    private List<TaskObserver> observers = new ArrayList<>();
    
    public void addObserver(TaskObserver observer) {
        observers.add(observer);
    }
    
    private void notifyTaskAdded(Task task) {
        for (TaskObserver observer : observers) {
            observer.onTaskAdded(task);
        }
    }
}
```

**Benefits**:
- Automatic UI updates
- Loose coupling between model and view
- Event-driven architecture

---

### 3.4 Strategy Pattern

**Purpose**: Define family of algorithms, make them interchangeable

**Implementation**:
```java
public interface TaskSortStrategy {
    List<Task> sort(List<Task> tasks);
}

public class SortByDateStrategy implements TaskSortStrategy {
    public List<Task> sort(List<Task> tasks) {
        return tasks.stream()
            .sorted(Comparator.comparing(Task::getDueDate))
            .toList();
    }
}

public class SortByPriorityStrategy implements TaskSortStrategy {
    public List<Task> sort(List<Task> tasks) {
        return tasks.stream()
            .sorted(Comparator.comparing(Task::getPriority))
            .toList();
    }
}
```

**Benefits**:
- Runtime algorithm selection
- Easy to add new sorting methods
- Open/Closed principle

---

### 3.5 Command Pattern

**Purpose**: Encapsulate requests as objects (enables undo/redo)

**Implementation**:
```java
public interface Command {
    void execute();
    void undo();
}

public class AddTaskCommand implements Command {
    private Task task;
    private TaskManager taskManager;
    
    public void execute() {
        taskManager.addTask(task);
    }
    
    public void undo() {
        taskManager.deleteTask(task);
    }
}

public class CommandInvoker {
    private Stack<Command> undoStack = new Stack<>();
    private Stack<Command> redoStack = new Stack<>();
    
    public void executeCommand(Command command) {
        command.execute();
        undoStack.push(command);
        redoStack.clear();
    }
    
    public void undo() {
        Command command = undoStack.pop();
        command.undo();
        redoStack.push(command);
    }
}
```

**Benefits**:
- Full undo/redo support
- Command history
- Decouples invoker from receiver

---

### 3.6 Decorator Pattern

**Purpose**: Add responsibilities dynamically

**Implementation**:
```java
public abstract class TaskDecorator extends Task {
    protected Task decoratedTask;
    
    public TaskDecorator(Task task) {
        this.decoratedTask = task;
    }
}

public class LoggingTaskDecorator extends TaskDecorator {
    public void setStatus(TaskStatus status) {
        System.out.println("Status changing from " + 
            decoratedTask.getStatus() + " to " + status);
        decoratedTask.setStatus(status);
    }
}
```

**Benefits**:
- Dynamic behavior addition
- Single Responsibility Principle
- Flexible alternative to subclassing

---

### 3.7 MVC Pattern

**Purpose**: Separation of concerns

**Components**:
- **Model**: Data and business logic (Task, TaskManager)
- **View**: UI components (MainFrame, TaskDialog)
- **Controller**: User input handling (TaskController)

**Benefits**:
- Testable components
- Parallel development
- Code reusability

---

## 4. Features & Functionality

### 4.1 Task Management

#### Task Types
1. **Normal Task**: Standard tasks
2. **Urgent Task**: High-priority tasks
3. **Recurring Task**: Repeated tasks (daily, weekly)
4. **Bug Task**: Software defects
   - Properties: severity, component, reproducibility
5. **Feature Task**: New functionality
   - Properties: category, story points, acceptance criteria
6. **Improvement Task**: Enhancements
   - Properties: type, target area, estimated impact

#### Task Operations
- **Create**: Add new tasks with all details
- **Read**: View tasks in sortable table
- **Update**: Edit existing tasks
- **Delete**: Remove tasks with confirmation

#### Task Properties
- Title
- Description
- Priority (Low, Medium, High, Urgent)
- Status (To Do, In Progress, Completed, Cancelled)
- Due Date
- Type
- Created Date

### 4.2 User Management

#### User Roles
1. **Admin**
   - Full system access
   - Manage users
   - Configure system
   - All task operations

2. **Developer**
   - Create/edit own tasks
   - Work on bugs/features
   - Programming specialization
   - View assigned tasks

3. **Tester**
   - Create bugs
   - Verify fixes
   - Test case creation
   - Testing type specialization

#### User Operations
- Add users with roles
- Assign tasks to users
- View user permissions
- Activate/deactivate users

### 4.3 Notifications

#### Notification Types
- Task Created
- Task Updated
- Task Deleted
- Task Due Soon
- Task Overdue

#### Notification Delivery
- **Toast**: Bottom-right popup (4-second auto-dismiss)
- **History**: Table view with timestamp and message
- **Console**: Developer logging

### 4.4 UI Features

#### Main Window
- Task table with columns: ID, Title, Status, Priority, Type, Due Date
- Toolbar: Add, Edit, Delete, Undo, Redo
- Sort dropdown
- Filter dropdown
- Users button
- Notifications button

#### Dialogs
- Add/Edit Task Dialog
- User Management Dialog
- Notification History Dialog

#### Styling
- Modern color scheme
- Custom button styles
- Table cell renderers
- Responsive layout

---

## 5. Code Structure

### 5.1 Model Layer

**Task Hierarchy**:
```
Task (abstract base)
├── NormalTask
├── UrgentTask
├── RecurringTask
├── BugTask
├── FeatureTask
└── ImprovementTask
```

**User Hierarchy**:
```
User (abstract base)
├── Admin
├── Developer
└── Tester
```

### 5.2 Service Layer

**Singleton Services**:
- `TaskManager`: Task CRUD and management
- `NotificationSystem`: Notification delivery and logging

### 5.3 Factory Layer

**Factories**:
- `TaskFactory`: Creates task objects
- `UserRoleFactory`: Creates user objects

### 5.4 Pattern Layer

**Patterns**:
- `observer/`: TaskObserver interface
- `strategy/`: Sorting strategies
- `command/`: Command pattern for undo/redo
- `decorator/`: Task decorators

### 5.5 View Layer

**UI Components**:
- `MainFrame`: Main application window
- `TaskDialog`: Add/edit task form
- `UserManagementDialog`: User management UI
- `NotificationPanel`: Notification history
- `NotificationToast`: Popup notification

### 5.6 Controller Layer

**Controller**:
- `TaskController`: Handles all user interactions

---

## 6. API Reference

### TaskManager API

```java
// Get singleton instance
TaskManager.getInstance()

// CRUD operations
void addTask(Task task)
void updateTask(Task task)
void deleteTask(Task task)
void deleteTaskById(String id)

// Queries
Optional<Task> findTaskById(String id)
List<Task> getAllTasks()
List<Task> getTasksByStatus(TaskStatus status)
int getTaskCount()

// Observer pattern
void addObserver(TaskObserver observer)
void removeObserver(TaskObserver observer)
```

### NotificationSystem API

```java
// Get singleton instance
NotificationSystem.getInstance()

// Notifications
void notify(String message)
void notifyTaskCreated(Task task)
void notifyTaskUpdated(Task task)
void notifyTaskDeleted(String taskTitle)
void notifyTaskDueSoon(Task task)
void notifyTaskOverdue(Task task)

// History
List<String> getNotificationLog()
void clearLog()

// Control
void enable()
void disable()
boolean isEnabled()
```

### TaskFactory API

```java
// Create tasks by type
Task createTask(TaskType type, String title, ...)
Task createBugTask(String title, ..., String severity)
Task createFeatureTask(String title, ..., String category)
Task createImprovementTask(String title, ..., String type)

// Specific factories
Task createNormalTask(...)
Task createUrgentTask(...)
Task createRecurringTask(..., String pattern)
```

### UserRoleFactory API

```java
// Create users by role
User createUser(UserRole role, String userId, ...)
User createAdmin(String userId, String name, String email)
User createDeveloper(String userId, ..., String lang, String spec)
User createTester(String userId, ..., String testingType)

// Utilities
User createUserFromString(String role, ...)
boolean isValidRole(String roleString)
UserRole[] getAvailableRoles()
```

---

## 7. User Guide

### Getting Started

1. **Launch Application**
   ```
   java -cp bin com.taskmanagement.Main
   ```

2. **Main Interface**
   - Task table shows all tasks
   - Toolbar buttons for actions
   - Dropdowns for sort/filter

### Adding a Task

1. Click "Add Task" button
2. Fill in form:
   - Title (required)
   - Description
   - Priority
   - Status
   - Type (Normal, Bug, Feature, etc.)
   - Due Date
3. Click "Save"
4. Toast notification appears

### Editing a Task

1. Select task in table
2. Click "Edit" button (or double-click row)
3. Modify fields
4. Click "Save"

### Deleting a Task

1. Select task
2. Click "Delete" button
3. Confirm deletion

### Using Undo/Redo

- Click "Undo" to reverse last action
- Click "Redo" to reapply

### Sorting Tasks

- Use "Sort" dropdown
- Select: Date, Priority, Title, or Status

### Filtering Tasks

- Use "Filter" dropdown
- Select status to filter

### Managing Users

1. Click "Users" button
2. Click "Add Admin/Developer/Tester"
3. Fill in user details
4. Click OK

### Viewing Notifications

1. Click "Notifications" button
2. See all notifications in table
3. Click "Refresh" to update
4. Click "Clear All" to delete history

---

## 8. Developer Guide

### Setup Development Environment

1. Install JDK 17+
2. Clone repository
3. Open in IDE (IntelliJ, Eclipse, VS Code)
4. Build project

### Adding a New Task Type

1. Create class extending `Task`:
```java
public class CustomTask extends Task {
    private String customField;
    
    public CustomTask(String title, ...) {
        super(title, ...);
    }
    
    public String getTaskType() {
        return "CUSTOM";
    }
}
```

2. Add to `TaskFactory`:
```java
case CUSTOM -> new CustomTask(...);
```

3. Update `TaskDialog` dropdown

### Adding a New Sort Strategy

1. Implement interface:
```java
public class SortByCustomStrategy implements TaskSortStrategy {
    public List<Task> sort(List<Task> tasks) {
        // Custom sorting logic
    }
}
```

2. Add to controller

### Extending Notifications

1. Add method to `NotificationSystem`:
```java
public void notifyCustomEvent(String details) {
    notify("Custom event: " + details);
}
```

2. Call from appropriate location

### Testing

Run unit tests:
```bash
mvn test
```

### Building

Build JAR:
```bash
mvn clean package
```

### Deployment

Create executable:
```bash
jpackage --input target --name TaskManagementPro \
  --main-jar taskmanagement.jar --main-class com.taskmanagement.Main
```

---

## Appendix

### Glossary

- **CRUD**: Create, Read, Update, Delete
- **MVC**: Model-View-Controller
- **Singleton**: Design pattern ensuring single instance
- **Factory**: Design pattern for object creation
- **Observer**: Design pattern for event notification
- **Strategy**: Design pattern for algorithm selection
- **Command**: Design pattern for encapsulating requests
- **Decorator**: Design pattern for adding responsibilities

### References

- Design Patterns: Gang of Four
- Effective Java: Joshua Bloch
- Java Swing Documentation
- Clean Code: Robert C. Martin

---

© 2025 Task Management Pro - Complete Documentation
Version 1.0
