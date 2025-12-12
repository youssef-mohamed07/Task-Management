# Task Management Application

A comprehensive Java Swing desktop application demonstrating **7 Design Patterns** in a real-world task management system with a modern GUI.

## Overview

This application is a full-featured task management system built with Java Swing that implements industry-standard design patterns. It supports multiple task types, user role management, real-time notifications, and a professional user interface.

## Design Patterns Implemented

### 1. **Singleton Pattern**
**Classes**: 
- `TaskManager` - Central task management service
- `NotificationSystem` - Centralized notification handler

**Purpose**: Ensures only one instance exists throughout the application, providing a global access point for task management and notifications.

**Benefits**:
- Prevents multiple instances that could cause data inconsistency
- Provides centralized control over tasks and notifications
- Thread-safe implementation with double-checked locking

**Location**: 
- `com.taskmanagement.service.TaskManager`
- `com.taskmanagement.service.NotificationSystem`

**How it works**: Uses private constructor and static getInstance() method. When getInstance() is called, it checks if an instance exists; if not, creates one in a thread-safe manner.

### 2. **Factory Pattern**
**Classes**: 
- `TaskFactory` - Creates 6 different task types
- `UserRoleFactory` - Creates 3 different user roles

**Purpose**: Creates objects without exposing instantiation logic, allowing the system to create different types of tasks and users based on type parameters.

**Task Types Created**:
1. Normal Task - Standard task
2. Urgent Task - High priority task with deadline
3. Recurring Task - Repeating task with frequency
4. Bug Task - Software bug with severity level
5. Feature Task - New feature request with category
6. Improvement Task - Enhancement with improvement type

**User Roles Created**:
1. Admin - Full system access
2. Developer - Task execution and code-related permissions
3. Tester - Testing and quality assurance permissions

**Benefits**:
- Simplifies object creation
- Makes it easy to add new task/user types
- Encapsulates object creation logic

**Location**: 
- `com.taskmanagement.factory.TaskFactory`
- `com.taskmanagement.factory.UserRoleFactory`

**How it works**: Uses enum-based factory methods. Client calls createTask(TaskType) or createUser(UserRole), and factory returns the appropriate concrete implementation.

### 3. **Observer Pattern**
**Interface**: `TaskObserver`

**Purpose**: Implements event-driven architecture where observers (views) automatically react to changes in the observed subject (TaskManager).

**How it works**:
- TaskManager maintains a list of TaskObserver objects
- When tasks are added, updated, or deleted, TaskManager notifies all registered observers
- Observers (like MainFrame) update their UI automatically

**Benefits**:
- Loose coupling between model and view
- Multiple observers can react to the same event
- Easy to add new observers without modifying TaskManager

**Location**: `com.taskmanagement.patterns.observer.TaskObserver`

**Real-world use**: When you add a task, the main table refreshes automatically without manual refresh calls.

### 4. **Strategy Pattern**
**Interface**: `TaskSortStrategy`

**Implementations**: 
- `SortByDateStrategy` - Sorts tasks by creation/due date
- `SortByPriorityStrategy` - Sorts tasks by priority level (HIGH → LOW)
- `SortByTitleStrategy` - Sorts tasks alphabetically by title
- `SortByStatusStrategy` - Sorts tasks by status (TO_DO → COMPLETED)

**Purpose**: Defines a family of algorithms (sorting methods) and makes them interchangeable at runtime.

**Benefits**:
- Easy to add new sorting algorithms
- Sorting behavior can be changed dynamically
- Eliminates conditional statements for different sorts

**Location**: `com.taskmanagement.patterns.strategy`

**How it works**: TaskController holds a reference to TaskSortStrategy. When user selects a sort option, controller swaps the strategy and executes the new sort() method.

### 5. **Command Pattern**
**Interface**: `Command`

**Implementations**: 
- `AddTaskCommand` - Encapsulates task addition
- `DeleteTaskCommand` - Encapsulates task deletion
- `UpdateTaskCommand` - Encapsulates task modification

**Invoker**: `CommandInvoker` - Manages command history

**Purpose**: Encapsulates requests as objects, enabling parameterization of clients with different requests, queuing, and logging operations. Supports undo/redo functionality.

**Benefits**:
- Decouples sender and receiver of requests
- Enables undo/redo through command history
- Commands can be queued, logged, or serialized
- Easy to add new commands

**Location**: `com.taskmanagement.patterns.command`

