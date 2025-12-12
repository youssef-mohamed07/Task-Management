# Task Management Pro - How to Run

## Prerequisites

### Required Software
1. **Java Development Kit (JDK) 17 or higher**
   - Download from: https://www.oracle.com/java/technologies/downloads/
   - Verify installation: `java -version`

2. **Text Editor or IDE** (Optional but recommended)
   - Visual Studio Code
   - IntelliJ IDEA
   - Eclipse

## Running the Application

### Method 1: Using Command Line (PowerShell on Windows)

#### Step 1: Navigate to Project Directory
```powershell
cd E:\SW
```

#### Step 2: Compile the Project
```powershell
# Clean previous build
if (Test-Path "bin") { Remove-Item -Recurse -Force "bin" }

# Create bin directory
New-Item -ItemType Directory -Force -Path "bin" | Out-Null

# Compile all Java files
javac -encoding UTF-8 -d bin -sourcepath src\main\java `
  src\main\java\com\taskmanagement\Main.java `
  src\main\java\com\taskmanagement\view\*.java `
  src\main\java\com\taskmanagement\controller\*.java `
  src\main\java\com\taskmanagement\model\*.java `
  src\main\java\com\taskmanagement\factory\*.java `
  src\main\java\com\taskmanagement\service\*.java `
  src\main\java\com\taskmanagement\patterns\command\*.java `
  src\main\java\com\taskmanagement\patterns\decorator\*.java `
  src\main\java\com\taskmanagement\patterns\observer\*.java `
  src\main\java\com\taskmanagement\patterns\strategy\*.java
```

#### Step 3: Run the Application
```powershell
java -cp bin com.taskmanagement.Main
```

### Method 2: Quick Run Script

Create a file named `run.ps1` with this content:
```powershell
# Compile and Run Task Management Pro
Write-Host "Compiling Task Management Pro..." -ForegroundColor Cyan

if (Test-Path "bin") { Remove-Item -Recurse -Force "bin" }
New-Item -ItemType Directory -Force -Path "bin" | Out-Null

javac -encoding UTF-8 -d bin -sourcepath src\main\java `
  src\main\java\com\taskmanagement\*.java `
  src\main\java\com\taskmanagement\view\*.java `
  src\main\java\com\taskmanagement\controller\*.java `
  src\main\java\com\taskmanagement\model\*.java `
  src\main\java\com\taskmanagement\factory\*.java `
  src\main\java\com\taskmanagement\service\*.java `
  src\main\java\com\taskmanagement\patterns\command\*.java `
  src\main\java\com\taskmanagement\patterns\decorator\*.java `
  src\main\java\com\taskmanagement\patterns\observer\*.java `
  src\main\java\com\taskmanagement\patterns\strategy\*.java

if ($LASTEXITCODE -eq 0) {
    Write-Host "✓ Compilation successful!" -ForegroundColor Green
    Write-Host "Starting application..." -ForegroundColor Cyan
    java -cp bin com.taskmanagement.Main
} else {
    Write-Host "✗ Compilation failed!" -ForegroundColor Red
}
```

Then run:
```powershell
.\run.ps1
```

### Method 3: Using Maven (If pom.xml is configured)

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.taskmanagement.Main"
```

## Using the Application

### Main Features

#### 1. **Task Management**
- **Add Task**: Click "Add Task" button
  - Choose type: Normal, Urgent, Recurring, Bug, Feature, or Improvement
  - Fill in title, description, priority, status, and due date
  - Click "Save"

- **Edit Task**: Select a task from the table, click "Edit"
  - Modify any field
  - Click "Save"

- **Delete Task**: Select a task, click "Delete"
  - Confirm deletion

#### 2. **Undo/Redo**
- Click "Undo" to reverse last action
- Click "Redo" to reapply undone action

#### 3. **Sorting**
- Use "Sort" dropdown to sort by:
  - Date
  - Priority
  - Title
  - Status

#### 4. **Filtering**
- Use "Filter" dropdown to filter by status:
  - All Tasks
  - To Do
  - In Progress
  - Completed
  - Cancelled

#### 5. **User Management**
- Click "Users" button in toolbar
- Add users with different roles:
  - **Admin**: Full system access
  - **Developer**: Development tasks
  - **Tester**: QA and testing tasks
- Assign tasks to users

#### 6. **Notifications**
- Click "Notifications" button to view history
- See all task operations (create, update, delete)
- Toast notifications appear automatically for actions

## Troubleshooting

### Error: "javac is not recognized"
**Solution**: Add Java to your PATH environment variable
1. Find your JDK installation (e.g., C:\Program Files\Java\jdk-17)
2. Add `C:\Program Files\Java\jdk-17\bin` to PATH
3. Restart PowerShell

### Error: "java.lang.ClassNotFoundException"
**Solution**: Ensure you're running from the correct directory
```powershell
cd E:\SW
java -cp bin com.taskmanagement.Main
```

### Error: Compilation errors
**Solution**: 
1. Check Java version: `java -version` (should be 17+)
2. Delete bin folder and recompile
3. Check for missing source files

### UI Not Responding
**Solution**:
1. Close the application
2. Kill Java processes: `Get-Process java | Stop-Process -Force`
3. Restart the application

## Design Patterns Implemented

The application demonstrates 7 design patterns:

1. **Singleton** - TaskManager, NotificationSystem
2. **Factory** - TaskFactory, UserRoleFactory
3. **Observer** - TaskObserver for UI updates
4. **Strategy** - Sorting and filtering strategies
5. **Command** - Undo/Redo functionality
6. **Decorator** - Task decorators
7. **MVC** - Model-View-Controller architecture

## System Requirements

- **OS**: Windows 10/11, macOS, Linux
- **RAM**: Minimum 512 MB
- **Disk Space**: 50 MB
- **Display**: 1280x720 or higher recommended

## Support

For issues or questions:
- Check DESIGN_PATTERNS.md for architecture details
- Review TEAM_WORK_DIVISION.md for code organization
- Contact your team lead

---
© 2025 Task Management Pro - Software Engineering Project
