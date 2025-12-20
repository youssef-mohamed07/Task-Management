# Task Management Application

Java Swing desktop application demonstrating 7 Design Patterns.

## Design Patterns

| Pattern | Implementation |
|---------|---------------|
| Singleton | TaskManager, NotificationSystem |
| Factory | TaskFactory, UserRoleFactory |
| Observer | TaskObserver |
| Strategy | SortByDate/Priority/Title/Status |
| Command | Add/Delete/Update TaskCommand |
| Decorator | Logging/Validation/Notification TaskDecorator |
| MVC | Model-View-Controller architecture |

## Run

```bash
# Compile
javac -encoding UTF-8 -d bin -sourcepath src\main\java src\main\java\com\taskmanagement\Main.java

# Run
java -cp bin com.taskmanagement.Main
```

## Features

- 6 Task Types: Normal, Urgent, Recurring, Bug, Feature, Improvement
- 3 User Roles: Admin, Developer, Tester
- Undo/Redo support
- Sort by Date/Priority/Title/Status
- Filter by Status
- Toast notifications

## Requirements

- JDK 17+
