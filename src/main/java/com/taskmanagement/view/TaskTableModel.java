package com.taskmanagement.view;

import com.taskmanagement.model.Task;
import com.taskmanagement.model.TaskPriority;
import com.taskmanagement.model.TaskStatus;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Table model for displaying tasks in a JTable.
 */
public class TaskTableModel extends AbstractTableModel {
    private static final String[] COLUMN_NAMES = { "ID", "Title", "Status", "Priority", "Type", "Due Date" };
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private List<Task> tasks;

    public TaskTableModel() {
        this.tasks = new ArrayList<>();
    }

    /**
     * Sets the list of tasks to display.
     */
    public void setTasks(List<Task> tasks) {
        this.tasks = new ArrayList<>(tasks);
        fireTableDataChanged();
    }

    /**
     * Adds a task to the table.
     */
    public void addTask(Task task) {
        this.tasks.add(task);
        fireTableRowsInserted(tasks.size() - 1, tasks.size() - 1);
    }

    /**
     * Updates an existing task in the table.
     */
    public void updateTask(Task task) {
        int index = findTaskIndex(task.getId());
        if (index >= 0) {
            tasks.set(index, task);
            fireTableRowsUpdated(index, index);
        }
    }

    /**
     * Removes a task from the table.
     */
    public void removeTask(Task task) {
        int index = findTaskIndex(task.getId());
        if (index >= 0) {
            tasks.remove(index);
            fireTableRowsDeleted(index, index);
        }
    }

    /**
     * Clears all tasks from the table.
     */
    public void clear() {
        tasks.clear();
        fireTableDataChanged();
    }

    /**
     * Gets the task at the specified row.
     */
    public Task getTaskAt(int row) {
        if (row >= 0 && row < tasks.size()) {
            return tasks.get(row);
        }
        return null;
    }

    /**
     * Finds the index of a task by ID.
     */
    private int findTaskIndex(String id) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId().equals(id)) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public int getRowCount() {
        return tasks.size();
    }

    @Override
    public int getColumnCount() {
        return COLUMN_NAMES.length;
    }

    @Override
    public String getColumnName(int column) {
        return COLUMN_NAMES[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Task task = tasks.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> task.getId().substring(0, Math.min(8, task.getId().length()));
            case 1 -> task.getTitle();
            case 2 -> task.getStatus().getDisplayName();
            case 3 -> task.getPriority().getDisplayName();
            case 4 -> task.getType();
            case 5 -> task.getDueDate() != null ? task.getDueDate().format(DATE_FORMATTER) : "N/A";
            default -> null;
        };
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return String.class;
    }
}