**How it works**: Each user action (add/delete/update) creates a Command object. CommandInvoker stores these in history stacks. Undo reverses the last command; redo re-executes it.

### 6. **Decorator Pattern**
**Abstract Class**: `TaskDecorator`

**Implementations**: 
- `LoggingTaskDecorator` - Logs all task operations to console
- `ValidationTaskDecorator` - Validates task data before operations
- `NotificationTaskDecorator` - Triggers notifications for task changes

**Purpose**: Dynamically adds responsibilities to task objects without modifying their structure.

**Benefits**:
- Adds features without subclassing
- Decorators can be stacked (task can have logging + validation)
- Follows Open-Closed Principle (open for extension, closed for modification)

**Location**: `com.taskmanagement.patterns.decorator`

**How it works**: Decorator wraps a Task object and delegates method calls to it while adding extra behavior (like logging) before or after the delegation.

### 7. **MVC (Model-View-Controller) Pattern**
**Model**: 
- `Task`, `User` - Data entities
- `TaskManager`, `NotificationSystem` - Business logic

**View**: 
- `MainFrame` - Main window
- `TaskDialog` - Add/Edit dialog
- `UserManagementDialog` - User management interface
- `NotificationPanel` - Notification history
- `NotificationToast` - Toast popups
- `TaskTableModel`, `CustomTableRenderer` - Table components

**Controller**: 
- `TaskController` - Handles user interactions and updates model/view

**Purpose**: Separates application into three interconnected components for organized, maintainable code.

**Benefits**:
- Clear separation of concerns
- Multiple views can use the same model
- Easier testing (can test model without GUI)
- Improved maintainability

**Location**: 
- Model: `com.taskmanagement.model`, `com.taskmanagement.service`
- View: `com.taskmanagement.view`
- Controller: `com.taskmanagement.controller`

**How it works**: User interacts with View → Controller processes input → Controller updates Model → Model notifies View (via Observer) → View refreshes display.

## Project Structure

```
src/main/java/com/taskmanagement/
├── Main.java                          # Application entry point
├── controller/
│   └── TaskController.java            # MVC Controller - handles user actions
├── factory/
│   ├── TaskFactory.java               # Factory for 6 task types
│   └── UserRoleFactory.java           # Factory for 3 user roles
├── model/
│   ├── Task.java                      # Abstract base Task class
│   ├── NormalTask.java                # Standard task
│   ├── UrgentTask.java                # High priority task with deadline
│   ├── RecurringTask.java             # Repeating task with frequency
│   ├── BugTask.java                   # Bug report with severity
│   ├── FeatureTask.java               # Feature request with category
│   ├── ImprovementTask.java           # Enhancement with type
│   ├── User.java                      # Abstract base User class
│   ├── Admin.java                     # Admin role with full permissions
│   ├── Developer.java                 # Developer role
│   ├── Tester.java                    # Tester role
│   ├── TaskStatus.java                # Task status enum (TO_DO, IN_PROGRESS, etc.)
│   └── TaskPriority.java              # Task priority enum (LOW, MEDIUM, HIGH)
├── patterns/
│   ├── command/
│   │   ├── Command.java               # Command interface
│   │   ├── AddTaskCommand.java        # Command to add task
│   │   ├── DeleteTaskCommand.java     # Command to delete task
│   │   ├── UpdateTaskCommand.java     # Command to update task
│   │   └── CommandInvoker.java        # Manages command history (undo/redo)
│   ├── decorator/
│   │   ├── TaskDecorator.java         # Base decorator class
│   │   ├── LoggingTaskDecorator.java  # Adds logging behavior
│   │   ├── ValidationTaskDecorator.java # Adds validation checks
│   │   └── NotificationTaskDecorator.java # Triggers notifications
│   ├── observer/
│   │   └── TaskObserver.java          # Observer interface for updates
│   └── strategy/
│       ├── TaskSortStrategy.java      # Strategy interface
│       ├── SortByDateStrategy.java    # Sort by creation/due date
│       ├── SortByPriorityStrategy.java # Sort by priority level
│       ├── SortByTitleStrategy.java   # Sort alphabetically
│       └── SortByStatusStrategy.java  # Sort by task status
├── service/
│   ├── TaskManager.java               # Singleton - manages all tasks
│   └── NotificationSystem.java        # Singleton - handles notifications
└── view/
    ├── MainFrame.java                 # Main application window with menu/toolbar
    ├── TaskDialog.java                # Add/Edit task dialog
    ├── UserManagementDialog.java      # User management interface
    ├── NotificationPanel.java         # Notification history table
    ├── NotificationToast.java         # Toast popup notifications
    ├── TaskTableModel.java            # Table model for task display
    ├── CustomTableRenderer.java       # Custom cell renderer
    ├── ModernButton.java              # Styled button component
    └── ColorScheme.java               # Application color constants
```

