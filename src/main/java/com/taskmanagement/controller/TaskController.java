package com.taskmanagement.controller;

import com.taskmanagement.factory.TaskFactory;
import com.taskmanagement.model.Task;
import com.taskmanagement.model.TaskStatus;
import com.taskmanagement.patterns.command.*;
import com.taskmanagement.patterns.observer.TaskObserver;
import com.taskmanagement.patterns.strategy.*;
import com.taskmanagement.service.TaskManager;
import com.taskmanagement.view.MainFrame;
import com.taskmanagement.view.TaskDialog;

import javax.swing.*;
import java.time.LocalDateTime;
import java.util.List;

/**
 * MVC Controller: Handles user interactions and coordinates between Model and
 * View.
 */
public class TaskController implements TaskObserver {
    private final MainFrame view;
    private final TaskManager taskManager;
    private final CommandInvoker commandInvoker;
    private TaskSortStrategy currentSortStrategy;

    public TaskController(MainFrame view) {
        this.view = view;
        this.taskManager = TaskManager.getInstance();
        this.commandInvoker = new CommandInvoker();
        this.currentSortStrategy = new SortByDateStrategy();

        // Register this controller as an observer
        taskManager.addObserver(this);

        // Set up event listeners
        setupListeners();

        // Initialize view state
        updateView();
    }

