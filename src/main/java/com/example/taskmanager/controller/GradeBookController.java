// File: src/main/java/com/example/taskmanager/controller/TaskManagerController.java
package com.example.taskmanager.controller;

import java.util.HashMap;
import java.util.Map;

import com.example.taskmanager.model.GradeBookBase;

import javafx.scene.layout.VBox;

public class GradeBookController {
    private GradeBookBase gradebook;
    private VBox toDoTasksContainer;
    private VBox ongoingTasksContainer;
    private VBox completedTasksContainer;
    private Map<String, Integer> categoryTimeTracker = new HashMap<>();

    public GradeBookController(GradeBookBase gradebook) {
        this.gradebook = gradebook;
    }

    public boolean addAssignment(String courseName, String type, String assignmentName, double grade, double weight) {
        if (gradebook.getCourseList().containsKey(courseName)) {
            gradebook.addAssignment(courseName, type, assignmentName, grade, weight);
            return true;
        }
        return false;
    }

    public void addCourse(String courseName) {
        gradebook.addCourse(courseName);
    }

    public Map<String, Double> getFinalGrades() {
        Map<String, Double> finalGrades = gradebook.getFinalGrade();
        return finalGrades;
    }

}
