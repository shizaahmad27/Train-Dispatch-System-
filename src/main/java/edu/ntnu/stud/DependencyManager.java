package edu.ntnu.stud;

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
import javafx.scene.control.ComboBox;

import java.util.ArrayList;

public class DependencyManager {

  public MediatorController createMediatorController() {
    return new MediatorController("src/main/resources/textFiles/");
  }

  public ChaosGameFileHandler createChaosGameFileHandler() {
    return new ChaosGameFileHandler();
  }

  public FileOperations createFileOperations(ChaosGameFileHandler chaosGameFileHandler) {
    return new FileOperations(chaosGameFileHandler);
  }

  public ChaosGameDescription createChaosGameDescription() {
    return new ChaosGameDescription(new Vector2D(-1, -1), new Vector2D(1, 1), new ArrayList<>());
  }

  public ParameterChangeHandler createParameterChangeHandler(ChaosGameDescription chaosGameDescription, FileOperations fileOperations) {
    return new ParameterChangeHandler(chaosGameDescription, fileOperations);
  }

  public ParameterController createParameterController(ParameterElements parameterElements, MediatorController mediatorController, FileOperations fileOperations, ChaosGameFileHandler chaosGameFileHandler) {
    return new ParameterController(parameterElements, mediatorController, fileOperations, chaosGameFileHandler);
  }

  public ChaosGameFractalFactory createChaosGameFractalFactory() {
    return new ChaosGameFractalFactory();
  }

  public UIHandler createUIHandler() {
    return new UIHandler();
  }

  public MandelbrotController createMandelbrotController() {
    return new MandelbrotController();
  }

  public ActionController createActionController(ParameterController parameterController, MediatorController mediatorController, ChaosGameFractalFactory chaosGameFractalFactory, UIHandler uiHandler, MandelbrotController mandelbrotController) {
    return new ActionController(parameterController, mediatorController, chaosGameFractalFactory, uiHandler, mandelbrotController);
  }

  public ChaosGameCanvas createChaosGameCanvas() {
    return new ChaosGameCanvas(ChaosGameDisplay.WIDTH, ChaosGameDisplay.HEIGHT, new Vector2D(-1, -1), new Vector2D(1, 1));
  }

  public PanelCreator createPanelCreator(ChaosGameFractalFactory chaosGameFractalFactory) {
    return new PanelCreator(chaosGameFractalFactory);
  }

  public ChaosGameDisplay createChaosGameDisplay(ActionController actionController, ParameterController parameterController, ChaosGameFileHandler chaosGameFileHandler, ChaosGameDescription chaosGameDescription, ChaosGameCanvas chaosGameCanvas, PanelCreator panelCreator, ComboBox<String> fileComboBox, MediatorController mediatorController) {
    return new ChaosGameDisplay(actionController, parameterController, chaosGameFileHandler, chaosGameDescription, chaosGameCanvas, panelCreator, fileComboBox, mediatorController);
  }

  public KeyboardsControls createKeyboardsControls() {
    return new KeyboardsControls();
  }

  public KeyboardController createKeyboardController(ChaosGameDisplay display, KeyboardsControls keyboardsControls) {
    KeyboardController keyboardController = new KeyboardController(display);
    keyboardsControls.addObserver(keyboardController);
    return keyboardController;
  }
}
