package edu.ntnu.stud.controller;
import edu.ntnu.stud.model.FileOperationException;
import edu.ntnu.stud.model.Validators;
import edu.ntnu.stud.model.chaosGame.ChaosGame;
import edu.ntnu.stud.model.chaosGame.ChaosGameCanvas;
import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
import edu.ntnu.stud.model.chaosGame.ChaosGameFileHandler;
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
import java.util.Arrays;
import java.util.List;
import java.util.function.BiConsumer;


public class UiActionController {
  private ChaosGameDescription description;
  private ChaosGameFileHandler chaosGameFileHandler;
  private ChaosGameCanvas canvas;
  private ChaosGame game;
  private final Stage editorStage = new Stage();
  private UiParameterController uiParameterController;

  public static final int HEIGHT = 1000;
  public static final int WIDTH = 1070;


  public UiActionController(UiParameterController uiParameterController) {
    this.uiParameterController = uiParameterController;
  }

  public void setChaosGameFileHandler(ChaosGameFileHandler chaosGameFileHandler) {
    this.chaosGameFileHandler = chaosGameFileHandler;
  }

  private void initializeCanvasAndGame() {
    this.canvas = new ChaosGameCanvas(WIDTH, HEIGHT, this.description.getMinCoords(), this.description.getMaxCoords());
    this.game = new ChaosGame(description, canvas);
  }

  public void confirmButton(ComboBox<String> fileComboBox, File folder, TextArea feedbackTextArea, Button changeMatrix, Button changeVector, Button changeMaxCoords, Button changeMinCoords, Button changeConstantC) {
    if (uiParameterController == null) {
      feedbackTextArea.appendText("UiParameterController is not initialized \n");
      return;
    }
      String selectedFileName = fileComboBox.getValue();
    File file = new File(folder.getAbsolutePath() + "/" + selectedFileName);
    if (file.exists() && !file.isDirectory()) {
      try {
        Validators.validateFileExists(file);
        this.description = readDescriptionFromFile(file);
        uiParameterController.setDescription(this.description); // set the description in UiParameterController
        initializeCanvasAndGame();
        updateUI(feedbackTextArea, changeMatrix, changeVector, changeMaxCoords, changeMinCoords, changeConstantC);
      } catch (FileNotFoundException ex) {
        Validators.logException(ex, "File not found: " + selectedFileName);
        feedbackTextArea.appendText("File not found: " + selectedFileName + "\n");
      }
    } else {
      feedbackTextArea.appendText("File does not exist: " + selectedFileName + "\n");
    }
  }

  private ChaosGameDescription readDescriptionFromFile(File file) throws FileNotFoundException {
    return chaosGameFileHandler.readFromFile(file.getAbsolutePath());
  }

  private void updateUI(TextArea feedbackTextArea, Button changeMatrix, Button changeVector, Button changeMaxCoords, Button changeMinCoords, Button changeConstantC) {
    changeMatrix.setVisible(true);
    changeVector.setVisible(true);
    changeMaxCoords.setVisible(true);
    changeMinCoords.setVisible(true);
    changeConstantC.setVisible(true);
    feedbackTextArea.appendText("File loaded successfully.\n ");
  }

  public static File getFiles(ComboBox<String> fileComboBox) {
    File folder = new File("src/main/resources/textFiles/");

    File[] listOfFiles = folder.listFiles((dir, name) -> name.endsWith(".txt"));

      if (listOfFiles != null) {
        Arrays.stream(listOfFiles)
                .filter(File::isFile)
                .map(File::getName)
                .filter(name -> !fileComboBox.getItems().contains(name))
                .forEach(fileComboBox.getItems()::add);
    }
    return folder;
  }