## Features

### Task Management
- **6 Task Types**: Normal, Urgent, Recurring, Bug, Feature, Improvement
- **Add Tasks**: Create tasks with title, description, priority, status, and type-specific properties
- **Edit Tasks**: Modify existing task properties
- **Delete Tasks**: Remove tasks with confirmation
- **Undo/Redo**: Full command history with undo and redo support
- **Sort Tasks**: Sort by Date, Priority, Title, or Status
- **Filter Tasks**: Filter by status (All, To Do, In Progress, Completed, Cancelled)
- **Task Search**: Quick search functionality
- **Drag and Drop**: Intuitive task reordering

### User Management
- **3 User Roles**: Admin, Developer, Tester
- **Role-Based Permissions**: Each role has specific access rights
- **User Creation**: Add users with name, email, and role
- **User Listing**: Table view of all users with their details
- **User Deletion**: Remove users from the system

### Notification System
- **Real-time Notifications**: Toast popups appear for important events
- **Notification History**: Table view of all past notifications
- **Event Types**: Task added, updated, deleted, user added, user removed
- **Auto-dismiss**: Notifications automatically close after 4 seconds
- **Manual Close**: Click X button to dismiss immediately
- **Clear History**: Clear all notifications with confirmation

### User Interface
- **Modern Design**: Clean, professional interface with custom color scheme
- **Menu Bar**: File, Users, Notifications, Help menus
- **Toolbar**: Quick access buttons for common operations
- **Table View**: Professional tables with custom renderers
- **Responsive Layout**: Adapts to window resizing
- **Modal Dialogs**: User-friendly input dialogs
- **Status Bar**: Shows application status and statistics

## Requirements

- **Java**: JDK 17 or higher
- **Operating System**: Windows, macOS, or Linux
- **Memory**: Minimum 512 MB RAM
- **Display**: Minimum 1024x768 resolution

## Installation & Setup

### Option 1: Command Line (Quick Start)

1. **Navigate to project directory**:
   ```bash
   cd E:\SW
   ```

2. **Compile all Java files**:
   ```bash
   javac -encoding UTF-8 -d bin -sourcepath src\main\java src\main\java\com\taskmanagement\Main.java
   ```

3. **Run the application**:
   ```bash
   java -cp bin com.taskmanagement.Main
   ```

### Option 2: PowerShell Script (Recommended)

1. **Create and run compile script**:
   ```powershell
   # Stop any running Java processes
   Get-Process java -ErrorAction SilentlyContinue | Stop-Process -Force
   
   # Compile all source files
   javac -encoding UTF-8 -d bin -sourcepath src\main\java src\main\java\com\taskmanagement\Main.java
   
   # Run the application
   java -cp bin com.taskmanagement.Main
   ```

### Option 3: Using Maven

1. **Install dependencies**:
   ```bash
   mvn clean install
   ```

2. **Compile the project**:
   ```bash
   mvn compile
   ```

3. **Run the application**:
   ```bash
   mvn exec:java -Dexec.mainClass="com.taskmanagement.Main"
   ```

4. **Package as JAR** (optional):
   ```bash
   mvn clean package
   java -jar target/task-management-app-1.0.0.jar
   ```

## How to Use

### Task Operations

1. **Add a Task**: 
   - Click "Add Task" button in toolbar
   - Fill in task details (title, description, priority, status, type)
   - For Bug tasks: Select severity level
   - For Feature tasks: Enter category
   - For Improvement tasks: Select improvement type
   - Click "Save"

2. **Edit a Task**: 
   - Select a task in the table
   - Click "Edit Task" button (or double-click the task row)
   - Modify task details
   - Click "Save"

3. **Delete a Task**: 
   - Select one or more tasks
   - Click "Delete Task" button
   - Confirm deletion

4. **Undo/Redo**: 
   - Click "Undo" to reverse last action
   - Click "Redo" to replay undone action
   - Command history is maintained throughout session

5. **Sort Tasks**: 
   - Select sorting option from "Sort By" dropdown
   - Options: Date, Priority, Title, Status
   - Table updates immediately

