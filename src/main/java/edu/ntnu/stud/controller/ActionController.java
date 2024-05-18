package edu.ntnu.stud.controller;

import edu.ntnu.stud.controller.parameterActionController.ParameterController;
import edu.ntnu.stud.model.chaosGame.*;
import edu.ntnu.stud.model.exception.FileOperationException;
import edu.ntnu.stud.model.interfaces.Transform2D;
import edu.ntnu.stud.model.math.Complex;
import edu.ntnu.stud.model.math.Matrix2x2;
import edu.ntnu.stud.model.transformation.AffineTransform2D;
import edu.ntnu.stud.model.transformation.JuliaTransform;
import edu.ntnu.stud.model.transformation.MandelbrotSet;
import edu.ntnu.stud.model.validators.FileExceptionValidator;
import edu.ntnu.stud.model.math.Vector2D;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

import java.io.*;
import java.util.ArrayList;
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
  private MediatorController mediatorController;
  private final ParameterController parameterController;
  private static final String FILE_NOT_FOUND = "File not found: ";
  private static final String FILE_DOES_NOT_EXIST = "File does not exist: ";
  private static final String TEXT_FILES_DIR = "src/main/resources/textFiles/";
  private boolean mandelbrotSet = false;
  private int mandelbrotIterations = 40;

  public static final int HEIGHT = 1000;
  public static final int WIDTH = 1000;

  public ActionController(ParameterController parameterController, MediatorController mediatorController) {
    this.parameterController = parameterController;
    this.mediatorController = mediatorController;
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
        FileExceptionValidator.validateFileExists(file);
        this.description = readDescriptionFromFile(file);
        return true;
      } catch (FileNotFoundException ex) {
        FileExceptionValidator.logException(ex, FILE_NOT_FOUND + file.getName());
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
    setControlVisibility(controls);
    updateFeedback(feedbackTextArea, "File loaded successfully.");
  }

  public File getFiles(ComboBox<String> fileComboBox) {
    List<String> files = listFilesInDirectory(TEXT_FILES_DIR, name -> name.endsWith(".txt"));
    files.forEach(fileComboBox.getItems()::add);
    return new File(TEXT_FILES_DIR);
  }

  public List<String> listFilesInDirectory(String directory, Predicate<String> filter) {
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
          TextField emptyFractalName,
          TextField numTransformationsField) {

    String selectedFractalType = createEmptyFractalCombo.getValue();
    String newFileName = emptyFractalName.getText();

    if (selectedFractalType != null && newFileName != null && !newFileName.isEmpty()) {
      String newFilePath = TEXT_FILES_DIR + newFileName + ".txt";
      ChaosGameDescription description = null;

      try {
        if ("Affine".equalsIgnoreCase(selectedFractalType)) {
          int numTransformations = Integer.parseInt(numTransformationsField.getText());
          description = createEmptyAffineDescription(numTransformations);
        } else if ("Julia".equalsIgnoreCase(selectedFractalType)) {
          description = createEmptyJuliaDescription();
        }

        if (description != null) {
          chaosGameFileHandler.writeToFile(description, newFilePath);
          updateFeedback(feedbackTextArea, "New fractal file created successfully: " + newFileName + ".txt");
          mediatorController.updateFileComboBox(fileComboBox);
        }
      } catch (NumberFormatException e) {
        updateFeedback(feedbackTextArea, "Invalid number of transformations entered.");
      } catch (FileOperationException e) {
        handleFileOperationError(e, feedbackTextArea, newFileName);
      }
    } else {
      updateFeedback(feedbackTextArea, "No fractal type selected or no file name entered.");
    }
  }


  private ChaosGameDescription createEmptyAffineDescription(int numTransformations) {
    Vector2D minCoords = new Vector2D(0.0, 0.0);
    Vector2D maxCoords = new Vector2D(1.0, 1.0);
    List<Transform2D> transforms = new ArrayList<>();
    for (int i = 0; i < numTransformations; i++) {
      transforms.add(new AffineTransform2D(new Matrix2x2(0.0, 0.0, 0.0, 0.0), new Vector2D(0.0, 0.0)));
    }
    return new ChaosGameDescription(minCoords, maxCoords, transforms);
  }

  private ChaosGameDescription createEmptyJuliaDescription() {
    Vector2D minCoords = new Vector2D(0.0, 0.0);
    Vector2D maxCoords = new Vector2D(1.0, 1.0);
    List<Transform2D> transforms = new ArrayList<>();
    transforms.add(new JuliaTransform(new Complex(0.0, 0.0), 1));
    return new ChaosGameDescription(minCoords, maxCoords, transforms);
  }

  public void addIteration() {
    if (this.mandelbrotSet && mandelbrotIterations < 1000) {
      this.mandelbrotIterations += 10;
    }
  }

  public void subIteration() {
    if (this.mandelbrotSet && this.mandelbrotIterations > 10) {
      this.mandelbrotIterations -= 10;
    }
  }


  public void displayFractalsCombo(TextArea feedbackTextArea, ImageView imageView, ComboBox<String> displayFractalsCombo) {
    String selectedFractal = displayFractalsCombo.getValue();
    try {
      this.description = ChaosGameDescriptionFactory.createFractal(selectedFractal);
      initializeCanvasAndGame();
      Image fractalImage;
      if (selectedFractal.equals("Mandelbrot")) {
        this.mandelbrotSet = true;
        MandelbrotSet mandelbrotSet = new MandelbrotSet(WIDTH, HEIGHT,  mandelbrotIterations);
        fractalImage = mandelbrotSet.generateMandelbrotSet();
        canvas = null;
      } else {
        this.mandelbrotSet = false;
        game.runSteps(10000000);
        fractalImage = canvas.generateFractalImage();
      }
      imageView.setImage(fractalImage);
      updateFeedback(feedbackTextArea, "Fractal displayed: " + selectedFractal);

    } catch (FileNotFoundException e) {
      FileExceptionValidator.logException(
              e, "An error occurred while creating the fractal: " + selectedFractal);
      updateFeedback(feedbackTextArea, "Unable to display fractal. File not found.");
    }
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

  public void changeColorOfCanvas(ImageView imageView) {
    if (this.canvas != null) {
      ChaosGameCanvas.colorCounter++;
      imageView.setImage(canvas.generateFractalImage());
    }
  }

  public void confirmIterationsButton(TextArea feedbackTextArea, TextField iterationsField) {
    try {
      runIterations(feedbackTextArea, iterationsField);
    } catch (NumberFormatException e) {
      updateFeedback(feedbackTextArea, "Invalid number of iterations entered. Must be an integer in the range [1, 10000000].\n");
    }
  }

  private void runIterations(TextArea feedbackTextArea, TextField iterationsField) {
    String iterations = iterationsField.getText();
    if (!iterations.isEmpty() && this.description != null) {
      int iterationsInt = Integer.parseInt(iterations);
      game.runSteps(iterationsInt);
      updateFeedback(feedbackTextArea, "Iterations completed successfully.\n");
    } else {
      updateFeedback(feedbackTextArea, "No iterations entered or no fractal data available.\n");
    }
  }

  private void updateFeedback(TextArea feedbackTextArea, String message) {
    feedbackTextArea.appendText(message + "\n");
  }

  private void setControlVisibility(Button... buttons) {
    for (Button button : buttons) {
      button.setVisible(true);
    }
  }

  private void handleFileOperationError(Exception e, TextArea feedbackTextArea, String fileName) {
    FileExceptionValidator.logException(e, "Error handling file: " + fileName);
    updateFeedback(feedbackTextArea, "Error occurred while handling file: " + fileName);
  }


  public void createEmptyFractalComboAction(ComboBox<String> createEmptyFractalCombo, HBox nameNumField, TextField numTransformationsField) {
    String selectedType = createEmptyFractalCombo.getValue();
    if ("Affine".equals(selectedType)) {
      numTransformationsField.setVisible(true);
      if (!nameNumField.getChildren().contains(numTransformationsField)) {
        nameNumField.getChildren().add(numTransformationsField);
      }
    } else {
      numTransformationsField.setVisible(false);
      nameNumField.getChildren().remove(numTransformationsField);
    }
  }

  public void resetColorOfCanvas(ImageView imageView) {
    if (this.canvas != null) {
      ChaosGameCanvas.colorCounter = 0;
      imageView.setImage(canvas.generateFractalImage());
    }
  }

}



