// File: src/main/java/com/example/taskmanager/controller/TaskManagerController.java
package com.example.taskmanager.controller;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.view.TaskPane;
import javafx.scene.layout.VBox;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;
import java.util.List;

public class TaskManagerController {
    private List<Task> tasks;
    private VBox toDoTasksContainer;
    private VBox ongoingTasksContainer;
    private VBox completedTasksContainer;
    private Map<String, Integer> categoryTimeTracker = new HashMap<>();

    public TaskManagerController(VBox toDoTasksContainer, VBox ongoingTasksContainer, VBox completedTasksContainer, List<Task> tasks) {
        this.tasks = tasks;
        this.toDoTasksContainer = toDoTasksContainer;
        this.ongoingTasksContainer = ongoingTasksContainer;
        this.completedTasksContainer = completedTasksContainer;
    }

    public void addTask(Task task) {
        // Add the task to the list of tasks
        tasks.add(task);

        // Create a new TaskPane for the task
        TaskPane taskPane = new TaskPane(task, this);

        // By default, add the task to the "To Do" container
        toDoTasksContainer.getChildren().add(taskPane);

        System.out.println("Task added: " + task.getName());
    }

    public void moveToOngoing(TaskPane taskPane) {
        Task task = taskPane.getTask();
        if (!ongoingTasksContainer.getChildren().contains(taskPane)) {
            // Remove from previous container
            toDoTasksContainer.getChildren().remove(taskPane);
            completedTasksContainer.getChildren().remove(taskPane);

            // Add to the Ongoing container
            ongoingTasksContainer.getChildren().add(taskPane);

            System.out.println("Task moved to Ongoing: " + task.getName());
        }
    }

    public void moveToToDo(TaskPane taskPane) {
        Task task = taskPane.getTask();
        if (!toDoTasksContainer.getChildren().contains(taskPane)) {
            // Remove from previous container
            ongoingTasksContainer.getChildren().remove(taskPane);
            completedTasksContainer.getChildren().remove(taskPane);

            // Add to the To Do container
            toDoTasksContainer.getChildren().add(taskPane);

            // Optionally reset any timers or state related to the task
            taskPane.resetTimer();
            System.out.println("Task moved to To Do: " + task.getName());
        }
    }

    public void moveToCompleted(TaskPane taskPane) {
        Task task = taskPane.getTask();
        if (!completedTasksContainer.getChildren().contains(taskPane)) {
            // Remove from previous container
            toDoTasksContainer.getChildren().remove(taskPane);
            ongoingTasksContainer.getChildren().remove(taskPane);

            // Add to the Completed container
            completedTasksContainer.getChildren().add(taskPane);

            // Mark task as finished
            task.finishTask();
            taskPane.markAsCompleted();
            System.out.println("Task moved to Completed: " + task.getName());
        }
    }

    public void updateCategoryTime(String category, int seconds) {
        categoryTimeTracker.put(category, categoryTimeTracker.getOrDefault(category, 0) + seconds);
    }

    public Map<String, Integer> getCategoryTimeInMinutes() {
        // Convert the tracked times to minutes if needed
        return categoryTimeTracker.entrySet().stream()
            .collect(Collectors.toMap(Map.Entry::getKey, entry -> entry.getValue() / 60));
    }

    public Map<String, Integer> getCategoryTaskCounts() {
        // Method to get the number of tasks per category
        Map<String, Integer> categoryCounts = new HashMap<>();
        for (Task task : tasks) {
            String category = task.getCategory();
            categoryCounts.put(category, categoryCounts.getOrDefault(category, 0) + 1);
        }
        return categoryCounts;
    }
}
