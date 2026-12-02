package com.taskapp.model;

public class Task {
    private final String description;
    private final String priority;

    public Task(String description, String priority) {
        this.description = description;
        this.priority = priority;
    }

    public String getDescription() {
        return description;
    }

    public String getPriority() {
        return priority;
    }

    @Override
    public String toString() {
        return "[" + priority.toUpperCase() + "] " + description;
    }
}

