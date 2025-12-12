package com.taskmanagement.patterns.strategy;

import com.taskmanagement.model.Task;
import java.util.List;

/**
 * Strategy pattern: Interface for different task sorting strategies.
 */
public interface TaskSortStrategy {
    List<Task> sort(List<Task> tasks);

    String getStrategyName();
}