    private void setupListeners() {
        // Add button
        view.getAddButton().addActionListener(e -> handleAddTask());

        // Edit button
        view.getEditButton().addActionListener(e -> handleEditTask());

        // Delete button
        view.getDeleteButton().addActionListener(e -> handleDeleteTask());

        // Undo button
        view.getUndoButton().addActionListener(e -> handleUndo());

        // Redo button
        view.getRedoButton().addActionListener(e -> handleRedo());

        // Sort combobox
        view.getSortComboBox().addActionListener(e -> handleSort());

        // Filter combobox
        view.getFilterComboBox().addActionListener(e -> handleFilter());

        // Double-click to edit
        view.getTaskTable().addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    handleEditTask();
                }
            }
        });
    }

    private void handleAddTask() {
        TaskDialog dialog = new TaskDialog(view, "Add New Task");
        dialog.setVisible(true);

        if (dialog.isConfirmed()) {
            String type = dialog.getTaskType();
            Task task = switch (type) {
                case "Urgent" -> TaskFactory.createUrgentTask(
                        dialog.getTaskTitle(),
                        dialog.getTaskDescription(),
                        dialog.getDueDate());
                case "Recurring" -> TaskFactory.createRecurringTask(
                        dialog.getTaskTitle(),
                        dialog.getTaskDescription(),
                        dialog.getTaskPriority(),
                        dialog.getDueDate(),
                        "Weekly");
                case "Bug" -> TaskFactory.createBugTask(
                        dialog.getTaskTitle(),
                        dialog.getTaskDescription(),
                        dialog.getTaskPriority(),
                        dialog.getDueDate(),
                        "Medium");
                case "Feature" -> TaskFactory.createFeatureTask(
                        dialog.getTaskTitle(),
                        dialog.getTaskDescription(),
                        dialog.getTaskPriority(),
                        dialog.getDueDate(),
                        "General");
                case "Improvement" -> TaskFactory.createImprovementTask(
                        dialog.getTaskTitle(),
                        dialog.getTaskDescription(),
                        dialog.getTaskPriority(),
                        dialog.getDueDate(),
                        "Code Quality");
                default -> TaskFactory.createNormalTask(
                        dialog.getTaskTitle(),
                        dialog.getTaskDescription(),
                        dialog.getTaskPriority(),
                        dialog.getDueDate());
            };

            task.setStatus(dialog.getTaskStatus());

            Command addCommand = new AddTaskCommand(taskManager, task);
            commandInvoker.executeCommand(addCommand);

            view.setStatusText("Task added: " + task.getTitle());
            updateCommandButtons();
        }
    }

    private void handleEditTask() {
        int selectedRow = view.getTaskTable().getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(view, "Please select a task to edit",
                    "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Task task = view.getTableModel().getTaskAt(selectedRow);
        if (task == null)
            return;

        TaskDialog dialog = new TaskDialog(view, "Edit Task");
        dialog.setTaskTitle(task.getTitle());
        dialog.setTaskDescription(task.getDescription());
        dialog.setTaskPriority(task.getPriority());
        dialog.setTaskStatus(task.getStatus());
        dialog.setTaskType(task.getType());
        dialog.setDueDate(task.getDueDate());
        dialog.setVisible(true);

        if (dialog.isConfirmed()) {
            Command updateCommand = new UpdateTaskCommand(
                    taskManager,
                    task,
                    dialog.getTaskTitle(),
                    dialog.getTaskDescription(),
                    dialog.getTaskStatus(),
                    dialog.getTaskPriority(),
                    dialog.getDueDate());
            commandInvoker.executeCommand(updateCommand);

            view.setStatusText("Task updated: " + task.getTitle());
            updateCommandButtons();
        }
    }

    private void handleDeleteTask() {
        int selectedRow = view.getTaskTable().getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(view, "Please select a task to delete",
                    "No Selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Task task = view.getTableModel().getTaskAt(selectedRow);
        if (task == null)
            return;

        int confirm = JOptionPane.showConfirmDialog(view,
                "Are you sure you want to delete task: " + task.getTitle() + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            Command deleteCommand = new DeleteTaskCommand(taskManager, task);
            commandInvoker.executeCommand(deleteCommand);

            view.setStatusText("Task deleted: " + task.getTitle());
            updateCommandButtons();
        }
    }

    private void handleUndo() {
        commandInvoker.undo();
        view.setStatusText("Undo performed");
        updateCommandButtons();
    }

    private void handleRedo() {
        commandInvoker.redo();
        view.setStatusText("Redo performed");
        updateCommandButtons();
    }

    private void handleSort() {
        String selected = (String) view.getSortComboBox().getSelectedItem();

        currentSortStrategy = switch (selected) {
            case "Sort by Priority" -> new SortByPriorityStrategy();
            case "Sort by Title" -> new SortByTitleStrategy();
            case "Sort by Status" -> new SortByStatusStrategy();
            default -> new SortByDateStrategy();
        };

        updateView();
        view.setStatusText("Sorted by: " + currentSortStrategy.getStrategyName());
    }

    private void handleFilter() {
        updateView();
        String filter = (String) view.getFilterComboBox().getSelectedItem();
        view.setStatusText("Filtered: " + filter);
    }

    private void updateView() {
        List<Task> tasks = getFilteredTasks();
        List<Task> sortedTasks = currentSortStrategy.sort(tasks);
        view.getTableModel().setTasks(sortedTasks);
        view.updateTaskCount(taskManager.getTaskCount());
        updateCommandButtons();
    }

    private List<Task> getFilteredTasks() {
        String filter = (String) view.getFilterComboBox().getSelectedItem();

        return switch (filter) {
            case "To Do" -> taskManager.getTasksByStatus(TaskStatus.TODO);
            case "In Progress" -> taskManager.getTasksByStatus(TaskStatus.IN_PROGRESS);
            case "Completed" -> taskManager.getTasksByStatus(TaskStatus.COMPLETED);
            case "Cancelled" -> taskManager.getTasksByStatus(TaskStatus.CANCELLED);
            default -> taskManager.getAllTasks();
        };
    }

    private void updateCommandButtons() {
        view.updateButtonStates(commandInvoker.canUndo(), commandInvoker.canRedo());
    }

    // TaskObserver implementation
    @Override
    public void onTaskAdded(Task task) {
        updateView();
    }

    @Override
    public void onTaskUpdated(Task task) {
        updateView();
    }

    @Override
    public void onTaskDeleted(Task task) {
        updateView();
    }

    @Override
    public void onTasksCleared() {
        updateView();
    }

    public void addSampleData() {
        // Add some sample tasks to demonstrate the application
        Task task1 = TaskFactory.createNormalTask(
                "Complete project documentation",
                "Write comprehensive documentation for the Task Management system",
                com.taskmanagement.model.TaskPriority.MEDIUM,
                LocalDateTime.now().plusDays(7));

        Task task2 = TaskFactory.createUrgentTask(
                "Fix critical bug",
                "Resolve the issue causing application crashes",
                LocalDateTime.now().plusHours(2));

        Task task3 = TaskFactory.createRecurringTask(
                "Weekly team meeting",
                "Attend the weekly team standup meeting",
                com.taskmanagement.model.TaskPriority.LOW,
                LocalDateTime.now().plusDays(1),
                "Weekly");

        taskManager.addTask(task1);
        taskManager.addTask(task2);
        taskManager.addTask(task3);

        view.setStatusText("Sample tasks loaded");
    }
}
