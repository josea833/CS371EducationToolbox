// File: src/main/java/com/example/taskmanager/view/TaskPane.java
package com.example.taskmanager.view;

import com.example.taskmanager.controller.GradeBookController;
import com.example.taskmanager.model.GradeBookBase;

import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class GradeBookPane extends HBox {
    private GradeBookBase gradebook;
    private Label nameLabel;
    private Label dueDateLabel;
    private Label timerLabel;
    private CheckBox completionCheckBox;
    private Button trackButton;
    private Button stopButton;
    private Button terminateButton;
    private Timeline timeline;
    private GradeBookController controller; // Reference to controller

    public GradeBookPane(GradeBookBase gradebook, GradeBookController controller) {
        this.gradebook = gradebook;
        this.controller = controller;
        initializeComponents();
        layoutComponents();
        setupEventHandlers();
    }

    private void initializeComponents() {
        trackButton = new Button("Track");
        trackButton.getStyleClass().add("track-button");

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
       
    }
}
