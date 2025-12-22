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

    /**
     * Creates the controller and initializes event handling.
     */
    public TaskController(MainFrame view) {
        this.view = view;
        this.taskManager = TaskManager.getInstance();
        this.commandInvoker = new CommandInvoker();
        this.currentSortStrategy = new SortByDateStrategy();

        taskManager.addObserver(this);
        setupListeners();
        updateView();
    }

    /**
     * Sets up all UI event listeners.
     */
    private void setupListeners() {
        view.getAddButton().addActionListener(e -> handleAddTask());
        view.getEditButton().addActionListener(e -> handleEditTask());
        view.getDeleteButton().addActionListener(e -> handleDeleteTask());
        view.getUndoButton().addActionListener(e -> handleUndo());
        view.getRedoButton().addActionListener(e -> handleRedo());
        view.getSortComboBox().addActionListener(e -> handleSort());
        view.getFilterComboBox().addActionListener(e -> handleFilter());

        view.getTaskTable().addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    handleEditTask();
                }
            }
        });
    }

    /**
     * Handles adding a new task via dialog.
     */
    private void handleAddTask() {
        TaskDialog dialog = new TaskDialog(view, "Add New Task");
        dialog.setVisible(true);

        if (dialog.isConfirmed()) {
            String type = dialog.getTaskType();
            Task task = switch (type) {
                case "Urgent" -> TaskFactory.createUrgent(dialog.getTaskTitle(), dialog.getTaskDescription(), dialog.getDueDate());
                case "Recurring" -> TaskFactory.createRecurring(dialog.getTaskTitle(), dialog.getTaskDescription(), dialog.getTaskPriority(), dialog.getDueDate(), "Weekly");
                case "Bug" -> TaskFactory.createBug(dialog.getTaskTitle(), dialog.getTaskDescription(), dialog.getTaskPriority(), dialog.getDueDate(), "Medium");
                case "Feature" -> TaskFactory.createFeature(dialog.getTaskTitle(), dialog.getTaskDescription(), dialog.getTaskPriority(), dialog.getDueDate(), "General");
                case "Improvement" -> TaskFactory.createImprovement(dialog.getTaskTitle(), dialog.getTaskDescription(), dialog.getTaskPriority(), dialog.getDueDate(), "Code Quality");
                default -> TaskFactory.createNormal(dialog.getTaskTitle(), dialog.getTaskDescription(), dialog.getTaskPriority(), dialog.getDueDate());
            };

            task.setStatus(dialog.getTaskStatus());

            Command addCommand = new AddTaskCommand(taskManager, task);
            commandInvoker.executeCommand(addCommand);

            view.setStatusText("Task added: " + task.getTitle());
            updateCommandButtons();
        }
    }

    /**
     * Handles editing the selected task.
     */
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

    /**
     * Handles deleting the selected task.
     */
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

    /**
     * Undoes the last command.
     */
    private void handleUndo() {
        commandInvoker.undo();
        view.setStatusText("Undo performed");
        updateCommandButtons();
    }

    /**
     * Redoes the last undone command.
     */
    private void handleRedo() {
        commandInvoker.redo();
        view.setStatusText("Redo performed");
        updateCommandButtons();
    }

    /**
     * Handles sorting tasks by selected strategy.
     */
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

    /**
     * Handles filtering tasks by status.
     */
    private void handleFilter() {
        updateView();
        String filter = (String) view.getFilterComboBox().getSelectedItem();
        view.setStatusText("Filtered: " + filter);
    }

    /**
     * Updates the view with current tasks.
     */
    private void updateView() {
        List<Task> tasks = getFilteredTasks();
        List<Task> sortedTasks = currentSortStrategy.sort(tasks);
        view.getTableModel().setTasks(sortedTasks);
        view.updateTaskCount(taskManager.getTaskCount());
        updateCommandButtons();
    }

    /**
     * Gets tasks filtered by current filter selection.
     */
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

    /**
     * Updates undo/redo button states.
     */
    private void updateCommandButtons() {
        view.updateButtonStates(commandInvoker.canUndo(), commandInvoker.canRedo());
    }

    /** Called when a task is added. */
    @Override
    public void onTaskAdded(Task task) {
        updateView();
    }

    /** Called when a task is updated. */
    @Override
    public void onTaskUpdated(Task task) {
        updateView();
    }

    /** Called when a task is deleted. */
    @Override
    public void onTaskDeleted(Task task) {
        updateView();
    }

    /** Called when all tasks are cleared. */
    @Override
    public void onTasksCleared() {
        updateView();
    }

    /**
     * Adds sample tasks for demonstration.
     */
    public void addSampleData() {
        taskManager.addTask(TaskFactory.createNormal("Complete project documentation", "Write docs for Task Management system", com.taskmanagement.model.TaskPriority.MEDIUM, LocalDateTime.now().plusDays(7)));
        taskManager.addTask(TaskFactory.createUrgent("Fix critical bug", "Resolve application crashes", LocalDateTime.now().plusHours(2)));
        taskManager.addTask(TaskFactory.createRecurring("Weekly team meeting", "Attend weekly standup", com.taskmanagement.model.TaskPriority.LOW, LocalDateTime.now().plusDays(1), "Weekly"));
        view.setStatusText("Sample tasks loaded");
    }
}
