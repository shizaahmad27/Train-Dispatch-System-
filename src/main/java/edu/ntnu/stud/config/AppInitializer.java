package edu.ntnu.stud.config;

import edu.ntnu.stud.utils.DependencyManager;
import edu.ntnu.stud.controller.KeyboardController;
import edu.ntnu.stud.controller.MediatorController;
import edu.ntnu.stud.controller.fractalActionController.ActionController;
import edu.ntnu.stud.controller.fractalActionController.MandelbrotController;
import edu.ntnu.stud.controller.fractalActionController.UIHandler;
import edu.ntnu.stud.controller.parameterActionController.FileOperations;
import edu.ntnu.stud.controller.parameterActionController.ParameterController;
import edu.ntnu.stud.model.chaosGame.ChaosGameCanvas;
import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
import edu.ntnu.stud.model.chaosGame.ChaosGameFileHandler;
import edu.ntnu.stud.model.chaosGame.ChaosGameFractalFactory;
import edu.ntnu.stud.model.controls.KeyboardsControls;
import edu.ntnu.stud.view.display.ChaosGameDisplay;
import edu.ntnu.stud.view.panels.ParameterElements;
import edu.ntnu.stud.view.panels.PanelCreator;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

import java.util.Objects;

/**
 * <p>The {@code AppInitializer} class initializes the program by calling the appropriate classes.
 * This class is responsible for setting up the main components and controllers of the application.
 * </p>
 *
 * Responsibility: Initialize the program.
 *
 * @see Scene
 * @see Stage
 * @see TextArea
 * @see KeyEvent
 * @see DependencyManager
 * @author Shiza Ahmad
 * @version v1.0.0
 * @since v0.1.0
 */

public class AppInitializer {

  private final ChaosGameDisplay display;
  private final KeyboardsControls keyboardsControls;

    /**
     * <p>Constructor for the {@code AppInitializer} class.
     * Initializes the main components and controllers of the application.
     * Utilizes the {@code DependencyManager} class to create the necessary objects.
     * </p>
     */

  public AppInitializer() {
    TextArea feedbackTextArea = new TextArea();
    ParameterElements parameterElements = new ParameterElements(feedbackTextArea);

    DependencyManager dependencyManager = new DependencyManager();

    MediatorController mediatorController = dependencyManager.createMediatorController();
    ChaosGameFileHandler chaosGameFileHandler = dependencyManager.createChaosGameFileHandler();
    FileOperations fileOperations = dependencyManager.createFileOperations(chaosGameFileHandler);
    ChaosGameDescription chaosGameDescription = dependencyManager.createChaosGameDescription();
    ParameterController parameterController = dependencyManager.createParameterController(parameterElements, mediatorController, fileOperations, chaosGameFileHandler);
    ChaosGameFractalFactory chaosGameFractalFactory = dependencyManager.createChaosGameFractalFactory();
    UIHandler uiHandler = dependencyManager.createUIHandler();
    MandelbrotController mandelbrotController = dependencyManager.createMandelbrotController();
    ActionController actionController = dependencyManager.createActionController(parameterController, mediatorController, chaosGameFractalFactory, uiHandler, mandelbrotController);
    ChaosGameCanvas chaosGameCanvas = dependencyManager.createChaosGameCanvas();
    PanelCreator panelCreator = dependencyManager.createPanelCreator(chaosGameFractalFactory);

    display = dependencyManager.createChaosGameDisplay(actionController, parameterController, chaosGameFileHandler, chaosGameDescription, chaosGameCanvas, panelCreator, parameterElements.getFileComboBox(), mediatorController);

    keyboardsControls = dependencyManager.createKeyboardsControls();
    KeyboardController keyboardController = dependencyManager.createKeyboardController(display, keyboardsControls);
  }

    /**
     * <p>Initializes the program by setting up the main components and controllers of the application.
     * </p>
     *
     * @param primaryStage The stage that is initialized in the start method.
     */
  public void initialize(Stage primaryStage) {
    Scene scene = new Scene(display.getLayout());
    scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/stylesheets/displayStyles.css")).toExternalForm());
    scene.addEventHandler(KeyEvent.KEY_PRESSED, keyboardsControls);
    scene.addEventHandler(KeyEvent.KEY_RELEASED, keyboardsControls);

    primaryStage.setTitle("Chaos Game");
    primaryStage.setScene(scene);
    primaryStage.setFullScreen(true);
    primaryStage.show();
  }
}
