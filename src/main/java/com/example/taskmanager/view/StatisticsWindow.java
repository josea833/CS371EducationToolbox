// File: src/main/java/com/example/taskmanager/view/StatisticsWindow.java
package com.example.taskmanager.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Map;

public class StatisticsWindow {
    private BarChart<String, Number> barChart;
    private XYChart.Series<String, Number> series;

    public StatisticsWindow() {
        setupChart();
    }

    public void show() {
        Stage stage = new Stage();
        stage.setTitle("Task Statistics");

        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER_LEFT);

        Label title = new Label("Task Statistics");
        title.getStyleClass().add("section-title");

        root.getChildren().addAll(title, barChart);

        Scene scene = new Scene(root, 600, 400); // Adjust dimensions as necessary
        stage.setScene(scene);
        stage.show();
    }

    private void setupChart() {
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis(); // Auto-ranging axis
        xAxis.setLabel("Task Categories");
        yAxis.setLabel("Number of Tasks");

        barChart = new BarChart<>(xAxis, yAxis);
        barChart.setTitle("Task Statistics");

        series = new XYChart.Series<>();
        series.setName("Current Tasks");

        barChart.getData().add(series);
    }

    public void updateGraphData(Map<String, Integer> categoryCounts) {
        series.getData().clear(); // Clear previous data
        categoryCounts.forEach((category, count) -> {
            series.getData().add(new XYChart.Data<>(category, count));
        });
    }
}
