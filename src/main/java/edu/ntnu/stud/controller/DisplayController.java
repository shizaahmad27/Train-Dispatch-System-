package edu.ntnu.stud.controller;
import edu.ntnu.stud.model.chaosGame.ChaosGame;
import edu.ntnu.stud.model.chaosGame.ChaosGameCanvas;
import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
import edu.ntnu.stud.model.chaosGame.ChaosGameFileHandler;
import edu.ntnu.stud.model.math.Matrix2x2;
import edu.ntnu.stud.model.math.Vector2D;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.*;

public class DisplayController {
  private ChaosGameDescription description;
  private ChaosGameFileHandler chaosGameFileHandler;
  private ChaosGameCanvas canvas;
  private ChaosGame game;

  public DisplayController() {
  }

  public DisplayController( ChaosGameFileHandler chaosGameFileHandler) {
    this.chaosGameFileHandler = new ChaosGameFileHandler();
  }

  public void setChaosGameFileHandler(ChaosGameFileHandler chaosGameFileHandler) {
    this.chaosGameFileHandler = chaosGameFileHandler;
  }
  public void confirmButton(ComboBox<String> fileComboBox, File folder, TextArea feedbackTextArea, Button changeMatrix, Button changeVector, Button changeMaxCoords, Button changeMinCoords, Button changeConstantC) {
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
        feedbackTextArea.appendText("File not found: " + selectedFileName + "\n");
      }
    } else {
      System.out.println("File does not exist: " + file.getAbsolutePath());
    }
  }

  public static File getFiles(ComboBox<String> fileComboBox) {
    // TODO: ASK ABOUT THIS, IS THIS TOO SPECIFIC?
    File folder = new File("src/main/resources/textFiles/");
    File[] listOfFiles = folder.listFiles((dir, name) -> name.endsWith(".txt")); // filter .txt files

    if (listOfFiles != null) {
      for (File file : listOfFiles) {
        if (file.isFile()) {
          if(fileComboBox.getItems().contains(file.getName())) {
            continue;
          }
          fileComboBox.getItems().add(file.getName());
        }
      }
    }
    return folder;
  }

  public void changeConstantC(TextArea feedbackTextArea) {
    try{
      Stage constantCEditorStage = new Stage();
      constantCEditorStage.setTitle("Edit Constant C Value");
      constantCEditorStage.setAlwaysOnTop(true);

      // Get the current constant C values
      Vector2D constantC = description.getJuliaConstant();

      // Create text fields with the current constant C values as the initial text
      TextField realPartField = new TextField(String.valueOf(constantC.getX0()));
      TextField imaginaryPartField = new TextField(String.valueOf(constantC.getX1()));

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

    } catch (Exception ex){
      feedbackTextArea.appendText("Affine txt does not include constant c \n");
    }
  }

  public void changeMinCoords(TextArea feedbackTextArea) {
    Stage minCoordsEditorStage = new Stage();
    minCoordsEditorStage.setTitle("Edit Min Coordinates");
    minCoordsEditorStage.setAlwaysOnTop(true);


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
  }

  public void changeMaxCoords(TextArea feedbackTextArea) {
    Stage maxCoordsEditorStage = new Stage();
    maxCoordsEditorStage.setTitle("Edit Max Coordinates");
    maxCoordsEditorStage.setAlwaysOnTop(true);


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
  }

  public void changeVector(TextArea feedbackTextArea) {
    try{
      // Create a new Stage for the pop-up window
      Stage vectorEditorStage = new Stage();
      vectorEditorStage.setTitle("Edit Vector Values");
      vectorEditorStage.setAlwaysOnTop(true);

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
    } catch (Exception ex){
      feedbackTextArea.appendText("Julia txt does not include vector values \n");
    }
  }

  public void changeMatrix(TextArea feedbackTextArea) {
    try{
      // Create a new Stage for the pop-up window
      Stage matrixEditorStage = new Stage();
      matrixEditorStage.setTitle("Edit Matrix Values");
      matrixEditorStage.setAlwaysOnTop(true);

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
      matrixEditorStage.show();}
    catch (Exception ex){
      feedbackTextArea.appendText("Julia txt does not include matrix values \n");
    }
  }

  public void confirmNameButton(ComboBox<String> fileComboBox, TextArea feedbackTextArea, ComboBox<String> createEmptyFractalCombo, TextField emptyFractalName) {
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
        getFiles(fileComboBox);
      } catch (FileNotFoundException ex) {
        feedbackTextArea.appendText("File not found: " + fractalFilePath + "\n");
      }
    } else {
      System.out.println("No fractal type selected or no file name entered.");
    }
  }

  public static void displayFractalsCombo(TextArea feedbackTextArea, ImageView imageView, ComboBox<String> displayFractalsCombo) {
    String selectedFractal = displayFractalsCombo.getValue();
    Image fractalImage = FractalController.drawFractal(selectedFractal);
    imageView.setImage(fractalImage);
    feedbackTextArea.appendText("Fractal displayed: " + selectedFractal + "\n");
  }

  public void printAsciiButton(TextArea feedbackTextArea, ImageView imageView) {
    if (this.canvas != null) {  // Check if the canvas has content
      Image fractalImage = this.canvas.generateFractalImage();
      imageView.setImage(fractalImage);
      feedbackTextArea.appendText("ASCII fractal printed.\n");
    } else {
      feedbackTextArea.appendText("No fractal to display. Please run iterations first.\n");
    }
  }

  public void confirmIterationsButton(TextArea feedbackTextArea, TextField iterationsField) {
    String iterations = iterationsField.getText();
    if (!iterations.isEmpty() && this.description != null) {
      int iterationsInt = Integer.parseInt(iterations);
      game.runSteps(iterationsInt);
      feedbackTextArea.appendText("Iterations completed successfully.\n");
      System.out.println("Iterations completed successfully.");
    } else {
      feedbackTextArea.appendText("No iterations entered or no fractal data available.\n");
    }
  }
}
