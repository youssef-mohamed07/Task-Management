# Task Management Pro - Design Patterns Implementation

**Description**: A desktop application for managing tasks with modern GUI, featuring multiple design patterns for scalability, maintainability, and clean architecture.

---

## Design Patterns Implemented

### 1. Singleton Pattern
**Purpose**: Ensures only one instance of critical components exists throughout the application lifecycle.

- **✅ IMPLEMENTED**: A **TaskManager** Singleton to ensure all task data is managed through a single point.
  - *Implementation*: `com.taskmanagement.service.TaskManager`
  - *Key Features*: Thread-safe using synchronized getInstance(), private constructor
  - *Benefit*: Centralized task management, prevents data inconsistency

- **✅ IMPLEMENTED**: A **NotificationSystem** Singleton to ensure consistent notification delivery across all tasks.
  - *Implementation*: `com.taskmanagement.service.NotificationSystem`
  - *Key Features*: Double-checked locking pattern, centralized notification logging
  - *Methods*: `notifyTaskCreated()`, `notifyTaskUpdated()`, `notifyTaskDeleted()`, `notifyTaskDueSoon()`, `notifyTaskOverdue()`
  - *Benefit*: Single point for all notifications, consistent message delivery

### 2. Factory Pattern
**Purpose**: Creates different types of objects without exposing instantiation logic.

- **✅ IMPLEMENTED**: A **Factory for Task Types** (Bug, Feature, Improvement, Normal, Urgent, Recurring) to create different task objects based on user input.
  - *Implementation*: `com.taskmanagement.factory.TaskFactory`
  - *Task Types*: 
    - `BugTask` - For tracking software bugs and defects (severity, component, reproducibility)
    - `FeatureTask` - For implementing new features (category, story points, acceptance criteria)
    - `ImprovementTask` - For code quality/performance enhancements (type, target area, impact)
    - `NormalTask` - Standard tasks
    - `UrgentTask` - High-priority urgent tasks
    - `RecurringTask` - Tasks with recurrence patterns
  - *Methods*: `createTask(TaskType)`, `createBugTask()`, `createFeatureTask()`, `createImprovementTask()`, etc.
  - *Benefit*: Easy to extend with new task types without modifying existing code

- **✅ IMPLEMENTED**: A **Factory for User Roles** (Admin, Developer, Tester) to create role-specific user objects for task assignments.
  - *Implementation*: `com.taskmanagement.factory.UserRoleFactory`
  - *User Roles*:
    - `Admin` - Full system permissions (manage users, configure system, all task operations)
    - `Developer` - Development tasks (create/edit tasks, work on bugs/features, programming language specialization)
    - `Tester` - QA tasks (create bugs, verify fixes, test cases, testing type specialization)
  - *Methods*: `createUser(UserRole)`, `createAdmin()`, `createDeveloper()`, `createTester()`, `createUserFromString()`
  - *Benefit*: Centralized user creation, role-based permissions, easy to add new roles

### 3. Observer Pattern
**Purpose**: Establishes one-to-many dependency where changes in one object notify all dependents.

- **Task**: Use Observer for **View Updates** to ensure the GUI automatically refreshes when task data changes.
  - *Implementation*: `com.taskmanagement.patterns.observer.TaskObserver`
  - *Benefit*: Loose coupling between model and view, automatic UI synchronization

- **Task**: Use Observer for **Notification System** to ensure consistent notification delivery across all tasks.
  - *Implementation*: `TaskManager` maintains observer list, notifies on CRUD operations
  - *Methods*: `onTaskAdded()`, `onTaskUpdated()`, `onTaskDeleted()`, `onTasksCleared()`

### 4. Strategy Pattern
**Purpose**: Defines a family of algorithms and makes them interchangeable at runtime.

- **Task**: A **Strategy for Sorting** (e.g., Sort by Date, Priority, Title, Status) to allow flexible task organization.
  - *Implementation*: `com.taskmanagement.patterns.strategy.TaskSortStrategy`
  - *Implementations*: `SortByDateStrategy`, `SortByPriorityStrategy`, `SortByTitleStrategy`, `SortByStatusStrategy`
  
- **Task**: A **Strategy for Filtering** to enable dynamic task filtering based on different criteria.
  - *Implementation*: Strategy pattern used in controller for filtering by status
  - *Benefit*: Easy to add new sorting/filtering algorithms without changing existing code

### 5. Command Pattern
**Purpose**: Encapsulates requests as objects, enabling undo/redo functionality.

