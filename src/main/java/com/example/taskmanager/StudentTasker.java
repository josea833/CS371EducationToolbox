// File: src/main/java/com/example/taskmanager/StudentTasker.java
package com.example.taskmanager;

import java.util.List;
import java.util.Map;

import com.example.taskmanager.controller.TaskManagerController;
import com.example.taskmanager.model.Task;
import com.example.taskmanager.view.CalendarWidget;
import com.example.taskmanager.view.StatisticsWindow;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class StudentTasker {

    private List<Task> tasks;
    private TaskManagerController controller;
    private VBox toDoTasksContainer;
    private VBox ongoingTasksContainer;
    private VBox completedTasksContainer;
    private Scene taskScene;
    private Stage stage;
    private Scene mainScene;

    private Button dashboardBtn, myTasksBtn, gradebookBtn; // Reference to the dashboard button

    public StudentTasker(List<Task> tasks) {
        this.tasks = tasks; // Use the tasks list provided
        setupTaskerScene();
    }

    public Scene getTaskerScene() {
        return taskScene;
    }

    public TaskManagerController getController() {
        return controller;
    }

    public void setStageAndMainScene(Stage stage, Scene mainScene, Scene gradebookScene) {
        this.stage = stage;
        this.mainScene = mainScene;

        // Set the action for the dashboard button to switch back to the main scene

        dashboardBtn.setOnAction(event -> {
            stage.setScene(mainScene);
        });

        myTasksBtn.setOnAction(event -> {
            stage.setScene(taskScene);
        });

        gradebookBtn.setOnAction(event -> {
            stage.setScene(gradebookScene);
        });
    }

    private VBox createSidebar() {
        VBox sidebar = new VBox(20);
        sidebar.setPadding(new Insets(20));
        sidebar.setPrefWidth(200);
        sidebar.getStyleClass().add("sidebar");

        // Navigation Buttons
        dashboardBtn = createSidebarButton("Dashboard", "\uD83D\uDCCB"); // Clipboard Icon
        myTasksBtn = createSidebarButton("My Tasks", "\uD83D\uDDD2"); // Memo Icon
        gradebookBtn = createSidebarButton("Gradebook", "\uD83D\uDD6E");
        Button logoutBtn = createSidebarButton("Log Out", "\u23EB"); // Logout Icon

        logoutBtn.setOnAction(event -> {
            Platform.exit();
            System.exit(0);
        });

        // Add buttons to sidebar
        sidebar.getChildren().addAll(dashboardBtn, myTasksBtn, gradebookBtn);

        // Spacer
        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);
        sidebar.getChildren().add(spacer);

        // Bottom Buttons
        sidebar.getChildren().addAll(logoutBtn);

        return sidebar;
    }

    /**
     * Helper method to create a sidebar button with icon and label.
     *
     * @param text The label of the button.
     * @param icon The unicode character representing the icon.
     * @return Button representing the navigation option.
     */
    private Button createSidebarButton(String text, String icon) {
        Button button = new Button(text);
        button.getStyleClass().add("sidebar-button");
        Label iconLabel = new Label(icon);
        iconLabel.getStyleClass().add("icon");
        button.setGraphic(iconLabel);
        button.setContentDisplay(ContentDisplay.LEFT);
        return button;
    }

    private HBox createTopBar() {
        HBox topBar = new HBox(20);
        topBar.setAlignment(Pos.CENTER_LEFT);

        // Search Bar
        TextField searchField = new TextField();
        searchField.setPromptText("Search...");
        searchField.getStyleClass().add("search-field");

        // Spacer
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        // Action Buttons
        Button addTaskBtn = new Button("Add Task");
        addTaskBtn.getStyleClass().add("add-task-button");
        addTaskBtn.setOnAction(e -> showAddTaskDialog());

        Button notificationsBtn = new Button("\uD83D\uDD14"); // Bell Icon
        notificationsBtn.getStyleClass().add("icon-button");

        Button profileBtn = new Button("\uD83D\uDC64"); // User Icon
        profileBtn.getStyleClass().add("icon-button");

        // Add the View Statistics button to the top bar
        topBar.getChildren().addAll(searchField, spacer, addTaskBtn, notificationsBtn, profileBtn);

        return topBar;
    }

    /**
     * Shows the statistics window with updated data.
     */
    private void updateStatisticsWindow() {
        // Get the task counts per category
        Map<String, Integer> categoryCounts = controller.getCategoryTaskCounts();

        // Create a new StatisticsWindow
        StatisticsWindow statisticsWindow = new StatisticsWindow();
        // Update the statistics window with new data
        statisticsWindow.updateGraphData(categoryCounts);
        statisticsWindow.show(); // Ensure the window is shown
    }

    private VBox createCalendarSection() {
        VBox calendarSection = new VBox(10);
        calendarSection.getStyleClass().add("section");
        calendarSection.setPadding(new Insets(10));
        calendarSection.setAlignment(Pos.CENTER_LEFT);

        Label calendarTitle = new Label("Calendar");
        calendarTitle.getStyleClass().add("section-title");

        CalendarWidget calendarWidget = new CalendarWidget();

        calendarSection.getChildren().addAll(calendarTitle, calendarWidget);
        return calendarSection;
    }

    private VBox createTaskListSection() {
        VBox taskListSection = new VBox(20);
        taskListSection.getStyleClass().add("section");
        taskListSection.setPadding(new Insets(10));
        taskListSection.setAlignment(Pos.CENTER_LEFT);

        Label taskListTitle = new Label("My Tasks");
        taskListTitle.getStyleClass().add("section-title");

        HBox taskContainers = new HBox(40);
        taskContainers.setAlignment(Pos.TOP_LEFT);

        // To Do Tasks
        VBox toDoSection = new VBox(10);
        Label toDoLabel = new Label("To Do");
        toDoLabel.getStyleClass().add("sub-section-title");
        toDoTasksContainer = new VBox(10);
        toDoTasksContainer.getStyleClass().add("tasks-container");
        toDoSection.getChildren().addAll(toDoLabel, toDoTasksContainer);

        // Ongoing Tasks
        VBox ongoingSection = new VBox(10);
        Label ongoingLabel = new Label("Ongoing");
        ongoingLabel.getStyleClass().add("sub-section-title");
        ongoingTasksContainer = new VBox(10);
        ongoingTasksContainer.getStyleClass().add("tasks-container");
        ongoingSection.getChildren().addAll(ongoingLabel, ongoingTasksContainer);

        // Completed Tasks
        VBox completedSection = new VBox(10);
        Label completedLabel = new Label("Completed");
        completedLabel.getStyleClass().add("sub-section-title");
        completedTasksContainer = new VBox(10);
        completedTasksContainer.getStyleClass().addAll("tasks-container", "completed-tasks-container");
        completedSection.getChildren().addAll(completedLabel, completedTasksContainer);

        taskContainers.getChildren().addAll(toDoSection, ongoingSection, completedSection);

        // Initialize Controller with To Do, Ongoing, and Completed containers
        controller = new TaskManagerController(toDoTasksContainer, ongoingTasksContainer, completedTasksContainer, tasks);

        // Add some sample tasks
        controller.addTask(new Task("Design UI", "Work"));
        controller.addTask(new Task("Buy Groceries", "Family"));
        controller.addTask(new Task("Freelance Project", "Freelance"));

        taskListSection.getChildren().addAll(taskListTitle, taskContainers);
        return taskListSection;
    }

    private void showAddTaskDialog() {
        Dialog<Task> dialog = new Dialog<>();
        dialog.setTitle("Add New Task");

        // Set the button types.
        ButtonType addButtonType = new ButtonType("Add", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(addButtonType, ButtonType.CANCEL);

        // Create the task name and category fields.
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));

        TextField taskName = new TextField();
        taskName.setPromptText("Task Name");

        ComboBox<String> categoryComboBox = new ComboBox<>();
        categoryComboBox.getItems().addAll("Work", "Family", "Freelance", "Other");
        categoryComboBox.setValue("Work");

        grid.add(new Label("Task Name:"), 0, 0);
        grid.add(taskName, 1, 0);
        grid.add(new Label("Category:"), 0, 1);
        grid.add(categoryComboBox, 1, 1);

        dialog.getDialogPane().setContent(grid);

        // Enable/Disable add button depending on whether a task name was entered.
        Button addButton = (Button) dialog.getDialogPane().lookupButton(addButtonType);
        addButton.setDisable(true);

        // Validation
        taskName.textProperty().addListener((observable, oldValue, newValue) -> {
            addButton.setDisable(newValue.trim().isEmpty());
        });

        // Convert the result to a Task object when the add button is clicked.
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == addButtonType) {
                return new Task(taskName.getText(), categoryComboBox.getValue());
            }
            return null;
        });

        dialog.showAndWait().ifPresent(task -> controller.addTask(task));
    }

    public Scene setupTaskerScene() {
        // Initialize Sidebar
        VBox sidebar = createSidebar();

        // Initialize Main Content
        BorderPane mainContent = new BorderPane();
        mainContent.setPadding(new Insets(20));

        // Top Bar
        HBox topBar = createTopBar();
        mainContent.setTop(topBar);

        // Main Sections
        VBox sections = new VBox(20);
        sections.setPadding(new Insets(20, 0, 0, 0));

        // Calendar Section
        sections.getChildren().add(createCalendarSection());

        // Task List Section
        sections.getChildren().add(createTaskListSection());

        ScrollPane scrollPane = new ScrollPane(sections);
        scrollPane.setFitToWidth(true);
        mainContent.setCenter(scrollPane);

        // Set Sidebar and Main Content in BorderPane
        BorderPane root = new BorderPane();
        root.setLeft(sidebar);
        root.setCenter(mainContent);

        Scene scene = new Scene(root, 1600, 900); // Adjust dimensions as needed
        scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());

        taskScene = scene;
        return scene;
    }
}
