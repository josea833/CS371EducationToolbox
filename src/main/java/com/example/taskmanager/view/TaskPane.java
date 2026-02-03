// File: src/main/java/com/example/taskmanager/view/TaskPane.java
package com.example.taskmanager.view;

import com.example.taskmanager.controller.TaskManagerController;
import com.example.taskmanager.model.Task;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.util.Duration;

public class TaskPane extends HBox {
    private Task task;
    private Label nameLabel;
    private Label dueDateLabel;
    private Label timerLabel;
    private CheckBox completionCheckBox;
    private Button trackButton;
    private Button stopButton;
    private Button terminateButton;
    private Timeline timeline;
    private int elapsedTimeInSeconds; // Declare elapsedTimeInSeconds
    private TaskManagerController controller; // Reference to controller

    public TaskPane(Task task, TaskManagerController controller) {
    this.task = task;
    this.controller = controller;
    System.out.println("Task timeSeconds: " + task.getTimeSeconds()); // Debugging
    this.elapsedTimeInSeconds = task.getTimeSeconds(); // Initialize from task
    System.out.println("Elapsed Time at initialization: " + elapsedTimeInSeconds); // Debugging
    initializeComponents();
    layoutComponents();
    setupEventHandlers();
}


    private void initializeComponents() {
        // Completion Checkbox (visible in To Do and Ongoing)
        completionCheckBox = new CheckBox();
        completionCheckBox.setSelected(task.isFinished());
        completionCheckBox.getStyleClass().add("completion-checkbox");

        // Task Name Label
        nameLabel = new Label(task.getName());
        nameLabel.getStyleClass().add("task-label");

        // Due Date Label
        dueDateLabel = new Label(getDueDateText());
        dueDateLabel.getStyleClass().add("due-date-label");

        // Timer Label (only visible in Ongoing)
        timerLabel = new Label(formatTime(elapsedTimeInSeconds));
        timerLabel.getStyleClass().add("timer-label");
        timerLabel.setVisible(false); // Initially hidden

        // Track Button (visible in To Do)
        trackButton = new Button("Track");
        trackButton.getStyleClass().add("track-button");

        // Stop Button (visible in Ongoing)
        stopButton = new Button("Stop Timer");
        stopButton.getStyleClass().add("stop-button");
        stopButton.setVisible(false); // Initially hidden

        // Terminate Button (visible in Ongoing)
        terminateButton = new Button("Terminate");
        terminateButton.getStyleClass().add("terminate-button");
        terminateButton.setVisible(false); // Initially hidden

        // If task is finished, apply styles and disable buttons
        if (task.isFinished()) {
            nameLabel.setTextFill(Color.DIMGRAY);
            nameLabel.setStyle("-fx-strikethrough: true;");
            completionCheckBox.setVisible(false); // Hidden since it's moved to "Completed"
            trackButton.setVisible(false);
            terminateButton.setDisable(true);
            stopButton.setDisable(true);
            timerLabel.setVisible(false);
        } else {
            completionCheckBox.setVisible(true); // Visible in To Do and Ongoing
        }
    }

    private void layoutComponents() {
        this.setSpacing(20);
        this.setPadding(new Insets(10));
        this.setAlignment(Pos.CENTER_LEFT);
        this.getStyleClass().add("task-pane");

        // VBox for Task Name and Due Date
        VBox infoBox = new VBox(5, nameLabel, dueDateLabel);
        infoBox.setAlignment(Pos.CENTER_LEFT);

        this.getChildren().addAll(completionCheckBox, infoBox, timerLabel, trackButton, stopButton, terminateButton);
    }

