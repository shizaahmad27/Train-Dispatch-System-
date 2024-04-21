package edu.ntnu.stud.view;

import edu.ntnu.stud.controller.DisplayController;
import edu.ntnu.stud.controller.FractalController;
import edu.ntnu.stud.model.chaosGame.ChaosGameCanvas;
import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class ChaosGameDisplay {

    private AnchorPane layout;
    private DisplayController controller;

    public ChaosGameDisplay(DisplayController controller) {
        this.controller = controller;
        createDisplayLayout();
    }

    private void createDisplayLayout() {
        // Root pane
        layout = new AnchorPane();
        layout.setPrefSize(1200, 800);
        layout.setStyle("-fx-background-color: #2E2F2C;");

        // Title HBox
        HBox titleHBox = new HBox();
        titleHBox.setAlignment(Pos.CENTER);
        titleHBox.setPrefHeight(100);
        AnchorPane.setLeftAnchor(titleHBox, 0.0);
        AnchorPane.setRightAnchor(titleHBox, 0.0);

        // Text for the title
        Text titleText = new Text("CHAOS GAME");
        titleText.setFill(javafx.scene.paint.Color.WHITE);
        // Initial font size
        titleText.setFont(new Font(75));

        // Bind the font size to the width of the titleHBox
        titleHBox.widthProperty().addListener((observable, oldValue, newValue) -> {
            double width = newValue.doubleValue();
            // Adjust the font size based on the width of the HBox
            // The value '75' is the initial font size, and '1200' is the initial width
            double fontSize = 75 * (width / 1200);
            titleText.setFont(new Font(fontSize > 10 ? fontSize : 10)); // Prevent font size from becoming too small
        });

        titleHBox.getChildren().add(titleText);

        // Main content HBox
        HBox contentHBox = new HBox(10);
        contentHBox.setPadding(new Insets(20, 10, 20, 10));

        // ImageView Pane
        Pane imagePane = new Pane();
        imagePane.setStyle("-fx-background-color: grey;");
        ImageView imageView = new ImageView();
        imageView.fitWidthProperty().bind(imagePane.widthProperty()); // Make the ImageView responsive
        imageView.fitHeightProperty().bind(imagePane.heightProperty()); // Make the ImageView responsive
        imageView.setPreserveRatio(true);
        imagePane.getChildren().add(imageView);

        VBox controlVBox = new VBox(20);
        controlVBox.setPadding(new Insets(20));
        controlVBox.setAlignment(Pos.TOP_CENTER);
        controlVBox.setPrefSize(369, 667);

        // Add panes to main content HBox
        contentHBox.getChildren().addAll(imagePane, controlVBox);

        // Ensure the HBox expands to the size of the AnchorPane
        AnchorPane.setTopAnchor(contentHBox, 100.0); // Below the title HBox
        AnchorPane.setBottomAnchor(contentHBox, 0.0); // Up to the bottom of the AnchorPane
        AnchorPane.setLeftAnchor(contentHBox, 0.0); // Up to the left of the AnchorPane
        AnchorPane.setRightAnchor(contentHBox, 0.0); // Up to the right of the AnchorPane

        // Set resizing behavior for imagePane and controlVBox
        HBox.setHgrow(imagePane, Priority.ALWAYS);
        HBox.setHgrow(controlVBox, Priority.NEVER);
        controlVBox.setMaxWidth(469); // Max width for the controls VBox

        // ComboBoxes and Button
        ComboBox<String> displayFractalsCombo = new ComboBox<>();
        displayFractalsCombo.setPrefSize(245, 27);
        displayFractalsCombo.setPromptText("Display predefined fractals");

        //add items to the combo box
        displayFractalsCombo.getItems().addAll(
               "SIERPINSKI",
                    "BARNSLEY",
                    "JULIA",
                    "RESET CANVAS"
        );



        ComboBox<String> createFractalCombo = new ComboBox<>();
        createFractalCombo.setPrefSize(245, 27);
        createFractalCombo.setPromptText("Create a chosen fractal");

        ComboBox<String> changeParamsCombo = new ComboBox<>();
        changeParamsCombo.setPrefSize(245, 27);
        changeParamsCombo.setPromptText("Change fractal parameters");

        Button exitButton = new Button("Exit application");
        exitButton.setPrefWidth(245);


        //SET ON ACTIONS (extract?)
        exitButton.setOnAction(e -> {
            Stage stage = (Stage) layout.getScene().getWindow();
            stage.close();
        });

        displayFractalsCombo.setOnAction(e -> {
            String selectedFractal = displayFractalsCombo.getValue();
            Image fractalImage = FractalController.drawFractal(selectedFractal);
            imageView.setImage(fractalImage);
        });

        // Add controls to VBox
        controlVBox.getChildren().addAll(displayFractalsCombo, createFractalCombo, changeParamsCombo, exitButton);


        // Add title and content to the root layout
        layout.getChildren().addAll(titleHBox, contentHBox);

        // Set the position of the main content HBox
        AnchorPane.setTopAnchor(contentHBox, 100.0); // 100 is the height of the title HBox


    }

    public AnchorPane getLayout() {
        return layout;
    }

}
