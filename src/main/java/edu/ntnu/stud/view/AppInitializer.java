package edu.ntnu.stud.view;

import edu.ntnu.stud.controller.ActionController;
import edu.ntnu.stud.controller.KeyboardController;
import edu.ntnu.stud.controller.ParameterController;
import edu.ntnu.stud.model.controls.KeyboardsControls;
import edu.ntnu.stud.model.chaosGame.ChaosGameCanvas;
import edu.ntnu.stud.model.math.Vector2D;
import edu.ntnu.stud.view.display.ChaosGameDisplay;
import edu.ntnu.stud.view.panels.ParameterElements;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class AppInitializer {

  public void initialize(Stage primaryStage) {
    TextArea feedbackTextArea = new TextArea();
    ParameterElements parameterElements = new ParameterElements(feedbackTextArea);
    ParameterController parameterController = new ParameterController(parameterElements);
    ActionController actionController = new ActionController(parameterController);
    ChaosGameDisplay display = new ChaosGameDisplay(actionController, parameterController);
    Vector2D minCoords = new Vector2D(-1, -1);
    Vector2D maxCoords = new Vector2D(1, 1);
    ChaosGameCanvas canvas = new ChaosGameCanvas(800, 600, minCoords, maxCoords);

    ImageView imageView = new ImageView();

    KeyboardsControls keyboardsControls = new KeyboardsControls();
    KeyboardController keyboardController = new KeyboardController(canvas, imageView);
    keyboardsControls.addObserver(keyboardController);

    Scene scene = new Scene(display.getLayout(), 1200, 800);

    // Add key listener to the scene
    scene.addEventHandler(KeyEvent.KEY_PRESSED, keyboardsControls);
    scene.addEventHandler(KeyEvent.KEY_RELEASED, keyboardsControls);

    primaryStage.setTitle("Chaos Game");
    primaryStage.setScene(scene);
    primaryStage.setFullScreen(true);
    primaryStage.show();
  }
}