- **Task**: Use Command for **Task Operations** (Add, Delete, Update) to enable undo/redo support.
  - *Implementation*: `com.taskmanagement.patterns.command.Command`
  - *Concrete Commands*: `AddTaskCommand`, `DeleteTaskCommand`, `UpdateTaskCommand`
  
- **Task**: A **CommandInvoker** to manage command execution history and support undo/redo operations.
  - *Implementation*: `com.taskmanagement.patterns.command.CommandInvoker`
  - *Features*: Execution stack, undo stack, history management

### 6. Decorator Pattern
**Purpose**: Adds responsibilities to objects dynamically without modifying their structure.

- **Task**: Use Decorator for **Task Enhancements** (e.g., Logging, Validation, Notifications) to add behaviors dynamically.
  - *Implementation*: `com.taskmanagement.patterns.decorator.TaskDecorator`
  - *Concrete Decorators*: 
    - `LoggingTaskDecorator` - Logs task changes
    - `ValidationTaskDecorator` - Validates task data
    - `NotificationTaskDecorator` - Adds notification alerts
  - *Benefit*: Add/remove features at runtime without changing task classes

### 7. MVC Pattern (Model-View-Controller)
**Purpose**: Separates application into three interconnected components for better organization.

- **Task**: Implement **MVC Architecture** to separate business logic, UI, and user interaction.
  - *Model*: `com.taskmanagement.model` - Task, TaskStatus, TaskPriority, etc.
  - *View*: `com.taskmanagement.view` - MainFrame, TaskDialog, TaskTableModel, etc.
  - *Controller*: `com.taskmanagement.controller.TaskController`
  - *Benefit*: Clear separation of concerns, easier testing and maintenance

---

## Pattern Interactions

- **Singleton + Observer**: TaskManager (Singleton) maintains observer list for view updates
- **Factory + Command**: Factory creates tasks, Command pattern handles operations on them
- **Strategy + MVC**: Controller uses Strategy pattern for sorting/filtering in the View
- **Decorator + Observer**: Decorated tasks can trigger enhanced notifications through Observer

---

## Patterns Used
**Core Patterns**: Singleton, Factory, Observer, Strategy, Command, Decorator, MVC

**Pattern Count**: 7 Design Patterns

**Architecture Style**: Layered architecture with MVC as the foundation

---

## Benefits of This Design

1. **Maintainability**: Each pattern addresses specific concerns, making code easier to maintain
2. **Scalability**: New features can be added without modifying existing code (Open/Closed Principle)
3. **Testability**: Loose coupling enables unit testing of individual components
4. **Reusability**: Patterns can be reused across different parts of the application
5. **Flexibility**: Runtime behavior changes through Strategy and Decorator patterns
6. **Undo/Redo**: Complete operation history through Command pattern
7. **Real-time Updates**: Automatic UI synchronization through Observer pattern

---

## Class Structure

```
com.taskmanagement/
├── Main.java (Entry point)
├── model/
│   ├── Task.java
│   ├── NormalTask.java
│   ├── UrgentTask.java
│   ├── RecurringTask.java
│   ├── TaskStatus.java
│   └── TaskPriority.java
├── view/
│   ├── MainFrame.java
│   ├── TaskDialog.java
│   ├── TaskTableModel.java
│   ├── CustomTableRenderer.java
│   ├── ModernButton.java
│   └── ColorScheme.java
├── controller/
│   └── TaskController.java
├── service/
│   └── TaskManager.java (Singleton)
├── factory/
│   └── TaskFactory.java (Factory)
├── patterns/
│   ├── observer/
│   │   └── TaskObserver.java (Observer)
│   ├── strategy/
│   │   ├── TaskSortStrategy.java (Strategy)
│   │   ├── SortByDateStrategy.java
│   │   ├── SortByPriorityStrategy.java
│   │   ├── SortByTitleStrategy.java
│   │   └── SortByStatusStrategy.java
│   ├── command/
│   │   ├── Command.java (Command)
│   │   ├── AddTaskCommand.java
│   │   ├── DeleteTaskCommand.java
│   │   ├── UpdateTaskCommand.java
│   │   └── CommandInvoker.java
│   └── decorator/
│       ├── TaskDecorator.java (Decorator)
│       ├── LoggingTaskDecorator.java
│       ├── ValidationTaskDecorator.java
│       └── NotificationTaskDecorator.java
```

---

**Version**: 1.0.0  
**Last Updated**: December 12, 2025  
**Author**: Task Management Development Team
