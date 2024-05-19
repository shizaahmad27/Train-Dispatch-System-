package edu.ntnu.stud.controller.fractalActionController;

import edu.ntnu.stud.controller.MediatorController;
import edu.ntnu.stud.controller.parameterActionController.ParameterController;
import edu.ntnu.stud.model.chaosGame.*;
import edu.ntnu.stud.model.exception.FileOperationException;
import edu.ntnu.stud.model.exception.InvalidFormatException;
import edu.ntnu.stud.model.transformation.MandelbrotSet;
import edu.ntnu.stud.model.validators.FileExceptionValidator;
import edu.ntnu.stud.model.validators.InputValidator;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.File;
import java.io.FileNotFoundException;

public class ActionController {
  public static final int HEIGHT = 1000;
  public static final int WIDTH = 1000;
  private static final String TEXT_FILES_DIR = "src/main/resources/textFiles/";
  private static final int MAX_STEPS = 10000000;

  private final UIHandler uiHandler;
  private final ParameterController parameterController;
  public ChaosGameDescription description;
  private ChaosGameFileHandler chaosGameFileHandler;
  private final ChaosGameFractalFactory fractalFactory;
  public ChaosGameCanvas canvas;
  public ChaosGame game;
  private final MediatorController mediatorController;
  private MandelbrotController mandelbrotController;


  public ActionController(
      ParameterController parameterController,
      MediatorController mediatorController,
      ChaosGameFractalFactory fractalFactory,
      UIHandler uiHandler,
      MandelbrotController mandelbrotController) {
    this.parameterController = parameterController;
    this.mediatorController = mediatorController;
    this.fractalFactory = fractalFactory;
    this.uiHandler = uiHandler;
    this.mandelbrotController = mandelbrotController;
  }

  public void setChaosGameFileHandler(ChaosGameFileHandler chaosGameFileHandler) {
    this.chaosGameFileHandler = chaosGameFileHandler;
  }

  private void initializeCanvasAndGame() {
    this.canvas =
        new ChaosGameCanvas(
            WIDTH, HEIGHT, this.description.getMinCoords(), this.description.getMaxCoords());
    this.game = new ChaosGame(description, canvas);
  }

  public void confirmButton(
      ComboBox<String> fileComboBox,
      File folder,
      TextArea feedbackTextArea,
      Button... controlButtons) {
    try {
      String selectedFileName = fileComboBox.getValue();
      File file = new File(folder.getAbsolutePath(), selectedFileName);
      try {
        this.description = chaosGameFileHandler.validateAndLoadFile(file, feedbackTextArea);
        parameterController.setDescription(this.description, file.getAbsolutePath());
        initializeCanvasAndGame();
        uiHandler.updateUI(feedbackTextArea, controlButtons);
      } catch (FileNotFoundException ex) {
        FileExceptionValidator.handleFileNotFoundException(ex, feedbackTextArea, file);
      }
    } catch (Exception e) {
        feedbackTextArea.appendText("A file must be read first \n");
    }
  }

  public void confirmNameButton(
      ComboBox<String> fileComboBox,
      TextArea feedbackTextArea,
      ComboBox<String> createEmptyFractalCombo,
      TextField emptyFractalName,
      TextField numTransformationsField) {
    String selectedFractalType = createEmptyFractalCombo.getValue();
    String newFileName = emptyFractalName.getText();

    try {
      InputValidator.validateFractalInputs(
          selectedFractalType, newFileName, numTransformationsField);
      ChaosGameDescription description =
          fractalFactory.createDescription(selectedFractalType, numTransformationsField);
      if (description != null) {
        String newFilePath = TEXT_FILES_DIR + newFileName + ".txt";
        chaosGameFileHandler.writeToFile(description, newFilePath);
        feedbackTextArea.appendText(
            "New fractal file created successfully: " + newFileName + ".txt\n");
        mediatorController.updateFileComboBox(fileComboBox);
      }
    } catch (InvalidFormatException e) {
      feedbackTextArea.appendText("Invalid input: " + e.getMessage() + "\n");
    } catch (FileOperationException e) {
      feedbackTextArea.appendText("File operation error: " + e.getMessage() + "\n");
    }
  }



  public void displayFractalsCombo(
      TextArea feedbackTextArea, ImageView imageView, ComboBox<String> displayFractalsCombo) {
    String selectedFractal = displayFractalsCombo.getValue();
    try {
      this.description = ChaosGameDescriptionFactory.createFractal(selectedFractal);
      initializeCanvasAndGame();
      Image fractalImage = generateFractalImage(selectedFractal);
      imageView.setImage(fractalImage);
      feedbackTextArea.appendText("Fractal displayed: " + selectedFractal + "\n");
    } catch (FileNotFoundException e) {
      FileExceptionValidator.handleFileNotFoundException(
          e, feedbackTextArea, new File(selectedFractal));
    }
  }

  public void increaseMandelbrotIterations() {
    mandelbrotController.increaseIterations();
  }

  public void decreaseMandelbrotIterations() {
    mandelbrotController.decreaseIterations();
  }

  public Image generateFractalImage(String selectedFractal) {
    if (selectedFractal.equals("Mandelbrot")) {
      mandelbrotController.setActive(true);
      int mandelbrotIterations = mandelbrotController.getMandelbrotIterations();
      MandelbrotSet mandelbrotSet = new MandelbrotSet(WIDTH, HEIGHT, mandelbrotIterations);
      return mandelbrotSet.generateMandelbrotSet();
    } else {
      mandelbrotController.setActive(false);
      game.runSteps(MAX_STEPS);
      return canvas.generateFractalImage();
    }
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

  public void cycleCanvasColor(ImageView imageView) {
    if (this.canvas != null) {
      ChaosGameCanvas.colorCounter++;
      imageView.setImage(canvas.generateFractalImage());
    }
  }

  public void confirmIterationsButton(TextArea feedbackTextArea, TextField iterationsField) {
    try {
      InputValidator.validateNumberInput(
          iterationsField.getText(),
          "Invalid number of iterations entered. Must be an integer in the range [1, 10000000].");
      runIterations(feedbackTextArea, iterationsField);
    } catch (InvalidFormatException e) {
      feedbackTextArea.appendText(e.getMessage() + "\n");
    }
  }

  private void runIterations(TextArea feedbackTextArea, TextField iterationsField) {
    String iterations = iterationsField.getText();
    if (!iterations.isEmpty() && this.description != null) {
      int iterationsInt = Integer.parseInt(iterations);
      try {
        game.runSteps(iterationsInt);
        feedbackTextArea.appendText("Iterations completed successfully.\n");
      } catch (Exception e) {
        feedbackTextArea.appendText("TransformationsList is empty. Please read txt file again.\n");
      }
    } else {
      feedbackTextArea.appendText(
          "No iterations entered or no fractal data available. Make sure to read file first.\n");
    }
  }

  public void resetColorOfCanvas(ImageView imageView) {
    if (this.canvas != null) {
      ChaosGameCanvas.colorCounter = 0;
      imageView.setImage(canvas.generateFractalImage());
    }
  }
}
