// File: src/main/java/com/example/taskmanager/view/CalendarWidget.java
package com.example.taskmanager.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.TextStyle;
import java.util.Locale;

public class CalendarWidget extends VBox {
    private YearMonth currentYearMonth;
    private GridPane calendarGrid;
    private Label monthLabel;

    public CalendarWidget() {
        this.setSpacing(10);
        this.setAlignment(Pos.CENTER);
        this.setPadding(new Insets(10));
        this.getStyleClass().add("calendar-widget");

        currentYearMonth = YearMonth.now();

        monthLabel = new Label(getMonthYearText(currentYearMonth));
        monthLabel.getStyleClass().add("month-label");

        calendarGrid = new GridPane();
        calendarGrid.setHgap(5);
        calendarGrid.setVgap(5);
        calendarGrid.setAlignment(Pos.CENTER);

        // Add day labels
        String[] days = {"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        for (int i = 0; i < days.length; i++) {
            Label dayLabel = new Label(days[i]);
            dayLabel.getStyleClass().add("day-label");
            dayLabel.setAlignment(Pos.CENTER);
            dayLabel.setPrefWidth(30);
            dayLabel.setPrefHeight(20);
            calendarGrid.add(dayLabel, i, 0);
        }

        populateCalendar(currentYearMonth);

        this.getChildren().addAll(monthLabel, calendarGrid);
    }

    /**
     * Generates the month and year text.
     *
     * @param yearMonth The YearMonth object.
     * @return Formatted month and year string.
     */
    private String getMonthYearText(YearMonth yearMonth) {
        return yearMonth.getMonth().getDisplayName(TextStyle.FULL, Locale.getDefault()) + " " + yearMonth.getYear();
    }

    /**
     * Populates the calendar grid with dates.
     *
     * @param yearMonth The YearMonth to display.
     */
    private void populateCalendar(YearMonth yearMonth) {
        calendarGrid.getChildren().removeIf(node -> GridPane.getRowIndex(node) != null && GridPane.getRowIndex(node) > 0);

        LocalDate firstOfMonth = yearMonth.atDay(1);
        int dayOfWeekOfFirst = firstOfMonth.getDayOfWeek().getValue() % 7; // Sunday=0, Saturday=6
        int daysInMonth = yearMonth.lengthOfMonth();

        LocalDate today = LocalDate.now();

        for (int day = 1; day <= daysInMonth; day++) {
            LocalDate date = yearMonth.atDay(day);
            Label dateLabel = new Label(String.valueOf(day));
            dateLabel.getStyleClass().add("date-label");
            dateLabel.setAlignment(Pos.CENTER);
            dateLabel.setPrefWidth(30);
            dateLabel.setPrefHeight(30);
            dateLabel.setStyle("-fx-background-radius: 50%;");

            if (date.equals(today)) {
                dateLabel.getStyleClass().add("highlighted-date");
            }

            int column = (dayOfWeekOfFirst + day - 1) % 7;
            int row = (dayOfWeekOfFirst + day - 1) / 7 + 1;

            calendarGrid.add(dateLabel, column, row);
        }
    }

    /**
     * Refreshes the calendar to the current month.
     */
    public void refresh() {
        currentYearMonth = YearMonth.now();
        monthLabel.setText(getMonthYearText(currentYearMonth));
        populateCalendar(currentYearMonth);
    }
}
