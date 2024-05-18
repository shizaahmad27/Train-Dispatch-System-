package edu.ntnu.stud.view;

import edu.ntnu.stud.controller.ActionController;
import edu.ntnu.stud.controller.KeyboardController;
import edu.ntnu.stud.controller.MediatorController;
import edu.ntnu.stud.controller.ParameterController;
import edu.ntnu.stud.model.chaosGame.ChaosGameCanvas;
import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
import edu.ntnu.stud.model.chaosGame.ChaosGameFileHandler;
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

  public void initialize(Stage primaryStage) {
    TextArea feedbackTextArea = new TextArea();
    ParameterElements parameterElements = new ParameterElements(feedbackTextArea);
    ChaosGameDisplay display = getDisplay(parameterElements);

    KeyboardsControls keyboardsControls = new KeyboardsControls();
    KeyboardController keyboardController = new KeyboardController(display);
    keyboardsControls.addObserver(keyboardController);

    Scene scene = new Scene(display.getLayout());

    scene.addEventHandler(KeyEvent.KEY_PRESSED, keyboardsControls);
    scene.addEventHandler(KeyEvent.KEY_RELEASED, keyboardsControls);

    primaryStage.setTitle("Chaos Game");
    primaryStage.setScene(scene);
    primaryStage.setFullScreen(true);
    primaryStage.show();
  }

  private static ChaosGameDisplay getDisplay(ParameterElements parameterElements) {
    MediatorController mediatorController  = new MediatorController();
    ParameterController parameterController = new ParameterController(parameterElements, mediatorController);
    ActionController actionController = new ActionController(parameterController, mediatorController);
    ChaosGameFileHandler chaosGameFileHandler = new ChaosGameFileHandler();
    ChaosGameDescription chaosGameDescription = new ChaosGameDescription(
            new Vector2D(-1, -1), new Vector2D(1, 1), new ArrayList<>());
    ChaosGameCanvas chaosGameCanvas = new ChaosGameCanvas(
            ChaosGameDisplay.WIDTH, ChaosGameDisplay.HEIGHT, new Vector2D(-1, -1), new Vector2D(1, 1));
    PanelCreator panelCreator = new PanelCreator(actionController);

    return new ChaosGameDisplay(
            actionController,
            parameterController,
            chaosGameFileHandler,
            chaosGameDescription,
            chaosGameCanvas,
            panelCreator);
  }
}
