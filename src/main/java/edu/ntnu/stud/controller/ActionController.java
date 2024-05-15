package edu.ntnu.stud.controller;

import edu.ntnu.stud.model.FileOperationException;
import edu.ntnu.stud.model.validators.ExceptionValidator;
import edu.ntnu.stud.model.chaosGame.ChaosGame;
import edu.ntnu.stud.model.chaosGame.ChaosGameCanvas;
import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
import edu.ntnu.stud.model.chaosGame.ChaosGameFileHandler;
import edu.ntnu.stud.model.math.Vector2D;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.*;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.function.Predicate;

public class ActionController {
  private ChaosGameDescription description;
  private ChaosGameFileHandler chaosGameFileHandler;
  private ChaosGameCanvas canvas;
  private ChaosGame game;
  private final ParameterController parameterController;
  private static final String FILE_NOT_FOUND = "File not found: ";
  private static final String FILE_DOES_NOT_EXIST = "File does not exist: ";
  private static final String TEXT_FILES_DIR = "src/main/resources/textFiles/";

  public static final int HEIGHT = 1000;
  public static final int WIDTH = 1070;

  public ActionController(ParameterController parameterController) {
    this.parameterController = parameterController;
  }

  public void setChaosGameFileHandler(ChaosGameFileHandler chaosGameFileHandler) {
    this.chaosGameFileHandler = chaosGameFileHandler;
  }

  private void initializeCanvasAndGame() {
    this.canvas = new ChaosGameCanvas(WIDTH, HEIGHT, this.description.getMinCoords(), this.description.getMaxCoords());
    this.game = new ChaosGame(description, canvas);
  }

  public void confirmButton(ComboBox<String> fileComboBox, File folder, TextArea feedbackTextArea, Button changeMatrix, Button changeVector, Button changeMaxCoords, Button changeMinCoords, Button changeConstantC) {
    String selectedFileName = fileComboBox.getValue();
    File file = new File(folder.getAbsolutePath() + "/" + selectedFileName);
    if (validateAndLoadFile(file, feedbackTextArea)) {
      parameterController.setDescription(this.description, file.getAbsolutePath()); // set the description and originalFilePath in ParameterController
      initializeCanvasAndGame();
      updateUI(feedbackTextArea, changeMatrix, changeVector, changeMaxCoords, changeMinCoords, changeConstantC);
    }
  }

  private boolean validateAndLoadFile(File file, TextArea feedbackTextArea) {
    if (file.exists() && !file.isDirectory()) {
      try {
        ExceptionValidator.validateFileExists(file);
        this.description = readDescriptionFromFile(file);
        return true;
      } catch (FileNotFoundException ex) {
        ExceptionValidator.logException(ex, FILE_NOT_FOUND + file.getName());
        updateFeedback(feedbackTextArea, FILE_NOT_FOUND + file.getName());
      }
    } else {
      updateFeedback(feedbackTextArea, FILE_DOES_NOT_EXIST + file.getName());
    }
    return false;
  }

  private ChaosGameDescription readDescriptionFromFile(File file) throws FileNotFoundException {
    return chaosGameFileHandler.readFromFile(file.getAbsolutePath());
  }

  private void updateUI(TextArea feedbackTextArea, Button... controls) {
    setControlVisibility(true, controls);
    updateFeedback(feedbackTextArea, "File loaded successfully.");
  }

  public static File getFiles(ComboBox<String> fileComboBox) {
    List<String> files = listFilesInDirectory(TEXT_FILES_DIR, name -> name.endsWith(".txt"));
    files.forEach(fileComboBox.getItems()::add);
    return new File(TEXT_FILES_DIR);
  }

  public static List<String> listFilesInDirectory(String directory, Predicate<String> filter) {
    File folder = new File(directory);
    return Arrays.stream(Optional.ofNullable(folder.listFiles()).orElse(new File[0]))
            .filter(File::isFile)
            .map(File::getName)
            .filter(filter)
            .collect(Collectors.toList());
  }

