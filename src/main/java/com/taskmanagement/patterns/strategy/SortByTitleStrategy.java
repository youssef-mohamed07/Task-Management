package com.taskmanagement.patterns.strategy;

import com.taskmanagement.model.Task;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Strategy implementation: Sort tasks alphabetically by title.
 */
public class SortByTitleStrategy implements TaskSortStrategy {
    @Override
    public List<Task> sort(List<Task> tasks) {
        List<Task> sortedTasks = new ArrayList<>(tasks);
        sortedTasks.sort(Comparator.comparing(Task::getTitle, String.CASE_INSENSITIVE_ORDER));
        return sortedTasks;
    }

    @Override
    public String getStrategyName() {
        return "Sort by Title";
    }
}
