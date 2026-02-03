// File: src/main/java/com/example/taskmanager/Main.java
package com.example.taskmanager;

import java.util.ArrayList;
import java.util.List;
import java.util.Map; // Added import for Map to handle category counts

import com.example.taskmanager.controller.TaskManagerController;
import com.example.taskmanager.model.GradeBookBase;
import com.example.taskmanager.model.Task;
import com.example.taskmanager.view.StatisticsWindow; // Added import for the StatisticsWindow class

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Main extends Application {

    private Stage stage; // Moved 'stage' declaration to class level
    private Scene mainScene;
    private Scene taskScene; // Added a new Scene for the task application
    private Scene gradeScene;
    private StudentTasker StudentTaskerScene;
    private Gradebook GradebookScene;
    private StatisticsWindow statisticsWindow; // Added reference to the StatisticsWindow
    private TaskManagerController controller;
    private List<Task> tasks; // Moved 'tasks' initialization to the constructor

    public static void main(String[] args) {
        Application.launch(args);
    }

    public Main() {
        tasks = new ArrayList<>(); // Initialize tasks list here
        StudentTaskerScene = new StudentTasker(tasks); // Pass 'tasks' to StudentTasker

        GradeBookBase GradebookFinal = new GradeBookBase();
        GradebookScene = new Gradebook(GradebookFinal);
        controller = StudentTaskerScene.getController(); // Get the controller from StudentTasker
    }

    @Override
    public void start(Stage primaryStage) {
        this.stage = primaryStage;  // Store the reference to primaryStage
        mainScene = setupMainScene();
        taskScene = StudentTaskerScene.getTaskerScene(); // Get the task app scene
        gradeScene = GradebookScene.getGradebookScene();

        // Pass the stage and mainScene to StudentTasker for navigation purposes
        StudentTaskerScene.setStageAndMainScene(stage, mainScene, gradeScene);
        GradebookScene.setStageAndMainScene(stage, mainScene, taskScene);

        stage.setScene(mainScene);
        stage.setTitle("TOOLBOX");
        stage.show();
        

        // Initialize the StatisticsWindow using the no-argument constructor
        statisticsWindow = new StatisticsWindow(); // Added initialization of StatisticsWindow
    }

    private VBox createSidebar() {
        VBox sidebar = new VBox(20);
        sidebar.setPadding(new Insets(20));
        sidebar.setPrefWidth(200);
        sidebar.getStyleClass().add("sidebar");

        // Navigation Buttons
        // Changed ToggleButtons to regular Buttons for simplicity
        Button dashboardBtn = createSidebarButton("Dashboard", "\uD83D\uDCCB"); // Clipboard Icon
        Button myTasksBtn = createSidebarButton("My Tasks", "\uD83D"); // Memo Icon
        Button gradebookBtn = createSidebarButton("Gradebook", "\uD83D\uDD6E");
        Button logoutBtn = createSidebarButton("Log Out", "\u23EB"); // Logout Icon

        // Exit action for logout button remains the same
        logoutBtn.setOnAction(event -> {
            Platform.exit();
            System.exit(0);
        });

        gradebookBtn.setOnAction(event -> {
            stage.setScene(gradeScene);
        });

        // Action to switch to task app scene
        myTasksBtn.setOnAction(event -> {
            stage.setScene(taskScene); // Switches to the task application scene
        });

        // Action to switch back to the main scene (dashboard)
        dashboardBtn.setOnAction(event -> {
            stage.setScene(mainScene); // Returns to the main dashboard scene
        });

        // Add buttons to the sidebar
        sidebar.getChildren().addAll(dashboardBtn, myTasksBtn, gradebookBtn);

        // Add spacer to push bottom buttons to the bottom
        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);
        sidebar.getChildren().add(spacer);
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
        // Changed return type from ToggleButton to Button for simplicity
        Button button = new Button(text);
        button.getStyleClass().add("sidebar-button");
        Label iconLabel = new Label(icon);
        iconLabel.getStyleClass().add("icon");
        button.setGraphic(iconLabel);
        button.setContentDisplay(ContentDisplay.LEFT);
        return button;
    }

    public Scene setupMainScene() {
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
      
        // Create a VBox to hold the main page text
        VBox welcomeTextContainer = new VBox(10); // 10px spacing between elements
        welcomeTextContainer.setPadding(new Insets(20)); // Add padding around the text
        welcomeTextContainer.setAlignment(Pos.CENTER); // Center align the text

        // Create Text nodes
        Text mainText = new Text("Welcome to the Education Toolbox!\n");
        mainText.getStyleClass().add("main-title"); // Add CSS class for styling

        Text mainBodyText = new Text(
            "The Education Toolbox is a place you can go to so you can stay organized with " +
            "your daily tasks, and get a focused view on your current classes. \n\n" +
            "Brought to you by: Jose, Edward, Jayden, and Jaedyn."
        );
        mainBodyText.getStyleClass().add("main-body-text"); // Add CSS class for styling

        // Add the text to the VBox
        welcomeTextContainer.getChildren().addAll(mainText, mainBodyText);

        // Add the VBox to the `sections`
        sections.getChildren().add(0, welcomeTextContainer); // Add at the top of the sections


        // Remove the redundant "Ongoing Tasks" section
        // sections.getChildren().add(createTrackingSection()); // This line is removed

        ScrollPane scrollPane = new ScrollPane(sections);
        scrollPane.setFitToWidth(true);
        mainContent.setCenter(scrollPane);

        // Set Sidebar and Main Content in BorderPane
        BorderPane root = new BorderPane();
        root.setLeft(sidebar);
        root.setCenter(mainContent);

        Scene scene = new Scene(root, 1600, 900); // Increased width and height for better layout
        scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());

        return scene;
    }

    /**
     * Creates the top bar with search and action buttons.
     *
     * @return HBox representing the top bar.
     */
    private HBox createTopBar() {
        HBox topBar = new HBox(20);
        topBar.setAlignment(Pos.CENTER_LEFT);

        // Search Bar remains the same
        TextField searchField = new TextField();
        searchField.setPromptText("Search...");
        searchField.getStyleClass().add("search-field");

        // Spacer remains the same
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        // // Replaced "Add Task" button with "View Statistics" button
        // Button viewStatsBtn = new Button("View Statistics");
        // viewStatsBtn.getStyleClass().add("add-task-button"); // Matched styling with the previous "Add Task" button
        // viewStatsBtn.setOnAction(e -> updateStatisticsWindow()); // Set action to show the statistics window

        Button notificationsBtn = new Button("\uD83D\uDD14"); // Bell Icon remains the same
        notificationsBtn.getStyleClass().add("icon-button");

        Button profileBtn = new Button("\uD83D\uDC64"); // User Icon remains the same
        profileBtn.getStyleClass().add("icon-button");


        topBar.getChildren().addAll(searchField, spacer, notificationsBtn, profileBtn);

        return topBar;
    }

    //Added this method for the statistics functionality 
    private void updateStatisticsWindow() {
        // Get the task counts per category from the controller
        Map<String, Integer> categoryCounts = controller.getCategoryTaskCounts();

        
        // Update the statistics window with new data
        //statisticsWindow.updateGraphData(categoryCounts); // Pass the data to the statistics window
        statisticsWindow.show(); // Ensure the statistics window is shown
        
    }
}