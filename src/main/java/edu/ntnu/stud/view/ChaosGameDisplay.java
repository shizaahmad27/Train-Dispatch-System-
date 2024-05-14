package edu.ntnu.stud.view;

import edu.ntnu.stud.controller.ActionController;

import edu.ntnu.stud.controller.ParameterController;
import edu.ntnu.stud.model.chaosGame.ChaosGame;
import edu.ntnu.stud.model.chaosGame.ChaosGameCanvas;
import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
import edu.ntnu.stud.model.chaosGame.ChaosGameFileHandler;
import edu.ntnu.stud.model.interfaces.ChaosGameObserver;
import edu.ntnu.stud.model.math.Vector2D;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;

import javafx.scene.control.*;

import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.File;
import java.util.ArrayList;

public class ChaosGameDisplay implements ChaosGameObserver {

  public static final int HEIGHT = 1000;
  public static final int WIDTH = 1070;

  private final ActionController actionController;
  private final ParameterController parameterController;
  private final ChaosGame chaosGame;
  private AnchorPane layout;
  private ComboBox<String> displayFractalsCombo;
  private ComboBox<String> fileComboBox;
  private ComboBox<String> createEmptyFractalCombo;
  private Button confirmButton;
  private Button confirmNameButton;
  private Button confirmIterationsButton;
  private Button printAsciiButton;
  private Button clearCanvasButton;
  private Button exitButton;
  private Button changeMatrix;
  private Button changeVector;
  private Button changeConstantC;
  private Button changeMinCoords;
  private Button changeMaxCoords;
  private TextArea feedbackTextArea;
  private TextField iterationsField;
  private TextField emptyFractalName;
  private ImageView imageView;
  private File folder;
  private final PanelCreator panelCreator;
  private final BottomPanel bottomPanel = new BottomPanel();
  private final FeedbackPanel feedbackPanel = new FeedbackPanel();

  // todo: fix this constructor somehow
  public ChaosGameDisplay(ActionController actionController, ParameterController parameterController) {
    this.actionController = actionController;
    this.parameterController = parameterController;
    ChaosGameFileHandler chaosGameFileHandler = new ChaosGameFileHandler();
    this.actionController.setChaosGameFileHandler(chaosGameFileHandler);
    ChaosGameDescription description =
            new ChaosGameDescription(new Vector2D(-1, -1), new Vector2D(1, 1), new ArrayList<>());
    this.chaosGame =
            new ChaosGame(
                    description,
                    new ChaosGameCanvas(WIDTH, HEIGHT, new Vector2D(-1, -1), new Vector2D(1, 1)));
    this.chaosGame.addObserver(this);
    this.panelCreator = new PanelCreator(actionController, parameterController);
    createDisplayLayout();
  }

  private HBox getTitleHBox() {
    return PanelCreator.getTitleHBox();
  }

  private void createDisplayLayout() {
    layout = new AnchorPane();
    layout.setStyle("-fx-background-color: #2E2F2C;");

    HBox titleHBox = getTitleHBox();
    HBox contentHBox = createContentHBox();

    layout.getChildren().addAll(titleHBox, contentHBox);
    AnchorPane.setTopAnchor(contentHBox, 100.0);
    AnchorPane.setBottomAnchor(contentHBox, 0.0);
    AnchorPane.setLeftAnchor(contentHBox, 0.0);
    AnchorPane.setRightAnchor(contentHBox, 0.0);
    panelCreator.createEmptyFractalBox(); // Initialize confirmNameButton

    setOnActions();
  }

  private HBox createContentHBox() {
    return panelCreator.createContentHBox();
  }

  private void setOnActions() {
    setFileActions();
    setIterationActions();
    setAsciiActions();
    setClearExitActions();
    setFractalActions();
    setParameterActions();
  }
  private void setFileActions() {
    panelCreator.getConfirmNameButton().setOnAction(e -> chaosGame.notifyObservers("CREATE_FILE"));
    panelCreator.getConfirmButton().setOnAction(e -> chaosGame.notifyObservers("READ_FILE"));
  }

