// File: src/main/java/com/example/taskmanager/model/Task.java
package com.example.taskmanager.model;

public class Task {
    private String name;
    private String category;
    private boolean finished;
    private int timeSeconds; // Should already be present

    public Task(String name, String category) {
        this.name = name;
        this.category = category;
        this.finished = false;
        this.timeSeconds = 0 ; //removed a testing value
    }

    // Getter and Setter for 'name'
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Getter and Setter for 'category'
    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    // Getter and Setter for 'finished'
    public boolean isFinished() {
        return finished;
    }

    public void finishTask() {
        this.finished = true;
    }

    // Getter and Setter for 'timeSeconds'
    public int getTimeSeconds() {
        return timeSeconds;
    }

    public void setTimeSeconds(int timeSeconds) {
        this.timeSeconds = timeSeconds;
    }
}
