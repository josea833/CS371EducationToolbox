// File: src/main/java/com/example/taskmanager/StudentTasker.java
package com.example.taskmanager;

import java.util.Map;

import com.example.taskmanager.controller.GradeBookController;
import com.example.taskmanager.model.GradeBookBase;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Gradebook {

    private GradeBookBase gradebook;
    private GradeBookController controller;
    private VBox toDoTasksContainer;
    private VBox ongoingTasksContainer;
    private VBox completedTasksContainer;
    private Scene gradebookScene;
    private Stage stage;
    private Scene mainScene;
    private TextField courseInput, weightInput, assignmentInput, gradeInput, typeInput;
    private TextArea text;

    private Button dashboardBtn; // Reference to the dashboard button
    private Button myTasksBtn;
    private Button gradebookBtn;

    public Gradebook(GradeBookBase gradebook) {
        this.gradebook = gradebook; // Use the tasks list provided
        setupGraderScene();
        controller = new GradeBookController(gradebook);
    }

    public Scene getGradebookScene() {
        return gradebookScene;
    }

    public GradeBookController getController() {
        return controller;
    }

    public void setStageAndMainScene(Stage stage, Scene mainScene, Scene taskScene) {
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
        Button logoutBtn = createSidebarButton("Log Out", "\u23EB"); // Logout Icon
        gradebookBtn = createSidebarButton("Gradebook", "\uD83D\uDD6E");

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


        Button notificationsBtn = new Button("\uD83D\uDD14"); // Bell Icon
        notificationsBtn.getStyleClass().add("icon-button");

        Button profileBtn = new Button("\uD83D\uDC64"); // User Icon
        profileBtn.getStyleClass().add("icon-button");

        // Add the View Statistics button to the top bar
        topBar.getChildren().addAll(searchField, spacer, notificationsBtn, profileBtn);

        return topBar;
    }

    private VBox createInputArea() {
        //create labels for input areas
        Label courseLabel = new Label("Course: ");
        Label assignmentLabel = new Label("Assignment: ");
        Label gradeLabel = new Label("Grade: ");
        Label typeLabel = new Label("Type: ");
        Label weightLabel = new Label("Weight: ");


        VBox textSection = new VBox(10);
        textSection.getStyleClass().add("section");
        textSection.setPadding(new Insets(10));
        textSection.setAlignment(Pos.CENTER_LEFT);

        HBox courseSection = new HBox();
        courseSection.setAlignment(Pos.CENTER_LEFT);
        HBox assignmentSection = new HBox();
        assignmentSection.setAlignment(Pos.CENTER_LEFT);
        HBox gradeSection = new HBox();
        gradeSection.setAlignment(Pos.CENTER_LEFT);
        HBox weightSection = new HBox();
        weightSection.setAlignment(Pos.CENTER_LEFT);
        HBox typeSection = new HBox();
        typeSection.setAlignment(Pos.CENTER_LEFT);


        courseInput = new TextField();
        assignmentInput = new TextField();
        gradeInput = new TextField();
        typeInput = new TextField();
        weightInput = new TextField();

        courseSection.getChildren().addAll(courseLabel, courseInput);
        assignmentSection.getChildren().addAll(assignmentLabel, assignmentInput);
        gradeSection.getChildren().addAll(gradeLabel, gradeInput);
        typeSection.getChildren().addAll(typeLabel, typeInput);
        weightSection.getChildren().addAll(weightLabel, weightInput);


        textSection.getChildren().addAll(courseSection,assignmentSection,gradeSection,typeSection,weightSection);

        return textSection;
    }

    private VBox createButtonArea() {
        VBox textSection = new VBox(10);
        textSection.getStyleClass().add("section");
        textSection.setPadding(new Insets(10));
        textSection.setAlignment(Pos.CENTER_LEFT);

        Button addAssignment = new Button("Add New Asignment");
        Button addCourse = new Button("Add New Course");
        Button getFinalGrades = new Button("Get Final Grades");
        addAssignment.getStyleClass().add("add-task-button");
        addCourse.getStyleClass().add("add-task-button");
        getFinalGrades.getStyleClass().add("add-task-button");

        // when button is pressed
        addAssignment.setOnAction(event -> {
            double weight = Double.parseDouble(weightInput.getText());
            double grade = Double.parseDouble(gradeInput.getText());

            String text = "Assignment: " + assignmentInput.getText() + " Course: " + courseInput.getText() + "" + " Grade: " + grade + "%";

            if (controller.addAssignment(courseInput.getText(), typeInput.getText(), assignmentInput.getText(), grade, weight)) {
                updateText(text); 
            }

            weightInput.clear();
            weightInput.clear();
        });

        addCourse.setOnAction(event -> {
            if (!courseInput.getText().contentEquals("")) {
                String text = "Course: " + courseInput.getText() + " has been added";

                controller.addCourse(courseInput.getText());

                updateText(text);

                weightInput.clear();
                weightInput.clear();
            }
            else {
                updateText("Sorry no empty courses");
            }

        });

        getFinalGrades.setOnAction(event -> {
            Map<String, Double> finalGradesList = controller.getFinalGrades();

            for (Map.Entry<String, Double> entry : finalGradesList.entrySet()) {
                String text = "Class: " + (entry.getKey()) + "Final Grades: " + String.format("%.2f", (entry.getValue() * 100.0)) + "%";
                updateText(text);
            }

        });
        
        textSection.getChildren().addAll(addAssignment,addCourse, getFinalGrades);

        return textSection;
    }

    private VBox createTextDialogueArea() {
        text = new TextArea();

        VBox dialogueArea = new VBox();
        dialogueArea.getStyleClass().add("section");
        dialogueArea.setPadding(new Insets(10));
        dialogueArea.setAlignment(Pos.CENTER_LEFT);

        dialogueArea.getChildren().add(text);

        return dialogueArea;
    }

    public void updateText(String text) {
        this.text.appendText("\n " + text);
    }

    public Scene setupGraderScene() {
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

        // TextArea Section
        sections.getChildren().addAll(createButtonArea(), createInputArea(), createTextDialogueArea());

        ScrollPane scrollPane = new ScrollPane(sections);
        scrollPane.setFitToWidth(true);
        mainContent.setCenter(scrollPane);

        // Set Sidebar and Main Content in BorderPane
        BorderPane root = new BorderPane();
        root.setLeft(sidebar);
        root.setCenter(mainContent);

        Scene scene = new Scene(root, 1600, 900); // Adjust dimensions as needed
        scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());


        gradebookScene = scene;
        return scene;
    }
}
