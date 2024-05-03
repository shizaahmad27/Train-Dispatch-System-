package edu.ntnu.stud.view;

import edu.ntnu.stud.controller.DisplayController;
import edu.ntnu.stud.controller.FractalController;
import edu.ntnu.stud.model.chaosGame.ChaosGame;
import edu.ntnu.stud.model.chaosGame.ChaosGameCanvas;
import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
import edu.ntnu.stud.model.chaosGame.ChaosGameFileHandler;
import edu.ntnu.stud.model.math.Matrix2x2;
import edu.ntnu.stud.model.math.Vector2D;

import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileNotFoundException;

public class ChaosGameDisplay {

  private AnchorPane layout;
  private DisplayController controller;
  private ChaosGameFileHandler chaosGameFileHandler;

  private ChaosGameDescription description;
  private ChaosGame game;
  private ChaosGameCanvas canvas;

  public ChaosGameDisplay(DisplayController controller) {
        this.controller = controller;
        this.chaosGameFileHandler = new ChaosGameFileHandler();
        createDisplayLayout();
    }

  private void createDisplayLayout() {

    layout = new AnchorPane();
    layout.setStyle("-fx-background-color: #2E2F2C;");

        // Title HBox
    HBox titleHBox = new HBox();
    titleHBox.setAlignment(Pos.CENTER);
    titleHBox.setPrefHeight(120);
    AnchorPane.setLeftAnchor(titleHBox, 0.0);
    AnchorPane.setRightAnchor(titleHBox, 0.0);

        // Text for the title
      Text titleText = new Text("CHAOS GAME");
      titleText.setFill(Color.WHITE);
        // Initial font size
      titleText.setFont(new Font(70));

        // Bind the font size to the width of the titleHBox
      titleHBox.widthProperty().addListener((observable, oldValue, newValue) -> {
            double width = newValue.doubleValue();
            // Adjust the font size based on the width of the HBox
            // The value '75' is the initial font size, and '1200' is the initial width
            double fontSize = 70 * (width / 1200);
            titleText.setFont(new Font(fontSize > 10 ? fontSize : 10)); // Prevent font size from becoming too small
        });

        titleHBox.getChildren().add(titleText);

        // Main content HBox
        HBox contentHBox = new HBox(10);
        contentHBox.setPadding(new Insets(40, 30, 40, 30));

        // ImageView Pane
        Pane imagePane = new Pane();
        imagePane.setStyle("-fx-background-color: grey;");
        ImageView imageView = new ImageView();
        imageView.fitWidthProperty().bind(imagePane.widthProperty()); // Make the ImageView responsive
        imageView.fitHeightProperty().bind(imagePane.heightProperty()); // Make the ImageView responsive
        imageView.setPreserveRatio(true);
        imagePane.getChildren().add(imageView);

        VBox controlVBox1 = new VBox(30);
        //controlVBox1.setStyle("-fx-background-color: #96b755;");
        controlVBox1.setAlignment(Pos.TOP_CENTER);
        controlVBox1.setPrefSize(300, 470);

      VBox controlVBox2 = new VBox(20); // Second VBox
    //controlVBox2.setStyle("-fx-background-color: #7655b7;");
      controlVBox2.setAlignment(Pos.TOP_CENTER);
      controlVBox2.setPrefSize(300, 470); // Adjusted size

    VBox generateFractalBox = new VBox(20);
    generateFractalBox.setAlignment(Pos.CENTER);

    VBox createEmptyFractalBox = new VBox(20);
    createEmptyFractalBox.setAlignment(Pos.CENTER);

    VBox predifinedBox = new VBox(20);
    predifinedBox.setAlignment(Pos.CENTER);
    // Create a TextArea
    TextArea feedbackTextArea = new TextArea();
    feedbackTextArea.setPrefSize(200, 150);
    feedbackTextArea.setEditable(false);
    feedbackTextArea.setStyle("-fx-background-color: #f0f0f0;");
    feedbackTextArea.setPadding(new Insets(10, 10, 10, 10)); // top, right, bottom, left padding

// Enable text wrapping
    feedbackTextArea.setWrapText(true);

    Separator divider1 = createDivider();
    Separator divider2 = createDivider();
    Separator divider3 = createDivider();
    Separator divider4 = createDivider();
    Separator divider5 = createDivider();
    Separator divider6 = createDivider();

    VBox panelItemsBox = new VBox(35);
    panelItemsBox.setAlignment(Pos.TOP_CENTER);
    panelItemsBox.setPrefSize(600, 670);

    HBox controlHBox = new HBox(20);

    controlHBox.setPrefSize(440, 470);
    HBox bottomHBox  = new HBox(160);

    controlHBox.getChildren().addAll(controlVBox1, controlVBox2);
    panelItemsBox.getChildren().addAll(controlHBox, feedbackTextArea, bottomHBox);
      // Add panes to main content HBox
    contentHBox.getChildren().addAll(imagePane, panelItemsBox);

        // Ensure the HBox expands to the size of the AnchorPane
        AnchorPane.setTopAnchor(contentHBox, 100.0); // Below the title HBox
        AnchorPane.setBottomAnchor(contentHBox, 0.0); // Up to the bottom of the AnchorPane
        AnchorPane.setLeftAnchor(contentHBox, 0.0); // Up to the left of the AnchorPane
        AnchorPane.setRightAnchor(contentHBox, 0.0); // Up to the right of the AnchorPane

        // Set resizing behavior for imagePane and controlVBox
      HBox.setHgrow(imagePane, Priority.ALWAYS);
      HBox.setHgrow(controlVBox1, Priority.NEVER);
      controlVBox1.setMaxWidth(350); // Max width for the controls VBox


        // ComboBoxes and Button
        ComboBox<String> displayFractalsCombo = new ComboBox<>();
        displayFractalsCombo.setPrefSize(245, 25);
        displayFractalsCombo.setPromptText("Display predefined fractals");

        //add items to the combo box
        displayFractalsCombo.getItems().addAll(
               "SIERPINSKI",
                    "BARNSLEY",
                    "JULIA"
        );

        ComboBox<String> createFractalCombo = new ComboBox<>();
        createFractalCombo.setPrefSize(220, 25);
        createFractalCombo.setPromptText("Create a chosen fractal");

        ComboBox<String> changeParamsCombo = new ComboBox<>();
        changeParamsCombo.setPrefSize(220, 25);
        changeParamsCombo.setPromptText("Change fractal parameters");

        ComboBox<String> readFromFileCombo = new ComboBox<>();
        readFromFileCombo.setPrefSize(220, 25);
        readFromFileCombo.setPromptText("Read from txt file");

      TextField iterationsField = new TextField();
      iterationsField.setPromptText("Enter number of iterations");
      iterationsField.setPrefWidth(110);

    Separator separator = new Separator();
    separator.setOrientation(Orientation.HORIZONTAL);
    separator.setStyle("-fx-background-color: white;");

      Text generateText = new Text("Generate fractal from read file: ");
      generateText.setFill(Color.WHITE);

      Text createText = new Text("Create empty fractal file: ");
      createText.setFill(Color.WHITE);

      Text changeText = new Text("Change fractal parameters (read file first): ");
      changeText.setFill(Color.WHITE);

      generateText.setFont(new Font(15));
      createText.setFont(new Font(15));
      changeText.setFont(new Font(15));

      ComboBox<String> fileComboBox = new ComboBox<>();
      fileComboBox.setPromptText("Select a file");
      fileComboBox.setPrefWidth(110);
      File folder = getFiles(fileComboBox);

    Button confirmButton = new Button("Confirm text file");
    confirmButton.setStyle("-fx-text-fill: white; -fx-background-color: rgba(20,56,22,0.9);");
    confirmButton.setPrefWidth(120);

    Button confirmIterationsButton = new Button("Confirm Iterations");
    confirmIterationsButton.setStyle("-fx-background-color: rgba(20,56,22,0.9); -fx-text-fill: white;");
    confirmIterationsButton.setPrefWidth(120);

    Button printAsciiButton = new Button("Print ASCII fractal");
    printAsciiButton.setPrefWidth(210);

    ComboBox<String> createEmptyFractalCombo = new ComboBox<>();
    createEmptyFractalCombo.setPrefSize(210, 25);
    createEmptyFractalCombo.setPromptText("Create empty fractal");
    createEmptyFractalCombo.getItems().addAll("Julia", "Affine");

    TextField emptyFractalName = new TextField();
    emptyFractalName.setMaxWidth(210);
    emptyFractalName.setPromptText("Enter the name of the empty fractal file");

    Button confirmNameButton = new Button("Confirm new fractal file");
    confirmNameButton.setStyle("-fx-background-color: rgba(20,56,22,0.9); -fx-text-fill: white;");
    confirmNameButton.setPrefWidth(220);

    Button clearCanvasButton = new Button("Clear canvas");
    clearCanvasButton.setPrefWidth(220);

    Button exitButton = new Button("Exit application");
    exitButton.setStyle("-fx-background-color: rgba(56, 20, 20, 0.9); -fx-text-fill: white;");
    exitButton.setPrefWidth(220);

    Button changeMatrix = new Button("Change matrix A values");
    changeMatrix.setPrefWidth(220);
    changeMatrix.setVisible(false);

    Button changeVector = new Button("Change vector B values");
    changeVector.setPrefWidth(220);
    changeVector.setVisible(false);

    Button changeConstantC = new Button("Change constant C value");
    changeConstantC.setPrefWidth(220);
    changeConstantC.setVisible(false);

    Button changeMinCoords = new Button("Change min coordinates");
    changeMinCoords.setPrefWidth(220);
    changeMinCoords.setVisible(false);

    Button changeMaxCoords = new Button("Change max coordinates");
    changeMaxCoords.setPrefWidth(220);
    changeMaxCoords.setVisible(false);

    HBox displayFractalBox = new HBox(20);
    displayFractalBox.setAlignment(Pos.CENTER);
    displayFractalBox.getChildren().addAll(fileComboBox, confirmButton);

    HBox iterationButtonBox = new HBox(20);
    iterationButtonBox.setAlignment(Pos.CENTER);
    iterationButtonBox.getChildren().addAll(iterationsField, confirmIterationsButton);

    setOnActions(confirmButton, fileComboBox, folder, feedbackTextArea, confirmIterationsButton, iterationsField, printAsciiButton, imageView, clearCanvasButton, exitButton, displayFractalsCombo, confirmNameButton, createEmptyFractalCombo, emptyFractalName, changeMatrix, changeVector, changeMaxCoords, changeMinCoords, changeConstantC);


    generateFractalBox.getChildren().addAll(divider4,generateText,divider1, iterationButtonBox, printAsciiButton);

    createEmptyFractalBox.getChildren().addAll(divider3, createText, divider2, createEmptyFractalCombo, emptyFractalName, confirmNameButton);

    predifinedBox.getChildren().addAll(displayFractalsCombo, displayFractalBox);

    controlVBox1.getChildren().addAll(predifinedBox, generateFractalBox, createEmptyFractalBox);

    controlVBox2.getChildren().addAll(divider5, changeText, divider6,changeMatrix, changeVector, changeConstantC, changeMinCoords, changeMaxCoords);

    bottomHBox.getChildren().addAll(clearCanvasButton, exitButton);

        // Add title and content to the root layout
      layout.getChildren().addAll(titleHBox, contentHBox);

        // Set the position of the main content HBox
      AnchorPane.setTopAnchor(contentHBox, 100.0);
    }