  public void confirmNameButton(
          ComboBox<String> fileComboBox,
          TextArea feedbackTextArea,
          ComboBox<String> createEmptyFractalCombo,
          TextField emptyFractalName) {
    String selectedFractalType = createEmptyFractalCombo.getValue();
    String newFileName = emptyFractalName.getText();
    if (selectedFractalType != null && newFileName != null && !newFileName.isEmpty()) {
      String fractalFilePath = "src/main/resources/textFiles/" + selectedFractalType.toLowerCase() + ".txt";
      try {
        ChaosGameDescription description = chaosGameFileHandler.readFromFile(fractalFilePath);
        updateValues(description);
        // Write the updated description to a new file
        chaosGameFileHandler.writeToFile(description, "src/main/resources/textFiles/" + newFileName + ".txt");
        feedbackTextArea.appendText("New fractal file created successfully: " + newFileName + ".txt\n");
        getFiles(fileComboBox);
      } catch (FileOperationException e) {
        Validators.logException(e, "An error occurred while writing to the file: " + newFileName + ".txt");
        feedbackTextArea.appendText("An error occurred while writing to the file: " + newFileName + ".txt\n");
      } catch (FileNotFoundException e) {
        Validators.logException(e, "An error occurred while writing to the file: " + newFileName + ".txt");
      }
    } else {
      feedbackTextArea.appendText("No fractal type selected or no file name entered.");
    }
  }

  private static void updateValues(ChaosGameDescription description) {
    // Update the values in the description to 0
    description.updateMatrix(0, 0, 0, 0);
    description.updateVector(0, 0);
    description.updateJuliaConstant(0, 0);
    description.setMinCoords(new Vector2D(0, 0));
    description.setMaxCoords(new Vector2D(0, 0));
  }

  public void displayFractalsCombo(TextArea feedbackTextArea, ImageView imageView, ComboBox<String> displayFractalsCombo) {
    String selectedFractal = displayFractalsCombo.getValue();
    Image fractalImage = UiFractalController.drawFractal(selectedFractal);
    imageView.setImage(fractalImage);
    feedbackTextArea.appendText("Fractal displayed: " + selectedFractal + "\n");
  }

  public void printAsciiButton(TextArea feedbackTextArea, ImageView imageView) {
    if (this.canvas != null) {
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
    } else {
      feedbackTextArea.appendText("No iterations entered or no fractal data available.\n");
    }
  }

  public void changeParameter(String title, List<TextField> textFields, TextArea feedbackTextArea, BiConsumer<List<TextField>, TextArea> action){
    editorStage.setTitle(title);
    editorStage.setAlwaysOnTop(true);

    GridPane grid = new GridPane();
    grid.setHgap(10);
    grid.setVgap(10);
    grid.setPadding(new Insets(10, 10, 10, 10));

    for (int i = 0; i < textFields.size(); i++) {
      grid.add(textFields.get(i), i %2, i/2);
    }

    TextField fileNameField = new TextField();
    fileNameField.setPromptText("Enter file name");

    Button submitButton = new Button("Submit Changes");
    submitButton.setOnAction(l -> {
      action.accept(textFields, feedbackTextArea);
      editorStage.close();
    });

    VBox vbox = new VBox(10, grid, fileNameField, submitButton);
    vbox.setAlignment(Pos.CENTER);

    editorStage.setScene(new Scene(vbox));

    editorStage.show();
  }

  public void changeConstantC(TextArea feedbackTextArea) {
    try {
      List<TextField> textFields = List.of(
              new TextField(String.valueOf(description.getJuliaConstant().getX0())),
              new TextField(String.valueOf(description.getJuliaConstant().getX1()))
      );
      TextField fileNameField = new TextField();
      fileNameField.setPromptText("Enter file name");
      changeParameter(
              "Edit Constant C Value", textFields,feedbackTextArea, (fields, feedbackArea) -> {

                description.updateJuliaConstant(
                        Double.parseDouble(fields.get(0).getText()),
                        Double.parseDouble(fields.get(1).getText()));
                String fileName = fileNameField.getText();
                if (!fileName.isEmpty()) {
                  try {
                    chaosGameFileHandler.writeToFile(
                            description, "src/main/resources/textFiles/" + fileName + ".txt");
                  } catch (FileOperationException e) {
                    throw new RuntimeException(e);
                  }
                  feedbackTextArea.appendText("Changes saved to new file: " + fileName + ".txt\n");
                }
              });
    } catch (Exception ex) {
      feedbackTextArea.appendText("Affine txt does not include constant C value \n");
    }
  }

}