  public void confirmNameButton(
          ComboBox<String> fileComboBox,
          TextArea feedbackTextArea,
          ComboBox<String> createEmptyFractalCombo,
          TextField emptyFractalName) {
    String selectedFractalType = createEmptyFractalCombo.getValue();
    String newFileName = emptyFractalName.getText();
    if (selectedFractalType != null && newFileName != null && !newFileName.isEmpty()) {
      String fractalFilePath = TEXT_FILES_DIR + selectedFractalType.toLowerCase() + ".txt";
      try {
        ChaosGameDescription description = chaosGameFileHandler.readFromFile(fractalFilePath);
        updateValues(description);
        chaosGameFileHandler.writeToFile(description, TEXT_FILES_DIR + newFileName + ".txt");
        updateFeedback(feedbackTextArea, "New fractal file created successfully: " + newFileName + ".txt");
        updateFileComboBox(fileComboBox);
      } catch (FileOperationException | FileNotFoundException e) {
        handleFileOperationError(e, feedbackTextArea, newFileName);
      }
    } else {
      updateFeedback(feedbackTextArea, "No fractal type selected or no file name entered.");
    }
  }

  private static void updateValues(ChaosGameDescription description) {
    description.updateMatrix(0, 0.0, 0.0, 0.0, 0.0); // Ensure correct data types
    description.updateVector(0, 0.0, 0.0); // Ensure correct data types
    description.updateJuliaConstant(0.0, 0.0);
    description.setMinCoords(new Vector2D(0.0, 0.0)); // Ensure correct data types
    description.setMaxCoords(new Vector2D(0.0, 0.0)); // Ensure correct data types
  }

  public void displayFractalsCombo(TextArea feedbackTextArea, ImageView imageView, ComboBox<String> displayFractalsCombo) {
    String selectedFractal = displayFractalsCombo.getValue();
    Image fractalImage = FractalController.drawFractal(selectedFractal);
    imageView.setImage(fractalImage);
    updateFeedback(feedbackTextArea, "Fractal displayed: " + selectedFractal);
  }

  public void printAsciiButton(TextArea feedbackTextArea, ImageView imageView) {
    if (this.canvas != null) {
      Image fractalImage = this.canvas.generateFractalImage();
      imageView.setImage(fractalImage);
      updateFeedback(feedbackTextArea, "ASCII fractal printed.");
    } else {
      updateFeedback(feedbackTextArea, "No fractal to display. Please run iterations first.");
    }
  }

  public void confirmIterationsButton(TextArea feedbackTextArea, TextField iterationsField) {
    String iterations = iterationsField.getText();
    if (!iterations.isEmpty() && this.description != null) {
      int iterationsInt = Integer.parseInt(iterations);
      game.runSteps(iterationsInt);
      updateFeedback(feedbackTextArea, "Iterations completed successfully.");
    } else {
      updateFeedback(feedbackTextArea, "No iterations entered or no fractal data available.");
    }
  }

  private void updateFeedback(TextArea feedbackTextArea, String message) {
    feedbackTextArea.appendText(message + "\n");
  }

  private void setControlVisibility(boolean visible, Button... buttons) {
    for (Button button : buttons) {
      button.setVisible(visible);
    }
  }

  private void handleFileOperationError(Exception e, TextArea feedbackTextArea, String fileName) {
    ExceptionValidator.logException(e, "Error handling file: " + fileName);
    updateFeedback(feedbackTextArea, "Error occurred while handling file: " + fileName);
  }

  private void updateFileComboBox(ComboBox<String> fileComboBox) {
    List<String> files = listFilesInDirectory(TEXT_FILES_DIR, name -> name.endsWith(".txt"));
    files.forEach(name -> {
      if (!fileComboBox.getItems().contains(name)) {
        fileComboBox.getItems().add(name);
      }
    });
  }
}