  private static File getFiles(ComboBox<String> fileComboBox) {
    // TODO: ASK ABOUT THIS, IS THIS TOO SPECIFIC?
    File folder = new File("src/main/resources/textFiles/");
    File[] listOfFiles = folder.listFiles((dir, name) -> name.endsWith(".txt")); // filter .txt files

    if (listOfFiles != null) {
      for (File file : listOfFiles) {
        if (file.isFile()) {
          fileComboBox.getItems().add(file.getName());
        }
      }
    }
    return folder;
  }

  private void setOnActions(Button confirmButton, ComboBox<String> fileComboBox, File folder, TextArea feedbackTextArea, Button confirmIterationsButton, TextField iterationsField, Button printAsciiButton, ImageView imageView, Button clearCanvasButton, Button exitButton, ComboBox<String> displayFractalsCombo, Button confirmNameButton, ComboBox<String> createEmptyFractalCombo, TextField emptyFractalName, Button changeMatrix, Button changeVector, Button changeMaxCoords, Button changeMinCoords, Button changeConstantC) {
    confirmButton.setOnAction(
        e -> {
          String selectedFileName = fileComboBox.getValue();
          File file = new File(folder.getAbsolutePath() + "/" + selectedFileName);
          if (file.exists() && !file.isDirectory()) {
            try {
              this.description = chaosGameFileHandler.readFromFile(file.getAbsolutePath());
              // Initialize canvas and game here
              this.canvas =
                  new ChaosGameCanvas(
                      1000, 1000, this.description.getMinCoords(), this.description.getMaxCoords());
              this.game = new ChaosGame(this.description, this.canvas);
              feedbackTextArea.appendText("File read successfully: " + selectedFileName + "\n");
              changeMatrix.setVisible(true);
              changeVector.setVisible(true);
              changeMaxCoords.setVisible(true);
              changeMinCoords.setVisible(true);
              changeConstantC.setVisible(true);
            } catch (FileNotFoundException ex) {
              System.out.println("File not found: " + file.getAbsolutePath());
              ex.printStackTrace();
            }
          } else {
            System.out.println("File does not exist: " + file.getAbsolutePath());
          }
        });

    confirmIterationsButton.setOnAction(e -> {
      String iterations = iterationsField.getText();
      if (!iterations.isEmpty() && this.description != null) {
        int iterationsInt = Integer.parseInt(iterations);
        game.runSteps(iterationsInt);
        feedbackTextArea.appendText("Iterations completed successfully.\n");
        System.out.println("Iterations completed successfully.");
      } else {
        System.out.println("No iterations entered or no fractal data available.");
      }
    });

    printAsciiButton.setOnAction(e -> {
      if (this.canvas != null) {  // Check if the canvas has content
        Image fractalImage = this.canvas.generateFractalImage();
        imageView.setImage(fractalImage);
        feedbackTextArea.appendText("ASCII fractal printed.\n");
      } else {
        System.out.println("No fractal to display. Please run iterations first.");
      }
    });

    clearCanvasButton.setOnAction(e -> {
        imageView.setImage(null);
        feedbackTextArea.appendText("Canvas cleared.\n");
      });

    exitButton.setOnAction(e -> {
          Stage stage = (Stage) layout.getScene().getWindow();
          stage.close();
      });

    displayFractalsCombo.setOnAction(e -> {
      String selectedFractal = displayFractalsCombo.getValue();
      Image fractalImage = FractalController.drawFractal(selectedFractal);
      imageView.setImage(fractalImage);
      feedbackTextArea.appendText("Fractal displayed: " + selectedFractal + "\n");
    });

    confirmNameButton.setOnAction(e -> {
      String selectedFractalType = createEmptyFractalCombo.getValue();
      String newFileName = emptyFractalName.getText();
      if (selectedFractalType != null && newFileName != null && !newFileName.isEmpty()) {
        String fractalFilePath = "src/main/resources/textFiles/" + selectedFractalType.toLowerCase() + ".txt";
        try {
          ChaosGameDescription description = chaosGameFileHandler.readFromFile(fractalFilePath);
          // Update the values in the description to 0
          description.updateMatrix(0, 0, 0, 0);
          description.updateVector(0, 0);
          description.updateJuliaConstant(0, 0);
          description.setMinCoords(new Vector2D(0, 0));
          description.setMaxCoords(new Vector2D(0, 0));
          // Write the updated description to a new file
          chaosGameFileHandler.writeToFile(description, "src/main/resources/textFiles/" + newFileName + ".txt");
          feedbackTextArea.appendText("New fractal file created successfully: " + newFileName + ".txt\n");
        } catch (FileNotFoundException ex) {
          System.out.println("Fractal file not found: " + fractalFilePath);
          ex.printStackTrace();
        }
      } else {
        System.out.println("No fractal type selected or no file name entered.");
      }
    });

    changeMatrix.setOnAction(e -> {
        // Create a new Stage for the pop-up window
        Stage matrixEditorStage = new Stage();
        matrixEditorStage.setTitle("Edit Matrix Values");

        // Create a GridPane for the 2x2 matrix layout
        GridPane matrixGrid = new GridPane();
        matrixGrid.setHgap(10);
        matrixGrid.setVgap(10);
        matrixGrid.setPadding(new Insets(10, 10, 10, 10));

        Matrix2x2 matrix = description.getMatrix().get(0);

        // Create four TextField objects, one for each cell in the matrix
        TextField cell00 = new TextField(String.valueOf(matrix.getA00()));
        TextField cell01 = new TextField(String.valueOf(matrix.getA01()));
        TextField cell10 = new TextField(String.valueOf(matrix.getA10()));
        TextField cell11 = new TextField(String.valueOf(matrix.getA11()));

        // Add each TextField to the GridPane at the appropriate position
        matrixGrid.add(cell00, 0, 0);
        matrixGrid.add(cell01, 1, 0);
        matrixGrid.add(cell10, 0, 1);
        matrixGrid.add(cell11, 1, 1);

        // Create a TextField for the user to enter a file name
        TextField fileNameField = new TextField();
        fileNameField.setPromptText("Enter file name");

        // Create a Button for the user to submit their changes
        Button submitButton = new Button("Submit Changes");
        submitButton.setOnAction(l -> {
          // Update the matrix values in the description
          description.updateMatrix(
                  Double.parseDouble(cell00.getText()),
                  Double.parseDouble(cell01.getText()),
                  Double.parseDouble(cell10.getText()),
                  Double.parseDouble(cell11.getText())
          );

          // Get the file name from the TextField
          String fileName = fileNameField.getText();

          // If the file name is not empty, write the updated description to a new file
          if (!fileName.isEmpty()) {
            chaosGameFileHandler.writeToFile(description, "src/main/resources/textFiles/" + fileName + ".txt");
            feedbackTextArea.appendText("Changes saved to new file: " + fileName + ".txt\n");
          }

          // Close the matrix editor stage
          matrixEditorStage.close();
        });

        // Add the GridPane and the submit button to a VBox
        VBox vbox = new VBox(10, matrixGrid, fileNameField,submitButton);
        vbox.setAlignment(Pos.CENTER);

        // Add the VBox to the Stage
        matrixEditorStage.setScene(new Scene(vbox));

        // Show the Stage
        matrixEditorStage.show();
      });

    changeVector.setOnAction(e -> {
          // Create a new Stage for the pop-up window
          Stage vectorEditorStage = new Stage();
          vectorEditorStage.setTitle("Edit Vector Values");

          GridPane vectorGrid = new GridPane();
          vectorGrid.setHgap(10);
          vectorGrid.setVgap(10);
          vectorGrid.setPadding(new Insets(10, 10, 10, 10));

          Vector2D vector = description.getVector();

          TextField cell0 = new TextField(String.valueOf(vector.getX0()));
          TextField cell1 = new TextField(String.valueOf(vector.getX1()));

          vectorGrid.add(cell0, 0, 0);
          vectorGrid.add(cell1, 1, 0);

          TextField fileNameField = new TextField();
          fileNameField.setPromptText("Enter file name");

          Button submitButton = new Button("Submit Changes");
          submitButton.setOnAction(l -> {
              description.updateVector(
                      Double.parseDouble(cell0.getText()),
                      Double.parseDouble(cell1.getText())
              );

              String fileName = fileNameField.getText();

              if (!fileName.isEmpty()) {
                  chaosGameFileHandler.writeToFile(description, "src/main/resources/textFiles/" + fileName + ".txt");
                feedbackTextArea.appendText("Changes saved to new file: " + fileName + ".txt\n");
              }

              vectorEditorStage.close();
            });

          VBox vbox = new VBox(10, vectorGrid, fileNameField, submitButton);
          vbox.setAlignment(Pos.CENTER);

          vectorEditorStage.setScene(new Scene(vbox));

          vectorEditorStage.show();


    });

    changeMaxCoords.setOnAction(e ->{

      Stage maxCoordsEditorStage = new Stage();
      maxCoordsEditorStage.setTitle("Edit Max Coordinates");

      GridPane maxCoordsGrid = new GridPane();
      maxCoordsGrid.setHgap(10);
      maxCoordsGrid.setVgap(10);
      maxCoordsGrid.setPadding(new Insets(10, 10, 10, 10));

      Vector2D maxCoords = description.getMaxCoords();

      TextField cell0 = new TextField(String.valueOf(maxCoords.getX0()));
      TextField cell1 = new TextField(String.valueOf(maxCoords.getX1()));

      maxCoordsGrid.add(cell0, 0, 0);
      maxCoordsGrid.add(cell1, 1, 0);

      TextField fileNameField = new TextField();
      fileNameField.setPromptText("Enter file name");

      Button submitButton = new Button("Submit Changes");
      submitButton.setOnAction(l -> {
          description.setMaxCoords(
              new Vector2D(
              Double.parseDouble(cell0.getText()),
              Double.parseDouble(cell1.getText())
              )
          );

          String fileName = fileNameField.getText();

          if (!fileName.isEmpty()) {
              chaosGameFileHandler.writeToFile(description, "src/main/resources/textFiles/" + fileName + ".txt");
            feedbackTextArea.appendText("Changes saved to new file: " + fileName + ".txt\n");
          }

          maxCoordsEditorStage.close();
          });

      VBox vbox = new VBox(10, maxCoordsGrid, fileNameField, submitButton);
      vbox.setAlignment(Pos.CENTER);

      maxCoordsEditorStage.setScene(new Scene(vbox));

      maxCoordsEditorStage.show();

      });

    changeMinCoords.setOnAction(e ->{
                Stage minCoordsEditorStage = new Stage();
                minCoordsEditorStage.setTitle("Edit Min Coordinates");

                GridPane minCoordsGrid = new GridPane();
                minCoordsGrid.setHgap(10);
                minCoordsGrid.setVgap(10);
                minCoordsGrid.setPadding(new Insets(10, 10, 10, 10));

                Vector2D minCoords = description.getMinCoords();

                TextField cell0 = new TextField(String.valueOf(minCoords.getX0()));
                TextField cell1 = new TextField(String.valueOf(minCoords.getX1()));

                minCoordsGrid.add(cell0, 0, 0);
                minCoordsGrid.add(cell1, 1, 0);

                TextField fileNameField = new TextField();
                fileNameField.setPromptText("Enter file name");

                Button submitButton = new Button("Submit Changes");
                submitButton.setOnAction(l -> {
                  description.setMinCoords(
                          new Vector2D(
                                  Double.parseDouble(cell0.getText()),
                                  Double.parseDouble(cell1.getText())
                          )
                  );

                  String fileName = fileNameField.getText();

                  if (!fileName.isEmpty()) {
                    chaosGameFileHandler.writeToFile(description, "src/main/resources/textFiles/" + fileName + ".txt");
                    feedbackTextArea.appendText("Changes saved to new file: " + fileName + ".txt\n");
                  }

                  minCoordsEditorStage.close();
                });

                VBox vbox = new VBox(10, minCoordsGrid, fileNameField, submitButton);
                vbox.setAlignment(Pos.CENTER);

                minCoordsEditorStage.setScene(new Scene(vbox));

                minCoordsEditorStage.show();
              });

    changeConstantC.setOnAction(e -> {
      Stage constantCEditorStage = new Stage();
      constantCEditorStage.setTitle("Edit Constant C Value");

      TextField realPartField = new TextField();
      realPartField.setPromptText("Enter the real part of the constant C");
      TextField imaginaryPartField = new TextField();
      imaginaryPartField.setPromptText("Enter the imaginary part of the constant C");

      TextField fileNameField = new TextField();
      fileNameField.setPromptText("Enter file name");

      Button submitButton = new Button("Submit Changes");
      submitButton.setOnAction(l -> {
        description.updateJuliaConstant(
            Double.parseDouble(realPartField.getText()),
            Double.parseDouble(imaginaryPartField.getText())
        );

        String fileName = fileNameField.getText();
        if(!fileName.isEmpty()){
          chaosGameFileHandler.writeToFile(description, "src/main/resources/textFiles/" + fileName + ".txt");
          feedbackTextArea.appendText("Changes saved to new file: " + fileName + ".txt\n");
        }
        constantCEditorStage.close();
      });

      VBox vbox = new VBox(10, realPartField, imaginaryPartField, fileNameField, submitButton);
      vbox.setAlignment(Pos.CENTER);

      constantCEditorStage.setScene(new Scene(vbox));

      constantCEditorStage.show();

    });
  }

  public AnchorPane getLayout() {
        return layout;
    }
  private Separator createDivider() {
    Separator separator = new Separator();
    separator.setOrientation(Orientation.HORIZONTAL);
    separator.setStyle("-fx-background-color: white;");
    return separator;
  }

}

