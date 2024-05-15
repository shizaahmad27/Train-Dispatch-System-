package edu.ntnu.stud.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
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

  private final Stage editorStage = new Stage();
  private final TextArea feedbackTextArea;

  public ParameterElements(TextArea feedbackTextArea) {
    this.feedbackTextArea = feedbackTextArea;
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

  public VBox getvBox(HBox buttonBox, Label instructions, GridPane grid, HBox fileBox) {
    VBox vbox = new VBox(10, instructions, grid, fileBox, buttonBox);
    vbox.setAlignment(Pos.CENTER);
    return vbox;
  }

  public HBox gethBox(HBox fileNameField) {
    fileNameField.setAlignment(Pos.CENTER);
    return fileNameField;
  }

  public Button getSubmitButton(List<TextField> textFields, TextArea feedbackTextArea, BiConsumer<List<TextField>, TextArea> action, TextField fileNameField) {
    Button submitButton = new Button("Submit Changes");
    submitButton.setOnAction(
            l -> {
              String fileName = fileNameField.getText().trim();
              if (!fileName.isEmpty()) {
                // Save changes to a new file
                action.accept(textFields, feedbackTextArea);
                // writeChangesToFile(feedbackTextArea, fileName);
              } else {
                // Update the existing file
                action.accept(textFields, feedbackTextArea);
                feedbackTextArea.appendText("Changes updated in the existing file.\n");
              }
              editorStage.close();
            });
    return submitButton;
  }

  public TextField getTextField() {
    TextField fileNameField = new TextField();
    fileNameField.setPromptText("Enter file name");
    return fileNameField;
  }

  public Label getLabel() {
    return new Label("To save changes in a new file, enter name.\nTo save in the read file, just press submit.");
  }
}