    private void setupEventHandlers() {
        // Track Button Handler
        trackButton.setOnAction(event -> {
    startTimer();
    controller.moveToOngoing(this);
    trackButton.setVisible(false);
    stopButton.setVisible(true);
    terminateButton.setVisible(true);
    timerLabel.setVisible(true);
    timerLabel.setText(formatTime(elapsedTimeInSeconds)); // Update timer label
    completionCheckBox.setVisible(true); // Ensure checkbox remains visible
});


        // Stop Button Handler
        stopButton.setOnAction(event -> {
            if (timeline != null) {
                if (timeline.getStatus() == Timeline.Status.RUNNING) {
                    timeline.pause();
                    stopButton.setText("Resume Timer");
                } else {
                    timeline.play();
                    stopButton.setText("Stop Timer");
                }
            }
        });

        // Terminate Button Handler
        terminateButton.setOnAction(event -> {
            stopTimer();
            controller.moveToToDo(this);
            stopButton.setVisible(false);
            terminateButton.setVisible(false);
            trackButton.setVisible(true);
            timerLabel.setVisible(false);
            timerLabel.setText(formatTime(elapsedTimeInSeconds));
            completionCheckBox.setSelected(false); // Uncheck the checkbox
        });

        // Completion Checkbox Handler
        completionCheckBox.setOnAction(event -> {
            if (completionCheckBox.isSelected()) {
                stopTimer();
                controller.moveToCompleted(this);
            }
        });

        // Edit Task Name on Double Click
        nameLabel.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2 && !task.isFinished()) {
                TextInputDialog dialog = new TextInputDialog(task.getName());
                dialog.setTitle("Edit Task Name");
                dialog.setHeaderText(null);
                dialog.setContentText("Enter new task name:");
                dialog.showAndWait().ifPresent(newName -> {
                    if (!newName.trim().isEmpty()) {
                        task.setName(newName.trim());
                        nameLabel.setText(newName.trim());
                    } else {
                        Alert alert = new Alert(Alert.AlertType.WARNING, "Task name cannot be empty.", ButtonType.OK);
                        alert.showAndWait();
                    }
                });
            }
        });
    }

    private void startTimer() {
    if (timeline == null) {
        timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            elapsedTimeInSeconds++;
            task.setTimeSeconds(elapsedTimeInSeconds); // Keep task's time in sync
            timerLabel.setText(formatTime(elapsedTimeInSeconds));
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    } else {
        timeline.play();
    }
    // Update the timerLabel immediately
    timerLabel.setText(formatTime(elapsedTimeInSeconds));
}


    private void stopTimer() {
        if (timeline != null) {
            timeline.pause();
            stopButton.setText("Resume Timer");
            // No need to set task.setTimeSeconds(elapsedTimeInSeconds);
        }
    }

    /**
     * Resets the timer and stops it.
     */
    public void resetTimer() {
        if (timeline != null) {
            timeline.stop();
            timeline = null;
        }
        elapsedTimeInSeconds = 0;
        task.setTimeSeconds(elapsedTimeInSeconds); // Reset task's time
        timerLabel.setText(formatTime(elapsedTimeInSeconds));
        stopButton.setText("Stop Timer");
    }

    /**
     * Marks the task as completed.
     */
    public void markAsCompleted() {
        if (timeline != null) {
            timeline.stop();
            timeline = null;
        }
        // No need to set task.setTimeSeconds(elapsedTimeInSeconds);
        nameLabel.setTextFill(Color.DIMGRAY);
        nameLabel.setStyle("-fx-strikethrough: true;");
        completionCheckBox.setDisable(true);
        trackButton.setVisible(false);
        stopButton.setVisible(false);
        terminateButton.setVisible(false);
        timerLabel.setVisible(false);
    }

    private String getDueDateText() {
        // Placeholder logic for due dates. Replace with actual logic as needed.
        return "No due date";
    }

    private String formatTime(int totalSeconds) {
        int hours = totalSeconds / 3600;
        int remaining = totalSeconds % 3600;
        int minutes = remaining / 60;
        int seconds = remaining % 60;
        if (hours > 0) {
            return String.format("%02dh %02dm %02ds", hours, minutes, seconds);
        } else if (minutes > 0) {
            return String.format("%02dm %02ds", minutes, seconds);
        } else {
            return String.format("%02ds", seconds);
        }
    }

    public Task getTask() {
        return task;
    }
}