6. **Filter Tasks**: 
   - Select filter from "Filter" dropdown
   - Options: All, To Do, In Progress, Completed, Cancelled
   - Only matching tasks are displayed

### User Management

1. **Open User Management**:
   - Click "Users" menu → "Manage Users"
   - Or click "Users" toolbar button

2. **Add a User**:
   - Click "Add User" button
   - Enter name, email
   - Select role (Admin, Developer, Tester)
   - Click "OK"

3. **Remove a User**:
   - Select user in the table
   - Click "Remove User" button
   - Confirm deletion

4. **View User Details**:
   - Table shows: Name, Email, Role, Permissions
   - Scroll horizontally to see all columns

### Notifications

1. **View Notification Toast**:
   - Appears in bottom-right corner for 4 seconds
   - Shows task/user operations
   - Click "X" to dismiss immediately

2. **Open Notification History**:
   - Click "Notifications" menu → "View Notifications"
   - Or click "Notifications" toolbar button

3. **View Past Notifications**:
   - Table shows: #, Time, Message
   - Scroll to see all notifications

4. **Clear Notifications**:
   - Click "Clear" button
   - Confirm to remove all notifications

### Keyboard Shortcuts

- **Ctrl+N**: Add new task
- **Ctrl+E**: Edit selected task
- **Delete**: Delete selected task(s)
- **Ctrl+Z**: Undo last action
- **Ctrl+Y**: Redo last undone action
- **F5**: Refresh task list

## Design Pattern Benefits

### Singleton Pattern
- **Single Source of Truth**: One TaskManager/NotificationSystem instance prevents data conflicts
- **Global Access**: Any component can access the manager without passing references
- **Resource Management**: Controls resource usage (memory, connections)
- **Thread Safety**: Implemented with synchronized blocks for concurrent access

### Factory Pattern
- **Maintainability**: Adding new task/user types requires minimal code changes
- **Extensibility**: Easy to introduce Bug, Feature, Improvement tasks without modifying clients
- **Encapsulation**: Object creation logic is centralized and hidden
- **Flexibility**: Can easily change how objects are created (pooling, caching, etc.)

### Observer Pattern
- **Loose Coupling**: TaskManager doesn't need to know about specific views
- **Dynamic Subscriptions**: Views can register/unregister at runtime
- **Broadcast Communication**: One change notifies multiple observers automatically
- **Testability**: Can test model and view independently

### Strategy Pattern
- **Runtime Flexibility**: Change sorting behavior without recompiling
- **Open-Closed Principle**: Add new strategies without modifying existing code
- **Eliminate Conditionals**: No if-else chains for different sorts
- **Reusability**: Strategies can be used in different contexts

### Command Pattern
- **Undo/Redo**: Complete operation history with reverse execution
- **Queuing**: Commands can be queued for batch execution
- **Logging**: Easy to log all operations for auditing
- **Macro Commands**: Combine multiple commands into one

### Decorator Pattern
- **Runtime Composition**: Add logging/validation without modifying Task class
- **Single Responsibility**: Each decorator handles one concern
- **Stackable**: Can combine multiple decorators (logging + validation)
- **Non-intrusive**: Original Task class remains unchanged

### MVC Pattern
- **Separation of Concerns**: Business logic, UI, and control flow are independent
- **Multiple Views**: Same model can power different views (table, chart, export)
- **Testability**: Can unit test model without UI framework
- **Parallel Development**: Team members can work on M, V, C simultaneously

## Architecture Diagram