  private void setIterationActions() {
    panelCreator.getConfirmIterationsButton().setOnAction(e -> chaosGame.notifyObservers("READ_ITERATIONS"));
  }

  private void setAsciiActions() {
    panelCreator.getPrintAsciiButton().setOnAction(e -> chaosGame.notifyObservers("PRINT_ASCII"));
  }

  private void setClearExitActions() {
    bottomPanel.getClearCanvasButton().setOnAction(e -> chaosGame.notifyObservers("CLEAR_CANVAS"));
    bottomPanel.getExitButton().setOnAction(e -> chaosGame.notifyObservers("EXIT"));
  }

  private void setFractalActions() {
    panelCreator.getDisplayFractalsCombo().setOnAction(e -> chaosGame.notifyObservers("DISPLAY_FRACTALS"));
  }

  private void setParameterActions() {
    panelCreator.getChangeMatrix().setOnAction(e -> chaosGame.notifyObservers("CHANGE_MATRIX"));
    panelCreator.getChangeVector().setOnAction(e -> chaosGame.notifyObservers("CHANGE_VECTOR"));
    panelCreator.getChangeConstantC().setOnAction(e -> chaosGame.notifyObservers("CHANGE_CONSTANT_C"));
    panelCreator.getChangeMinCoords().setOnAction(e -> chaosGame.notifyObservers("CHANGE_MIN_COORDS"));
    panelCreator.getChangeMaxCoords().setOnAction(e -> chaosGame.notifyObservers("CHANGE_MAX_COORDS"));
  }

  @Override
  public void update(String action) {
    switch (action) {
      case "CREATE_FILE":
        actionController.confirmNameButton(
                panelCreator.getFileComboBox(), panelCreator.getFeedbackTextArea(),
                panelCreator.getCreateEmptyFractalCombo(), panelCreator.getEmptyFractalName());
        break;
      case "READ_FILE":
        actionController.confirmButton(
                panelCreator.getFileComboBox(), panelCreator.getFolder(), panelCreator.getFeedbackTextArea(),
                panelCreator.getChangeMatrix(), panelCreator.getChangeVector(), panelCreator.getChangeMaxCoords(),
                panelCreator.getChangeMinCoords(), panelCreator.getChangeConstantC());
        break;
      case "READ_ITERATIONS":
        actionController.confirmIterationsButton(panelCreator.getFeedbackTextArea(), panelCreator.getIterationsField());
        break;
      case "PRINT_ASCII":
        actionController.printAsciiButton(panelCreator.getFeedbackTextArea(), panelCreator.getImageView());
        break;
      case "CLEAR_CANVAS":
        panelCreator.getImageView().setImage(null);
        panelCreator.getFeedbackTextArea().appendText("Canvas cleared. \n");
        break;
      case "EXIT":
        Stage stage = (Stage) layout.getScene().getWindow();
        stage.close();
        break;
      case "DISPLAY_FRACTALS":
        actionController.displayFractalsCombo(panelCreator.getFeedbackTextArea(),
                panelCreator.getImageView(), panelCreator.getDisplayFractalsCombo());
        break;
      case "CHANGE_MATRIX":
        parameterController.changeMatrix(panelCreator.getFeedbackTextArea());
        break;
      case "CHANGE_VECTOR":
        parameterController.changeVector(panelCreator.getFeedbackTextArea());
        break;
      case "CHANGE_CONSTANT_C":
        parameterController.changeConstantC(panelCreator.getFeedbackTextArea());
        break;
      case "CHANGE_MIN_COORDS":
        parameterController.changeMinCoords(panelCreator.getFeedbackTextArea());
        break;
      case "CHANGE_MAX_COORDS":
        parameterController.changeMaxCoords(panelCreator.getFeedbackTextArea());
        break;
      default:
        break;
    }
  }
  public AnchorPane getLayout() {
    return layout;
  }
  }

