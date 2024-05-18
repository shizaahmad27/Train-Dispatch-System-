package edu.ntnu.stud.controller;

import edu.ntnu.stud.model.exception.FileOperationException;
import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
import edu.ntnu.stud.model.chaosGame.ChaosGameFileHandler;
import edu.ntnu.stud.model.math.Matrix2x2;
import edu.ntnu.stud.model.math.Vector2D;
import edu.ntnu.stud.view.panels.ParameterElements;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;

public class ParameterController {

  private static final String REQUIRED_VALUES_ERROR = "Transform type of read file does not include the required values\n";
  private static final String FILE_ERROR = "An error occurred while writing to the file";
  private final ChaosGameFileHandler chaosGameFileHandler = new ChaosGameFileHandler();
  private final ParameterElements parameterElements;
  private ChaosGameDescription description;
  private final Stage editorStage = new Stage();
  private String originalFilePath;
  private final MediatorController mediatorController;
  private final ComboBox<String> fileComboBox = new ComboBox<>();

  public ParameterController(ParameterElements parameterElements, MediatorController mediatorController) {
    this.parameterElements = parameterElements;
    this.mediatorController = mediatorController;
  }

  public void setDescription(ChaosGameDescription description, String originalFilePath) {
    this.description = description;
    this.originalFilePath = originalFilePath;
  }

  public void changeParameter(String title, List<TextField> textFields, TextArea feedbackTextArea,
                              BiConsumer<List<TextField>, TextArea> action, HBox buttonBox, TextField fileNameField, ComboBox<String> fileComboBox) {
    editorStage.setTitle(title);
    editorStage.setAlwaysOnTop(true);

    GridPane grid = parameterElements.getGridPane(textFields);
    VBox vbox = parameterElements.createVBox(buttonBox, grid, fileNameField, textFields, feedbackTextArea, action);

    editorStage.setScene(new Scene(vbox));
    editorStage.show();
  }

  private void writeChangesToFile(TextArea feedbackTextArea, String fileName) {
    try {
      String path = fileName.isEmpty() ? originalFilePath : "src/main/resources/textFiles/" + fileName + ".txt";
      chaosGameFileHandler.writeToFile(description, path);
      feedbackTextArea.appendText("Changes saved to " + (fileName.isEmpty() ? "existing file." : "new file: " + fileName + ".txt\n"));
      Platform.runLater(() -> mediatorController.updateFileComboBox(fileComboBox)); // update the fileComboBox immediately after file creation
    } catch (FileOperationException e) {
      feedbackTextArea.appendText(FILE_ERROR + (fileName.isEmpty() ? "" : ": " + fileName + ".txt\n"));
    }
  }

  public void changeConstantC(TextArea feedbackTextArea) {
    try {
      if (description == null || description.getJuliaConstant() == null) {
        throw new IllegalArgumentException("Description or Julia constant is not initialized.");
      }

      List<TextField> textFields = List.of(
              new TextField(String.valueOf(description.getJuliaConstant().getRealPart())),
              new TextField(String.valueOf(description.getJuliaConstant().getImaginaryPart())));
      TextField fileNameField = parameterElements.getTextField();
      changeParameter("Edit Constant C Value", textFields, feedbackTextArea, (fields, feedbackArea) -> {
        description.updateJuliaConstant(Double.parseDouble(fields.get(0).getText()), Double.parseDouble(fields.get(1).getText()));
        writeChangesToFile(feedbackTextArea, fileNameField.getText().trim());
      }, new HBox(), fileNameField, fileComboBox);
    } catch (Exception ex) {
      feedbackTextArea.appendText(REQUIRED_VALUES_ERROR);
    }
  }

  public void changeMinCoords(TextArea feedbackTextArea) {
    try {
      if (description == null || description.getMinCoords() == null) {
        throw new IllegalArgumentException("Description or min coordinates are not initialized.");
      }

      List<TextField> textFields = List.of(
              new TextField(String.valueOf(description.getMinCoords().getX0())),
              new TextField(String.valueOf(description.getMinCoords().getX1())));
      TextField fileNameField = parameterElements.getTextField();
      changeParameter("Edit Min Coordinates", textFields, feedbackTextArea, (fields, feedbackArea) -> {
        description.setMinCoords(new Vector2D(Double.parseDouble(fields.get(0).getText()), Double.parseDouble(fields.get(1).getText())));
        writeChangesToFile(feedbackTextArea, fileNameField.getText().trim());
      }, new HBox(), fileNameField, fileComboBox);
    } catch (Exception ex) {
      feedbackTextArea.appendText(FILE_ERROR);
    }
  }

