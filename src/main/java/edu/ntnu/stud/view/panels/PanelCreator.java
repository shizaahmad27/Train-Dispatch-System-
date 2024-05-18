package edu.ntnu.stud.view.panels;
import edu.ntnu.stud.controller.fractalActionController.ActionController;
import edu.ntnu.stud.model.chaosGame.ChaosGameFractalFactory;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

import java.io.File;

public class PanelCreator {
  private final ChaosGameFractalFactory fractalFactory;
  private static File folder;
  private static Button changeMatrix;
  private static Button changeVector;
  private static  Button changeConstantC;
  private static Button changeMinCoords;
  private static Button changeMaxCoords;
  private static ComboBox<String> displayFractalsCombo;
  private static ComboBox<String> fileComboBox;
  private static Button confirmButton;
  private static TextField iterationsField;
  private static Button confirmIterationsButton;
  private static Button printAsciiButton;
  private static ComboBox<String> createEmptyFractalCombo;
  private static TextField emptyFractalName;
  private Button confirmNameEmptyFractalFile;
  private TextArea feedbackTextArea;
  private TextField numTransformationsField;

  private ImageView imageView;

  public PanelCreator(ChaosGameFractalFactory fractalFactory) {
    this.fractalFactory = fractalFactory;
  }

  public Button getConfirmNameEmptyFractalFile() {
    return confirmNameEmptyFractalFile;
  }

  public Button getConfirmButton() {
    return confirmButton;
  }
  
  public Button getConfirmIterationsButton() {
        return confirmIterationsButton;
  }
    
  public Button getPrintAsciiButton() {
        return printAsciiButton;
  }
    
  public Button getChangeMatrix() {
            return changeMatrix;
  }
    
  public Button getChangeVector() {
            return changeVector;
  }
  
    
  public Button getChangeConstantC() {
    return changeConstantC;
  }
  
    public Button getChangeMinCoords() {
        return changeMinCoords;
    }

  public  TextField getEmptyFractalName() {
    return emptyFractalName;
  }

  public  ComboBox<String> getCreateEmptyFractalCombo() {
    return createEmptyFractalCombo;
  }

  public  File getFolder() {
    return folder;
  }

  public  Button getChangeMaxCoords() {
    return changeMaxCoords;
  }

  public  ComboBox<String> getDisplayFractalsCombo() {
    return displayFractalsCombo;
  }

  public  ComboBox<String> getFileComboBox() {
    return fileComboBox;
  }

  public TextField getIterationsField() {
    return iterationsField;
  }

  public TextField getNumTransformationsField() {
    return numTransformationsField;
  }

  public ImageView getImageView() {
    return imageView;
  }

  public TextArea getFeedbackTextArea() {
    return feedbackTextArea;
  }

