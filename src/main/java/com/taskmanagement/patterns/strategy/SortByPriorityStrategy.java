package com.taskmanagement.patterns.strategy;

import com.taskmanagement.model.Task;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Strategy implementation: Sort tasks by priority level (highest first).
 */
public class SortByPriorityStrategy implements TaskSortStrategy {
    @Override
    public List<Task> sort(List<Task> tasks) {
        List<Task> sortedTasks = new ArrayList<>(tasks);
        sortedTasks.sort(Comparator.comparing((Task t) -> t.getPriority().getLevel()).reversed());
        return sortedTasks;
    }

    @Override
    public String getStrategyName() {
        return "Sort by Priority";
    }
}