  public void changeMaxCoords(TextArea feedbackTextArea) {
    try {
      if (description == null || description.getMaxCoords() == null) {
        throw new IllegalArgumentException("Description or max coordinates are not initialized.");
      }

      List<TextField> textFields = List.of(
              new TextField(String.valueOf(description.getMaxCoords().getX0())),
              new TextField(String.valueOf(description.getMaxCoords().getX1())));
      TextField fileNameField = parameterElements.getTextField();
      changeParameter("Edit Max Coordinates", textFields, feedbackTextArea, (fields, feedbackArea) -> {
        description.setMaxCoords(new Vector2D(Double.parseDouble(fields.get(0).getText()), Double.parseDouble(fields.get(1).getText())));
        writeChangesToFile(feedbackTextArea, fileNameField.getText().trim());
      }, new HBox(), fileNameField, fileComboBox);
    } catch (Exception ex) {
      feedbackTextArea.appendText(FILE_ERROR);
    }
  }

  public void changeVector(TextArea feedbackTextArea) {
    executeTransformationChange(feedbackTextArea, "Edit Vector Values",
            index -> description.getVector(index),
            (index, fields) -> description.updateVector(index, Double.parseDouble(fields.getFirst().getText()), Double.parseDouble(fields.get(1).getText())),
            2);
  }

  public void changeMatrix(TextArea feedbackTextArea) {
    executeTransformationChange(feedbackTextArea, "Edit Matrix Values",
            index -> description.getMatrix().get(index),
            (index, fields) -> description.updateMatrix(index,
                    Double.parseDouble(fields.getFirst().getText()),
                    Double.parseDouble(fields.get(1).getText()),
                    Double.parseDouble(fields.get(2).getText()),
                    Double.parseDouble(fields.get(3).getText())),
            4);
  }

  private <T> void executeTransformationChange(TextArea feedbackTextArea, String title,
                                               Function<Integer, T> getTransform,
                                               BiConsumer<Integer, List<TextField>> updateTransform,
                                               int textFieldCount) {
    try {
      validateDescription();
      int[] counter = {0};
      T transform = getTransform.apply(counter[0]);
      List<TextField> textFields = createTextFields(transform, textFieldCount);
      TextField fileNameField = parameterElements.getTextField();
      HBox buttonBox = createButtonBox(counter, getTransform, textFields);
      changeParameter(title, textFields, feedbackTextArea, (fields, feedbackArea) -> {
        updateTransform.accept(counter[0], fields);
        writeChangesToFile(feedbackTextArea, fileNameField.getText().trim());
      }, buttonBox, fileNameField, fileComboBox);
    } catch (Exception ex) {
      feedbackTextArea.appendText(REQUIRED_VALUES_ERROR);
    }
  }

  private void validateDescription() {
    if (description == null) {
      throw new IllegalArgumentException("Description is not initialized.");
    }
  }

  private List<TextField> createTextFields(Object transform, int textFieldCount) {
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

  private <T> HBox createButtonBox(int[] counter, Function<Integer, T> getTransform, List<TextField> textFields) {
    Button nextButton = parameterElements.createNextTransformationButton((v1, v2) -> {
      counter[0] = (counter[0] + 1) % description.getTransforms().size();
      transformationIterator(counter, getTransform, textFields);
    });
    Button prevButton = parameterElements.createPrevTransformationButton((v1, v2) -> {
      counter[0] = (counter[0] - 1 + description.getTransforms().size()) % description.getTransforms().size();
      transformationIterator(counter, getTransform, textFields);
    });

    HBox buttonBox = new HBox(10, nextButton, prevButton);
    buttonBox.setStyle("-fx-padding: 10; -fx-spacing: 10; -fx-alignment: center; -fx-background-color: #f0f0f0; -fx-border-color: #d0d0d0; -fx-border-width: 2px;");
    return buttonBox;
  }


  private <T> void transformationIterator(int[] counter, Function<Integer, T> getTransform, List<TextField> textFields) {
    Platform.runLater(() -> {
      T transform = getTransform.apply(counter[0]);
      updateTextFields(textFields, transform);
    });
  }

  private void updateTextFields(List<TextField> textFields, Object transform) {
    if (transform instanceof Matrix2x2 matrix) {
      textFields.get(0).setText(String.valueOf(matrix.getA00()));
      textFields.get(1).setText(String.valueOf(matrix.getA01()));
      textFields.get(2).setText(String.valueOf(matrix.getA10()));
      textFields.get(3).setText(String.valueOf(matrix.getA11()));
    } else if (transform instanceof Vector2D vector) {
      textFields.get(0).setText(String.valueOf(vector.getX0()));
      textFields.get(1).setText(String.valueOf(vector.getX1()));
    }
  }
}
