package edu.ntnu.stud.view;

import edu.ntnu.stud.controller.UiActionController;

import edu.ntnu.stud.controller.UiParameterController;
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

  private final UiActionController actionController;
  private final UiParameterController parameterController;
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

  // todo: fix this constructor somehow
  public ChaosGameDisplay(UiActionController actionController, UiParameterController parameterController) {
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
    createDisplayLayout();
  }

  private static HBox getTitleHBox() {
    HBox titleHBox = new HBox();
    titleHBox.setAlignment(Pos.CENTER);
    titleHBox.setPrefHeight(120);
    AnchorPane.setLeftAnchor(titleHBox, 0.0);
    AnchorPane.setRightAnchor(titleHBox, 0.0);

    Text titleText = new Text("CHAOS GAME");
    titleText.setFill(Color.WHITE);
    titleText.setFont(new Font(70));

    titleHBox
        .widthProperty()
        .addListener(
            (observable, oldValue, newValue) -> {
              double width = newValue.doubleValue();
              // Adjust the font size based on the width of the HBox
              // The value '75' is the initial font size, and '1200' is the initial width
              double fontSize = 70 * (width / 1200);
              titleText.setFont(
                  new Font(
                      fontSize > 10 ? fontSize : 10)); // Prevent font size from becoming too small
            });

    titleHBox.getChildren().add(titleText);
    return titleHBox;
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
    HBox contentHBox = new HBox(10);
    contentHBox.setPadding(new Insets(40, 30, 40, 30));

    Pane imagePane = createImagePane();
    VBox panelItemsBox = createPanelItemsBox();

    contentHBox.getChildren().addAll(imagePane, panelItemsBox);
    HBox.setHgrow(imagePane, Priority.ALWAYS);

    return contentHBox;
  }

  private Pane createImagePane() {
    Pane imagePane = new Pane();
    imagePane.setStyle("-fx-background-color: grey;");
    imageView = new ImageView();
    imageView.fitWidthProperty().bind(imagePane.widthProperty());
    imageView.fitHeightProperty().bind(imagePane.heightProperty());
    imageView.setPreserveRatio(true);
    imagePane.getChildren().add(imageView);

    return imagePane;
  }

  private VBox createPanelItemsBox() {
    VBox panelItemsBox = new VBox(35);
    panelItemsBox.setAlignment(Pos.TOP_CENTER);
    panelItemsBox.setPrefSize(600, 670);

    HBox controlHBox = createControlHBox();
    TextArea feedbackTextArea = createFeedbackTextArea();
    HBox bottomHBox = createBottomHBox();

    panelItemsBox.getChildren().addAll(controlHBox, feedbackTextArea, bottomHBox);

    return panelItemsBox;
  }

  private HBox createControlHBox() {
    HBox controlHBox = new HBox(20);
    controlHBox.setPrefSize(440, 470);

    VBox controlVBox1 = createControlVBox1();
    VBox controlVBox2 = createControlVBox2();

    controlHBox.getChildren().addAll(controlVBox1, controlVBox2);
    return controlHBox;
  }

  private VBox createControlVBox1() {
    VBox controlVBox1 = new VBox(20);
    controlVBox1.setAlignment(Pos.TOP_CENTER);
    controlVBox1.setPrefSize(300, 470);

    Separator divider1 = createDivider();
    Separator divider2 = createDivider();

    Text text = new Text("Create empty fractal file:");
    text.setFill(Color.WHITE);
    text.setFont(new Font(15));

    VBox generateFractalBox = createGenerateFractalBox();
    VBox createEmptyFractalBox = createEmptyFractalBox();
    VBox predifinedBox = createPredifinedBox();

    controlVBox1
        .getChildren()
        .addAll(predifinedBox, generateFractalBox, divider1, text, divider2, createEmptyFractalBox);

    return controlVBox1;
  }

  private VBox createControlVBox2() {
    VBox controlVBox2 = new VBox(20);
    controlVBox2.setAlignment(Pos.TOP_CENTER);
    controlVBox2.setPrefSize(300, 470);

    Separator divider5 = createDivider();
    Separator divider6 = createDivider();

    Text changeText = new Text("Change fractal parameters (read file first): ");
    changeText.setFill(Color.WHITE);
    changeText.setFont(new Font(15));

    changeMatrix = createButton("Change matrix A values");
    changeVector = createButton("Change vector B values");
    changeConstantC = createButton("Change constant C value");
    changeMinCoords = createButton("Change min coordinates");
    changeMaxCoords = createButton("Change max coordinates");

    changeMatrix.setVisible(false);
    changeVector.setVisible(false);
    changeConstantC.setVisible(false);
    changeMinCoords.setVisible(false);
    changeMaxCoords.setVisible(false);

    controlVBox2
        .getChildren()
        .addAll(
            divider5,
            changeText,
            divider6,
            changeMatrix,
            changeVector,
            changeConstantC,
            changeMinCoords,
            changeMaxCoords);

    return controlVBox2;
  }

  private VBox createPredifinedBox() {
    displayFractalsCombo = new ComboBox<>();
    displayFractalsCombo.setPrefSize(245, 25);
    displayFractalsCombo.setPromptText("Display predefined fractals");

    displayFractalsCombo.getItems().addAll("SIERPINSKI", "BARNSLEY", "JULIA");

    fileComboBox = new ComboBox<>();
    fileComboBox.setPromptText("Select a file");
    fileComboBox.setPrefWidth(110);
    folder = actionController.getFiles(fileComboBox);

    confirmButton = new Button("Confirm text file");
    confirmButton.setStyle(
        "-fx-text-fill: white; -fx-background-color: rgba(20,56,22,0.9); -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.6), 10, 0, 0, 0);");
    confirmButton.setPrefWidth(120);

    HBox displayFractalBox = new HBox(20);
    displayFractalBox.setAlignment(Pos.CENTER);
    displayFractalBox.getChildren().addAll(fileComboBox, confirmButton);

    VBox predifinedBox = new VBox(20);
    predifinedBox.setAlignment(Pos.CENTER);
    predifinedBox.setPadding(new Insets(0, 0, 20, 0)); // Add top paddin
    predifinedBox.getChildren().addAll(displayFractalsCombo, displayFractalBox);

    return predifinedBox;
  }

  private VBox createGenerateFractalBox() {
    Separator divider4 = createDivider();
    Separator divider1 = createDivider();

    Text generateText = new Text("Generate fractal from read file: ");
    generateText.setFill(Color.WHITE);
    generateText.setFont(new Font(15));

    iterationsField = new TextField();
    iterationsField.setPromptText("Enter number of iterations");
    iterationsField.setPrefWidth(110);

    confirmIterationsButton = new Button("Confirm Iterations");
    confirmIterationsButton.setStyle(
        "-fx-background-color: rgba(20,56,22,0.9); -fx-text-fill: white; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.6), 10, 0, 0, 0);");
    confirmIterationsButton.setPrefWidth(120);

    printAsciiButton = new Button("Print ASCII fractal");
    printAsciiButton.setPrefWidth(210);

    HBox iterationButtonBox = new HBox(20);
    iterationButtonBox.setAlignment(Pos.CENTER);
    iterationButtonBox.getChildren().addAll(iterationsField, confirmIterationsButton);

    VBox generateFractalBox = new VBox(20);
    generateFractalBox.setAlignment(Pos.CENTER);
    generateFractalBox.setPadding(new Insets(0, 0, 20, 0)); // Add top padding
    generateFractalBox
        .getChildren()
        .addAll(divider4, generateText, divider1, iterationButtonBox, printAsciiButton);

    return generateFractalBox;
  }

  private VBox createEmptyFractalBox() {
    Text createText = new Text("Create empty fractal file: ");
    createText.setFill(Color.WHITE);
    createText.setFont(new Font(15));

    createEmptyFractalCombo = new ComboBox<>();
    createEmptyFractalCombo.setPrefSize(210, 25);
    createEmptyFractalCombo.setPromptText("Create empty fractal");
    createEmptyFractalCombo.getItems().addAll("Julia", "Affine");

    emptyFractalName = new TextField();
    emptyFractalName.setMaxWidth(210);
    emptyFractalName.setPromptText("Enter the name of the empty fractal file");

    confirmNameButton = new Button("Confirm new fractal file");
    confirmNameButton.setStyle(
        "-fx-background-color: rgba(20,56,22,0.9); -fx-text-fill: white; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.6), 10, 0, 0, 0);");
    confirmNameButton.setPrefWidth(220);

    VBox createEmptyFractalBox = new VBox(20);
    createEmptyFractalBox.setAlignment(Pos.CENTER);
    createEmptyFractalBox
        .getChildren()
        .addAll(createEmptyFractalCombo, emptyFractalName, confirmNameButton);

    return createEmptyFractalBox;
  }

  private TextArea createFeedbackTextArea() {
    feedbackTextArea = new TextArea();
    feedbackTextArea.setPrefSize(200, 150);
    feedbackTextArea.setEditable(false);
    feedbackTextArea.setStyle("-fx-background-color: #f0f0f0;");
    feedbackTextArea.setPadding(new Insets(10, 10, 10, 10));
    feedbackTextArea.setWrapText(true);

    return feedbackTextArea;
  }

  private HBox createBottomHBox() {
    clearCanvasButton = createButton("Clear canvas");
    exitButton = createButton("Exit application");
    exitButton.setStyle(
        "-fx-background-color: rgba(56, 20, 20, 0.9); -fx-text-fill: white; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.6), 10, 0, 0, 0);");
    exitButton.setPrefWidth(220);

    HBox bottomHBox = new HBox(160);
    bottomHBox.getChildren().addAll(clearCanvasButton, exitButton);

    return bottomHBox;
  }

  private Separator createDivider() {
    Separator separator = new Separator();
    separator.setOrientation(Orientation.HORIZONTAL);
    separator.setStyle("-fx-background-color: white;");
    return separator;
  }

  private Button createButton(String text) {
    Button button = new Button(text);
    button.setPrefWidth(220);
    return button;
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
    confirmNameButton.setOnAction(e -> chaosGame.notifyObservers("CREATE_FILE"));

    confirmButton.setOnAction(e -> chaosGame.notifyObservers("READ_FILE"));
  }

  private void setIterationActions() {
    confirmIterationsButton.setOnAction(
        e -> chaosGame.notifyObservers("READ_ITERATIONS"));
  }

  private void setAsciiActions() {
    printAsciiButton.setOnAction(
        e -> chaosGame.notifyObservers("PRINT_ASCII"));
  }

  private void setClearExitActions() {
    clearCanvasButton.setOnAction(
        e -> chaosGame.notifyObservers("CLEAR_CANVAS"));

    exitButton.setOnAction(
        e -> chaosGame.notifyObservers("EXIT"));
  }

  private void setFractalActions() {
    displayFractalsCombo.setOnAction(
        e -> chaosGame.notifyObservers("DISPLAY_FRACTALS"));
  }

  private void setParameterActions() {
    changeMatrix.setOnAction(
        e -> chaosGame.notifyObservers("CHANGE_MATRIX"));

    changeVector.setOnAction(
        e -> chaosGame.notifyObservers("CHANGE_VECTOR"));

    changeConstantC.setOnAction(
        e -> chaosGame.notifyObservers("CHANGE_CONSTANT_C"));

    changeMinCoords.setOnAction(
        e -> chaosGame.notifyObservers("CHANGE_MIN_COORDS"));

    changeMaxCoords.setOnAction(
        e -> chaosGame.notifyObservers("CHANGE_MAX_COORDS"));
  }

  @Override
  public void update(String action) {
    switch (action) {
      case "CREATE_FILE":
        actionController.confirmNameButton(
            fileComboBox, feedbackTextArea, createEmptyFractalCombo, emptyFractalName);
        break;
      case "READ_FILE":
        actionController.confirmButton(
            fileComboBox,
            folder,
            feedbackTextArea,
            changeMatrix,
            changeVector,
            changeMaxCoords,
            changeMinCoords,
            changeConstantC);
        break;
      case "READ_ITERATIONS":
        actionController.confirmIterationsButton(feedbackTextArea, iterationsField);
        break;
      case "PRINT_ASCII":
        actionController.printAsciiButton(feedbackTextArea, imageView);
        break;
      case "CLEAR_CANVAS":
        imageView.setImage(null);
        feedbackTextArea.appendText("Canvas cleared. \n");
      case "EXIT":
        Stage stage = (Stage) layout.getScene().getWindow();
        stage.close();
        break;
      case "DISPLAY_FRACTALS":
        actionController.displayFractalsCombo(feedbackTextArea, imageView, displayFractalsCombo);
        break;
      case "CHANGE_MATRIX":
        parameterController.changeMatrix(feedbackTextArea);
        break;
      case "CHANGE_VECTOR":
        parameterController.changeVector(feedbackTextArea);
        break;
      case "CHANGE_CONSTANT_C":
        parameterController.changeConstantC(feedbackTextArea);
        break;
      case "CHANGE_MIN_COORDS":
        parameterController.changeMinCoords(feedbackTextArea);
        break;
      case "CHANGE_MAX_COORDS":
        parameterController.changeMaxCoords(feedbackTextArea);
        break;
      default:
        break;
    }
  }

  public AnchorPane getLayout() {
    return layout;
  }
}
