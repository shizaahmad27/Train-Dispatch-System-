 package edu.ntnu.stud.view.display;

 import edu.ntnu.stud.controller.MediatorController;
 import edu.ntnu.stud.controller.fractalActionController.ActionController;

 import edu.ntnu.stud.controller.fractalActionController.MandelbrotController;
 import edu.ntnu.stud.controller.parameterActionController.ParameterController;
 import edu.ntnu.stud.model.chaosGame.ChaosGame;
 import edu.ntnu.stud.model.chaosGame.ChaosGameCanvas;
 import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
 import edu.ntnu.stud.model.chaosGame.ChaosGameFileHandler;
 import edu.ntnu.stud.model.interfaces.ChaosGameObserver;
 import edu.ntnu.stud.view.panels.BottomPanel;
 import edu.ntnu.stud.view.panels.PanelCreator;
 import javafx.scene.control.ComboBox;
 import javafx.scene.layout.*;
 import javafx.stage.Stage;

 public class ChaosGameDisplay implements ChaosGameObserver {


  public static final int HEIGHT = 1000;
  public static final int WIDTH = 1000;

  private final ActionController actionController;
  private final ParameterController parameterController;
  private final ChaosGame chaosGame;
  private AnchorPane layout;
  private final PanelCreator panelCreator;
  private final BottomPanel bottomPanel = new BottomPanel();
  private final MediatorController mediatorController;
  private ComboBox<String> fileComboBox;

  public ChaosGameDisplay(
          ActionController actionController,
          ParameterController parameterController,
          ChaosGameFileHandler chaosGameFileHandler,
          ChaosGameDescription chaosGameDescription,
          ChaosGameCanvas chaosGameCanvas,
          PanelCreator panelCreator, ComboBox<String> fileComboBox, MediatorController mediatorController) {
    this.actionController = actionController;
    this.parameterController = parameterController;
    this.chaosGame = new ChaosGame(chaosGameDescription, chaosGameCanvas);
    this.panelCreator = panelCreator;
    this.fileComboBox = fileComboBox;
    this.mediatorController = mediatorController;

    initialize(chaosGameFileHandler);
  }

  private void initialize(ChaosGameFileHandler chaosGameFileHandler) {
    this.actionController.setChaosGameFileHandler(chaosGameFileHandler);
    this.chaosGame.addObserver(this);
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
    panelCreator.getConfirmNameEmptyFractalFile().setOnAction(e -> chaosGame.notifyObservers("CREATE_FILE"));
    panelCreator.getConfirmButton().setOnAction(e -> chaosGame.notifyObservers("READ_FILE"));
  }

  private void setIterationActions() {
    panelCreator.getConfirmIterationsButton().setOnAction(e ->
 chaosGame.notifyObservers("READ_ITERATIONS"));
  }

  private void setAsciiActions() {
    panelCreator.getPrintAsciiButton().setOnAction(e -> chaosGame.notifyObservers("PRINT_ASCII"));
  }

  private void setClearExitActions() {
    bottomPanel.getClearCanvasButton().setOnAction(e ->
 chaosGame.notifyObservers("CLEAR_CANVAS"));
    bottomPanel.getExitButton().setOnAction(e -> chaosGame.notifyObservers("EXIT"));
  }

  private void setFractalActions() {
    panelCreator.getDisplayFractalsCombo().setOnAction(e ->
 chaosGame.notifyObservers("DISPLAY_FRACTALS"));
  }

  private void setParameterActions() {
    panelCreator.getChangeMatrix().setOnAction(e -> chaosGame.notifyObservers("CHANGE_MATRIX"));
    panelCreator.getChangeVector().setOnAction(e -> chaosGame.notifyObservers("CHANGE_VECTOR"));
    panelCreator.getChangeConstantC().setOnAction(e ->
 chaosGame.notifyObservers("CHANGE_CONSTANT_C"));
    panelCreator.getChangeMinCoords().setOnAction(e ->
 chaosGame.notifyObservers("CHANGE_MIN_COORDS"));
    panelCreator.getChangeMaxCoords().setOnAction(e ->
 chaosGame.notifyObservers("CHANGE_MAX_COORDS"));
  }

  public void xPressed() {
    chaosGame.notifyObservers("CHANGE_COLOR");
  }

  public void yPressed() {
    chaosGame.notifyObservers("RESET_COLOR");
  }

  public void pPressed() {
    chaosGame.notifyObservers("ADD_ITER");
  }

  public void mPressed() {
    chaosGame.notifyObservers("SUB_ITER");
  }

  @Override
  public void update(String action) {
    switch (action) {
      case "CREATE_FILE":
        actionController.confirmNameButton(
                panelCreator.getFileComboBox(),
                panelCreator.getFeedbackTextArea(),
                panelCreator.getCreateEmptyFractalCombo(),
                panelCreator.getEmptyFractalName(),
                panelCreator.getNumTransformationsField()
        );
        break;
      case "ADD_ITER":
        actionController.increaseMandelbrotIterations();
        actionController.displayFractalsCombo(panelCreator.getFeedbackTextArea(),
                panelCreator.getImageView(), panelCreator.getDisplayFractalsCombo());
        break;
      case "SUB_ITER":
        actionController.decreaseMandelbrotIterations();
        actionController.displayFractalsCombo(panelCreator.getFeedbackTextArea(),
                panelCreator.getImageView(), panelCreator.getDisplayFractalsCombo());
        break;
      case "READ_FILE":
        actionController.confirmButton(
                panelCreator.getFileComboBox(), panelCreator.getFolder(),
 panelCreator.getFeedbackTextArea(),
                panelCreator.getChangeMatrix(), panelCreator.getChangeVector(),
 panelCreator.getChangeMaxCoords(),
                panelCreator.getChangeMinCoords(), panelCreator.getChangeConstantC());
        break;
      case "READ_ITERATIONS":
        actionController.confirmIterationsButton(panelCreator.getFeedbackTextArea(),
 panelCreator.getIterationsField());
        break;
      case "PRINT_ASCII":
        actionController.printAsciiButton(panelCreator.getFeedbackTextArea(),
 panelCreator.getImageView());
        break;
      case "CHANGE_COLOR":
        actionController.changeColorOfCanvas(panelCreator.getImageView());
        break;
      case "RESET_COLOR":
        actionController.resetColorOfCanvas(panelCreator.getImageView());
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
        mediatorController.updateFileComboBox(fileComboBox);

        break;
      case "CHANGE_VECTOR":
        parameterController.changeVector(panelCreator.getFeedbackTextArea());
        mediatorController.updateFileComboBox(fileComboBox);

        break;
      case "CHANGE_CONSTANT_C":
        parameterController.changeConstantC(panelCreator.getFeedbackTextArea());
        mediatorController.updateFileComboBox(fileComboBox);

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

