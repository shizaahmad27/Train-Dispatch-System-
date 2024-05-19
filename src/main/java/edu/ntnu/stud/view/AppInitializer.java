package edu.ntnu.stud.view;

import edu.ntnu.stud.controller.*;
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
    MediatorController mediatorController  = new MediatorController();
    ChaosGameFileHandler chaosGameFileHandler = new ChaosGameFileHandler();
    FileOperations fileOperations = new FileOperations(chaosGameFileHandler, mediatorController);
    ChaosGameDescription chaosGameDescription = new ChaosGameDescription(
            new Vector2D(-1, -1), new Vector2D(1, 1), new ArrayList<>());
    ParameterChangeHandler parameterChangeHandler = new ParameterChangeHandler(chaosGameDescription);
    ParameterController parameterController = new ParameterController(parameterElements, mediatorController, fileOperations, parameterChangeHandler);
    ChaosGameFractalFactory chaosGameFractalFactory = new ChaosGameFractalFactory();
    UIHandler uiHandler = new UIHandler();
    MandelbrotController mandelbrotController = new MandelbrotController();
    ActionController actionController = new ActionController(parameterController, mediatorController,chaosGameFractalFactory, uiHandler, mandelbrotController);
    ChaosGameCanvas chaosGameCanvas = new ChaosGameCanvas(
            ChaosGameDisplay.WIDTH, ChaosGameDisplay.HEIGHT, new Vector2D(-1, -1), new Vector2D(1, 1));
    PanelCreator panelCreator = new PanelCreator(chaosGameFractalFactory);

    display = getDisplay(parameterElements, mediatorController, parameterController, actionController, chaosGameFileHandler, chaosGameDescription, chaosGameCanvas, panelCreator);

    keyboardsControls = new KeyboardsControls();
    keyboardController = new KeyboardController(display);
    keyboardsControls.addObserver(keyboardController);
  }

  public void initialize(Stage primaryStage) {
    Scene scene = new Scene(display.getLayout());

    scene.addEventHandler(KeyEvent.KEY_PRESSED, keyboardsControls);
    scene.addEventHandler(KeyEvent.KEY_RELEASED, keyboardsControls);

    primaryStage.setTitle("Chaos Game");
    primaryStage.setScene(scene);
    primaryStage.setFullScreen(true);
    primaryStage.show();
  }

  private static ChaosGameDisplay getDisplay(ParameterElements parameterElements, MediatorController mediatorController, ParameterController parameterController, ActionController actionController, ChaosGameFileHandler chaosGameFileHandler, ChaosGameDescription chaosGameDescription, ChaosGameCanvas chaosGameCanvas, PanelCreator panelCreator) {
    return new ChaosGameDisplay(
            actionController,
            parameterController,
            chaosGameFileHandler,
            chaosGameDescription,
            chaosGameCanvas,
            panelCreator);
  }
}