```
┌─────────────────────────────────────────────────────────────┐
│                         VIEW LAYER                          │
│  ┌──────────┐  ┌──────────────┐  ┌───────────────────┐    │
│  │MainFrame │  │  TaskDialog  │  │UserMgmtDialog     │    │
│  └────┬─────┘  └──────┬───────┘  └─────────┬─────────┘    │
│       │               │                     │               │
└───────┼───────────────┼─────────────────────┼───────────────┘
        │               │                     │
        ▼               ▼                     ▼
┌─────────────────────────────────────────────────────────────┐
│                     CONTROLLER LAYER                        │
│              ┌──────────────────────┐                       │
│              │   TaskController     │                       │
│              │  (MVC Controller)    │                       │
│              └──────────┬───────────┘                       │
└─────────────────────────┼───────────────────────────────────┘
                          │
        ┌─────────────────┼─────────────────┐
        ▼                 ▼                 ▼
┌──────────────┐  ┌──────────────┐  ┌──────────────┐
│   Command    │  │   Factory    │  │   Strategy   │
│   Pattern    │  │   Pattern    │  │   Pattern    │
│              │  │              │  │              │
│ AddTask      │  │ TaskFactory  │  │ SortByDate   │
│ DeleteTask   │  │ UserFactory  │  │ SortByPrio   │
│ UpdateTask   │  │              │  │              │
└──────┬───────┘  └──────┬───────┘  └──────────────┘
       │                 │
       ▼                 ▼
┌─────────────────────────────────────────────────────────────┐
│                      MODEL/SERVICE LAYER                    │
│  ┌──────────────────┐         ┌────────────────────┐       │
│  │  TaskManager     │◄────────┤   Observer         │       │
│  │  (Singleton)     │         │   Pattern          │       │
│  └────────┬─────────┘         └────────────────────┘       │
│           │                                                 │
│  ┌────────┴─────────┐         ┌────────────────────┐       │
│  │NotificationSystem│         │    Decorator       │       │
│  │  (Singleton)     │         │    Pattern         │       │
│  └──────────────────┘         │ Logging/Validation │       │
│                               └────────────────────┘       │
│  ┌──────────────────────────────────────────────┐         │
│  │  MODEL: Task, User, Priority, Status         │         │
│  └──────────────────────────────────────────────┘         │
└─────────────────────────────────────────────────────────────┘
```

## Key Design Decisions

1. **Why Singleton for TaskManager?**
   - Ensures all components work with the same task collection
   - Prevents duplicate data and synchronization issues
   - Provides centralized control and easier debugging

2. **Why Factory for Tasks/Users?**
   - Adding new task types (Bug, Feature) doesn't require changing existing code
   - Simplifies object creation in dialogs and controllers
   - Encapsulates type-specific initialization logic

3. **Why Observer for UI Updates?**
   - UI automatically refreshes when model changes
   - No need to manually call refresh() everywhere
   - Supports multiple views (could add chart view, export view, etc.)

4. **Why Strategy for Sorting?**
   - Users can change sort order at runtime
   - Easy to add new sort criteria (by assignee, by tag, etc.)
   - Keeps sorting logic separate from UI and model

5. **Why Command for Operations?**
   - Enables undo/redo functionality essential for user experience
   - Can log all operations for auditing
   - Could extend to support macros or scripting

6. **Why Decorator for Task Enhancements?**
   - Logging and validation can be added/removed dynamically
   - Doesn't pollute Task class with cross-cutting concerns
   - Can mix and match decorators as needed

7. **Why MVC for Overall Structure?**
   - Industry-standard pattern well-understood by developers
   - Clear separation makes testing and maintenance easier
   - Enables parallel development of different layers

## Testing

### Manual Testing
1. Test all task operations (add, edit, delete, undo, redo)
2. Test all sorting options with various task sets
3. Test filtering with different status values
4. Test user management operations
5. Test notification system (toast and history)
6. Test with different task types (Bug, Feature, Improvement)

### Design Pattern Verification
- **Singleton**: Try to create multiple TaskManager instances (should get same instance)
- **Factory**: Create all 6 task types through factory methods
- **Observer**: Add task and verify UI updates automatically
- **Strategy**: Switch between all 4 sort strategies
- **Command**: Perform operations, undo them, redo them
- **Decorator**: Observe logging output when performing operations
- **MVC**: Verify changes in model reflect in view without direct coupling

## Troubleshooting

### Application Won't Start
- **Check Java Version**: Run `java -version` (must be 17+)
- **Check JAVA_HOME**: Ensure environment variable points to JDK 17+
- **Recompile**: Delete `bin/` and `target/` folders, recompile

### Compilation Errors
- **Encoding Issues**: Use `-encoding UTF-8` flag
- **Missing Classes**: Compile Main.java which triggers compilation of dependencies
- **Package Structure**: Ensure `src/main/java` structure is intact

### GUI Issues
- **Menu Not Visible**: Use toolbar buttons instead
- **Table Headers White**: Custom renderer should fix this
- **Notifications Not Showing**: Check bottom-right corner, verify NotificationSystem is initialized

### Performance Issues
- **Too Many Tasks**: Application handles thousands, but may slow with 10,000+
- **Memory**: Increase heap size with `java -Xmx1024m -cp bin com.taskmanagement.Main`

