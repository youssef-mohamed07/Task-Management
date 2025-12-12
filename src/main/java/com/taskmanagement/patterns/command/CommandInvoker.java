package com.taskmanagement.patterns.command;

import java.util.Stack;

/**
 * Command Invoker: Manages command execution history and supports undo/redo.
 */
public class CommandInvoker {
    private final Stack<Command> executedCommands = new Stack<>();
    private final Stack<Command> undoneCommands = new Stack<>();

    public void executeCommand(Command command) {
        command.execute();
        executedCommands.push(command);
        undoneCommands.clear(); // Clear redo stack when new command is executed
    }

    public void undo() {
        if (!executedCommands.isEmpty()) {
            Command command = executedCommands.pop();
            command.undo();
            undoneCommands.push(command);
        }
    }

    public void redo() {
        if (!undoneCommands.isEmpty()) {
            Command command = undoneCommands.pop();
            command.execute();
            executedCommands.push(command);
        }
    }

    public boolean canUndo() {
        return !executedCommands.isEmpty();
    }

    public boolean canRedo() {
        return !undoneCommands.isEmpty();
    }

    public void clearHistory() {
        executedCommands.clear();
        undoneCommands.clear();
    }
}