  public static HBox getTitleHBox() {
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

  public HBox createContentHBox() {
    HBox contentHBox = new HBox(10);
    contentHBox.setPadding(new Insets(40, 30, 40, 30));

    Pane imagePane = createImagePane();
    VBox panelItemsBox = createPanelItemsBox();

    contentHBox.getChildren().addAll(imagePane, panelItemsBox);
    HBox.setHgrow(imagePane, Priority.ALWAYS);

    return contentHBox;
  }

  public Pane createImagePane() {
    Pane imagePane = new Pane();

    // Create the text object
    Text topLeftText =
        new Text("Key X: Change color \nKey Y: Default color \nKey P: Increase mandelbrot iterations \nKey M: Decrease mandelbrot iterations");
    topLeftText.setFill(Color.WHITE); // Set the color of the text
    topLeftText.setFont(new Font(15)); // Set the font size of the text

    // Position the text in the top left corner
    topLeftText.setTranslateX(10); // 10 pixels from the left edge
    topLeftText.setTranslateY(20); // 20 pixels from the top edge

    imageView = new ImageView();
    imageView.fitWidthProperty().bind(imagePane.widthProperty());
    imageView.fitHeightProperty().bind(imagePane.heightProperty());
    imageView.setPreserveRatio(true);

    // Add the text to the image pane
    imagePane.getChildren().addAll(imageView, topLeftText);

    return imagePane;
  }

  public VBox createPanelItemsBox() {
    VBox panelItemsBox = new VBox(35);
    panelItemsBox.setAlignment(Pos.TOP_CENTER);
    panelItemsBox.setPrefSize(600, 670);

    HBox controlHBox = createControlHBox();
    feedbackTextArea = FeedbackPanel.createFeedbackTextArea();
    HBox bottomHBox = BottomPanel.createBottomHBox();

    panelItemsBox.getChildren().addAll(controlHBox, feedbackTextArea, bottomHBox);

    return panelItemsBox;
  }

  public HBox createControlHBox() {
    HBox controlHBox = new HBox(20);
    controlHBox.setPrefSize(440, 470);

    VBox controlVBox1 = createControlVBox1();
    VBox controlVBox2 = createControlVBox2();

    controlHBox.getChildren().addAll(controlVBox1, controlVBox2);
    return controlHBox;
  }

  public VBox createControlVBox1() {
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

  public static VBox createControlVBox2() {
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

    displayFractalsCombo.getItems().addAll("Sierpinski triangle", "Barnsley leaf", "Julia set 1", "Julia set 2", "Julia set 3", "Mandelbrot");

    fileComboBox = new ComboBox<>();
    fileComboBox.setPromptText("Select a file");
    fileComboBox.setPrefWidth(110);
    folder = fractalFactory.getFiles(fileComboBox);

    confirmButton = new Button("Confirm text file");
    confirmButton.setStyle(
            "-fx-text-fill: white; -fx-background-color: rgba(20,56,22,0.9); -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.6), 10, 0, 0, 0);");
    confirmButton.setPrefWidth(120);

    HBox displayFractalBox = new HBox(20);
    displayFractalBox.setAlignment(Pos.CENTER);
    displayFractalBox.getChildren().addAll(fileComboBox, confirmButton);

    VBox predifinedBox = new VBox(20);
    predifinedBox.setAlignment(Pos.CENTER);
    predifinedBox.setPadding(new Insets(0, 0, 20, 0));
    predifinedBox.getChildren().addAll(displayFractalsCombo, displayFractalBox);

    return predifinedBox;
  }

  private static VBox createGenerateFractalBox() {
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

  public VBox createEmptyFractalBox() {
    createEmptyFractalComboBox();

    HBox nameNumField = new HBox(20);
    nameNumField.setAlignment(Pos.CENTER);

    emptyFractalName = new TextField();
    emptyFractalName.setMaxWidth(210);
    emptyFractalName.setPromptText("Name of new file");

    numTransformationsTextField();

    nameNumField.getChildren().add(emptyFractalName);

    createEmptyFractalCombo.setOnAction(e -> {
      fractalFactory.createEmptyFractalComboAction(createEmptyFractalCombo, nameNumField, numTransformationsField);
    });

    confirmButton();

    VBox createEmptyFractalBox = new VBox(20);
    createEmptyFractalBox.setAlignment(Pos.CENTER);
    createEmptyFractalBox.getChildren().addAll(createEmptyFractalCombo, nameNumField, confirmNameEmptyFractalFile);

    return createEmptyFractalBox;
  }

  private void confirmButton() {
    confirmNameEmptyFractalFile = new Button("Confirm new fractal file");
    confirmNameEmptyFractalFile.setStyle(
            "-fx-background-color: rgba(20,56,22,0.9); -fx-text-fill: white; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.6), 10, 0, 0, 0);");
    confirmNameEmptyFractalFile.setPrefWidth(220);
  }

  private void numTransformationsTextField() {
    numTransformationsField = new TextField();
    numTransformationsField.setMaxWidth(210);
    numTransformationsField.setPromptText("Number of transformations");
    numTransformationsField.setVisible(false);
  }


  private static void createEmptyFractalComboBox() {
    createEmptyFractalCombo = new ComboBox<>();
    createEmptyFractalCombo.setPrefSize(210, 25);
    createEmptyFractalCombo.setPromptText("Create empty fractal");
    createEmptyFractalCombo.getItems().addAll("Julia", "Affine");
  }


  private static Separator createDivider() {
    Separator separator = new Separator();
    separator.setOrientation(Orientation.HORIZONTAL);
    separator.setStyle("-fx-background-color: white;");
    return separator;
  }

  private static Button createButton(String text) {
    Button button = new Button(text);
    button.setPrefWidth(220);
    return button;
  }
  
}
