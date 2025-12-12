package com.taskmanagement.patterns.command;

/**
 * Command pattern: Interface for all commands.
 * Encapsulates a request as an object.
 */
public interface Command {
    void execute();

    void undo();

    String getDescription();
}
