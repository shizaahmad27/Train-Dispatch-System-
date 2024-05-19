package edu.ntnu.stud.view;

import edu.ntnu.stud.DependencyManager;
import edu.ntnu.stud.controller.KeyboardController;
import edu.ntnu.stud.controller.MediatorController;
import edu.ntnu.stud.controller.fractalActionController.ActionController;
import edu.ntnu.stud.controller.fractalActionController.MandelbrotController;
import edu.ntnu.stud.controller.fractalActionController.UIHandler;
import edu.ntnu.stud.controller.parameterActionController.FileOperations;
import edu.ntnu.stud.controller.parameterActionController.ParameterChangeHandler;
import edu.ntnu.stud.controller.parameterActionController.ParameterController;
import edu.ntnu.stud.model.chaosGame.ChaosGameCanvas;
import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
import edu.ntnu.stud.model.chaosGame.ChaosGameFileHandler;
import edu.ntnu.stud.model.chaosGame.ChaosGameFractalFactory;
import edu.ntnu.stud.model.controls.KeyboardsControls;
import edu.ntnu.stud.model.math.Vector2D;
import edu.ntnu.stud.view.display.ChaosGameDisplay;
import edu.ntnu.stud.view.panels.ParameterElements;
import edu.ntnu.stud.view.panels.PanelCreator;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

import java.util.ArrayList;

public class AppInitializer {

  private final TextArea feedbackTextArea;
  private final ParameterElements parameterElements;
  private final ChaosGameDisplay display;
  private final KeyboardsControls keyboardsControls;
  private final KeyboardController keyboardController;

  public AppInitializer() {
    feedbackTextArea = new TextArea();
    parameterElements = new ParameterElements(feedbackTextArea);

    DependencyManager dependencyManager = new DependencyManager();

    MediatorController mediatorController = dependencyManager.createMediatorController();
    ChaosGameFileHandler chaosGameFileHandler = dependencyManager.createChaosGameFileHandler();
    FileOperations fileOperations = dependencyManager.createFileOperations(chaosGameFileHandler, mediatorController);
    ChaosGameDescription chaosGameDescription = dependencyManager.createChaosGameDescription();
    ParameterChangeHandler parameterChangeHandler = dependencyManager.createParameterChangeHandler(chaosGameDescription, fileOperations);
    ParameterController parameterController = dependencyManager.createParameterController(parameterElements, mediatorController, fileOperations, chaosGameFileHandler);
    ChaosGameFractalFactory chaosGameFractalFactory = dependencyManager.createChaosGameFractalFactory();
    UIHandler uiHandler = dependencyManager.createUIHandler();
    MandelbrotController mandelbrotController = dependencyManager.createMandelbrotController();
    ActionController actionController = dependencyManager.createActionController(parameterController, mediatorController, chaosGameFractalFactory, uiHandler, mandelbrotController);
    ChaosGameCanvas chaosGameCanvas = dependencyManager.createChaosGameCanvas();
    PanelCreator panelCreator = dependencyManager.createPanelCreator(chaosGameFractalFactory);

    display = dependencyManager.createChaosGameDisplay(actionController, parameterController, chaosGameFileHandler, chaosGameDescription, chaosGameCanvas, panelCreator);

    keyboardsControls = dependencyManager.createKeyboardsControls();
    keyboardController = dependencyManager.createKeyboardController(display, keyboardsControls);
  }

  public void initialize(Stage primaryStage) {
    Scene scene = new Scene(display.getLayout());
    scene.getStylesheets().add(getClass().getResource("/stylesheets/displayStyles.css").toExternalForm());
    scene.addEventHandler(KeyEvent.KEY_PRESSED, keyboardsControls);
    scene.addEventHandler(KeyEvent.KEY_RELEASED, keyboardsControls);

    primaryStage.setTitle("Chaos Game");
    primaryStage.setScene(scene);
    primaryStage.setFullScreen(true);
    primaryStage.show();
  }
}
