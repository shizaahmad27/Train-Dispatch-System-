package edu.ntnu.stud.view.panels;

import edu.ntnu.stud.model.math.Matrix2x2;
import edu.ntnu.stud.model.math.Vector2D;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;
import java.util.function.BiConsumer;

public class ParameterElements {

  private final TextArea feedbackTextArea;
  public static Stage editorStage;


  public ParameterElements(TextArea feedbackTextArea) {
    this.feedbackTextArea = feedbackTextArea;
    if (editorStage == null) {
      Platform.runLater(() -> {
        editorStage = new Stage();
      });
    }
  }
  public GridPane getGridPane(List<TextField> textFields) {
    GridPane grid = new GridPane();
    grid.setHgap(10);
    grid.setVgap(10);
    grid.setPadding(new Insets(10, 10, 10, 10));

    for (int i = 0; i < textFields.size(); i++) {
      grid.add(textFields.get(i), i % 2, i / 2);
    }
    return grid;
  }

  public VBox createVBox(
      HBox buttonBox,
      GridPane grid,
      TextField fileNameField,
      List<TextField> textFields,
      TextArea feedbackTextArea,
      BiConsumer<List<TextField>, TextArea> action) {
    Label instructions = getLabel();
    Button submitButton = getSubmitButton(textFields, feedbackTextArea, action);
    HBox fileBox = gethBox(new HBox(10, fileNameField, submitButton));

    VBox vbox = new VBox(10, instructions, grid, fileBox, buttonBox);
    vbox.setAlignment(Pos.CENTER);
    return vbox;
  }

  public HBox gethBox(HBox fileNameField) {
    fileNameField.setAlignment(Pos.CENTER);
    return fileNameField;
  }

  public Button getSubmitButton(
      List<TextField> textFields,
      TextArea feedbackTextArea,
      BiConsumer<List<TextField>, TextArea> action) {
    Button submitButton = new Button("Submit Changes");
    submitButton.setOnAction(l -> action.accept(textFields, feedbackTextArea));
    return submitButton;
  }

  public TextField getTextField() {
    TextField fileNameField = new TextField();
    fileNameField.setPromptText("Enter file name");
    return fileNameField;
  }

  public Label getLabel() {
    return new Label(
        "To save changes in a new file, enter name.\nTo save in the read file, just press submit.");
  }

  public Button createButton(String text) {
    return new Button(text);
  }

  public Button createNextTransformationButton(BiConsumer<Void, Void> action) {
    Button nextButton = createButton("Next Transformation");
    nextButton.setOnAction(e -> action.accept(null, null));
    return nextButton;
  }

  public Button createPrevTransformationButton(BiConsumer<Void, Void> action) {
    Button prevButton = createButton("Previous Transformation");
    prevButton.setOnAction(e -> action.accept(null, null));
    return prevButton;
  }

  public static HBox getNextPrevTransformationButtonBox(Button nextButton, Button prevButton) {
    HBox buttonBox = new HBox(10, nextButton, prevButton);
    buttonBox.setStyle("-fx-padding: 10; -fx-spacing: 10; -fx-alignment: center; -fx-background-color: #f0f0f0; -fx-border-color: #d0d0d0; -fx-border-width: 2px;");
    return buttonBox;
  }


  public List<TextField> createTextFields(Object transform, int textFieldCount) {
    if (transform instanceof Vector2D vector) {
      return List.of(new TextField(String.valueOf(vector.getX0())), new TextField(String.valueOf(vector.getX1())));
    } else if (transform instanceof Matrix2x2 matrix) {
      return List.of(
              new TextField(String.valueOf(matrix.getA00())),
              new TextField(String.valueOf(matrix.getA01())),
              new TextField(String.valueOf(matrix.getA10())),
              new TextField(String.valueOf(matrix.getA11()))
      );
    }
    throw new IllegalArgumentException("Unknown transformation type");
  }
  public void setupEditorStage(String title) {
    editorStage.setTitle(title);
    editorStage.setAlwaysOnTop(true);
  }

  public void setScene(VBox vbox) {
    editorStage.setScene(new Scene(vbox));
    editorStage.show();
  }
}