## Future Enhancements

- **Persistence**: Save tasks to database or file
- **Multi-user**: Support concurrent users with authentication
- **Task Assignment**: Assign tasks to specific users
- **Task Dependencies**: Define task dependencies and workflows
- **Charts/Reports**: Visualize task statistics
- **Export/Import**: Export tasks to CSV, JSON, XML
- **Themes**: Dark mode and custom color schemes
- **Plugins**: Plugin architecture for extensions
- **Cloud Sync**: Synchronize tasks across devices

## Documentation Files

- **README.md** (this file) - Complete project overview
- **DESIGN_PATTERNS.md** - Design pattern specifications
- **HOW_TO_RUN.md** - Detailed installation and running guide
- **TEAM_WORK_DIVISION.md** - Team collaboration structure for 6 developers
- **APPLICATION_DOCUMENTATION.md** - Comprehensive technical documentation

## Contributing

This project demonstrates design patterns for educational purposes. To contribute:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/NewPattern`)
3. Follow existing code style and patterns
4. Add tests for new functionality
5. Commit changes (`git commit -m 'Add new pattern'`)
6. Push to branch (`git push origin feature/NewPattern`)
7. Open a Pull Request

## Code Style Guidelines

- **Naming**: Use descriptive names (PascalCase for classes, camelCase for methods)
- **Comments**: Document complex logic and design pattern usage
- **Formatting**: Use 4 spaces for indentation, no tabs
- **Packages**: Follow package-by-feature structure
- **Patterns**: Clearly mark which pattern each class implements

## Team Collaboration

For team projects, see [TEAM_WORK_DIVISION.md](TEAM_WORK_DIVISION.md) which divides work among 6 developers:

1. **Member 1**: Model layer (Task, User entities)
2. **Member 2**: Factory patterns (TaskFactory, UserRoleFactory)
3. **Member 3**: Service layer (TaskManager, NotificationSystem)
4. **Member 4**: Design patterns (Command, Strategy, Observer, Decorator)
5. **Member 5**: View layer (All GUI components)
6. **Member 6**: Controller and integration

## License

This is an educational demonstration project for learning design patterns in Java.

## Acknowledgments

- **Design Patterns**: Based on "Design Patterns: Elements of Reusable Object-Oriented Software" by Gang of Four
- **Java Swing**: Built with Java Swing GUI framework
- **MVC Pattern**: Following standard Model-View-Controller architecture

## Contact & Support

For questions, issues, or suggestions:
- Open an issue in the repository
- Review the documentation files
- Check troubleshooting section above

---

**Project**: Task Management System with Design Patterns  
**Language**: Java 17+  
**Framework**: Swing GUI  
**Patterns**: 7 (Singleton, Factory, Observer, Strategy, Command, Decorator, MVC)  
**Author**: Task Management Development Team  
**Date**: December 2025  
**Version**: 1.0.0

---

## Quick Reference

### Design Patterns Summary
| Pattern | Class/Interface | Purpose |
|---------|----------------|---------|
| **Singleton** | TaskManager, NotificationSystem | Single instance management |
| **Factory** | TaskFactory, UserRoleFactory | Object creation abstraction |
| **Observer** | TaskObserver | Event notification system |
| **Strategy** | TaskSortStrategy + 4 implementations | Interchangeable algorithms |
| **Command** | Command + 3 implementations | Operation encapsulation |
| **Decorator** | TaskDecorator + 3 implementations | Dynamic behavior addition |
| **MVC** | Model/View/Controller packages | Separation of concerns |

### Task Types
| Type | Description | Special Properties |
|------|-------------|-------------------|
| Normal | Standard task | Basic properties only |
| Urgent | High priority with deadline | Deadline date/time |
| Recurring | Repeating task | Frequency, recurrence count |
| Bug | Software defect | Severity level (CRITICAL, HIGH, MEDIUM, LOW) |
| Feature | New functionality | Category (UI, Backend, API, etc.) |
| Improvement | Enhancement | Type (Performance, UX, Security, etc.) |

### User Roles
| Role | Permissions |
|------|-------------|
| **Admin** | Manage Users, Manage Tasks, View Reports, System Settings, Delete Any Task |
| **Developer** | Create Tasks, Assign Tasks, Update Status, View Tasks, Code Review |
| **Tester** | Create Bug Reports, Update Test Status, View Tasks, Test Execution |

---

**Happy Coding! 🚀**
