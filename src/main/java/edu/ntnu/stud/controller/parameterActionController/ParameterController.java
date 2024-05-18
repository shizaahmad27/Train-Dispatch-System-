package edu.ntnu.stud.controller.parameterActionController;
import edu.ntnu.stud.controller.MediatorController;
import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
import edu.ntnu.stud.model.chaosGame.ChaosGameFileHandler;
import edu.ntnu.stud.model.validators.ArgumentValidator;
import edu.ntnu.stud.model.validators.InputValidator;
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
  private static final int VECTOR_FIELD_COUNT = 2;
  private static final int MATRIX_FIELD_COUNT = 4;
  private final ChaosGameFileHandler chaosGameFileHandler = new ChaosGameFileHandler();
  private final ParameterElements parameterElements;
  private ChaosGameDescription description;
  private final Stage editorStage = new Stage();
  private String originalFilePath;
  private MediatorController mediatorController;
  private final ComboBox<String> fileComboBox = new ComboBox<>();
  private final FileOperations fileOperations;
  private ParameterChangeHandler parameterChangeHandler;

  public ParameterController(ParameterElements parameterElements, MediatorController mediatorController, FileOperations fileOperations, ParameterChangeHandler parameterChangeHandler) {
    ArgumentValidator.validateNonNullParameterController(parameterElements == null || mediatorController == null, "ParameterElements and MediatorController cannot be null");
    this.parameterElements = parameterElements;
    this.fileOperations = fileOperations;
    this.parameterChangeHandler = parameterChangeHandler;
  }

  public void setDescription(ChaosGameDescription description, String originalFilePath) {
    ArgumentValidator.validateNonNullParameterController(description == null || originalFilePath == null, "Description and originalFilePath cannot be null");
    this.description = description;
    this.originalFilePath = originalFilePath;
    parameterChangeHandler = new ParameterChangeHandler(description);
  }


  public void changeParameter(String title, List<TextField> textFields, TextArea feedbackTextArea,
                              BiConsumer<List<TextField>, TextArea> action, HBox buttonBox, TextField fileNameField, ComboBox<String> fileComboBox) {
    ArgumentValidator.validateNonNullParameterController(textFields == null || feedbackTextArea == null || action == null || buttonBox == null || fileNameField == null || fileComboBox == null, "Arguments cannot be null");

    parameterElements.setupEditorStage(title);
    VBox vbox = createVBox(buttonBox, textFields, feedbackTextArea, action, fileNameField, fileComboBox);
    parameterElements.setScene(vbox);
  }

  private VBox createVBox(HBox buttonBox, List<TextField> textFields, TextArea feedbackTextArea, BiConsumer<List<TextField>, TextArea> action, TextField fileNameField, ComboBox<String> fileComboBox) {
    GridPane grid = parameterElements.getGridPane(textFields);
    return parameterElements.createVBox(buttonBox, grid, fileNameField, textFields, feedbackTextArea, action);
  }

  public void changeConstantC(TextArea feedbackTextArea) {
    try {
      List<TextField> textFields = parameterChangeHandler.createConstantCTextFields();
      TextField fileNameField = parameterElements.getTextField();
      changeParameter("Edit Constant C Value", textFields, feedbackTextArea,
              (fields, feedbackArea) -> {
                try {
                  parameterChangeHandler.updateConstantCAndWriteToFile(fields, feedbackArea, fileOperations, originalFilePath, fileComboBox);
                } catch (IllegalArgumentException e) {
                  feedbackArea.appendText( e.getMessage() + "\n");
                }
              },
              new HBox(), fileNameField, fileComboBox);
    } catch (Exception ex) {
      feedbackTextArea.appendText(REQUIRED_VALUES_ERROR);
    }
  }

  public void changeMinCoords(TextArea feedbackTextArea) {
    try {
      List<TextField> textFields = parameterChangeHandler.createMinCoordsTextFields();
      TextField fileNameField = parameterElements.getTextField();
      changeParameter("Edit Min Coordinates", textFields, feedbackTextArea,
              (fields, feedbackArea) -> {
                try {
                  parameterChangeHandler.updateMinCoordsAndWriteToFile(fields, feedbackArea, fileOperations, originalFilePath, fileComboBox);
                } catch (IllegalArgumentException e) {
                  feedbackArea.appendText("Invalid input: " + e.getMessage() + "\n");
                }
              },
              new HBox(), fileNameField, fileComboBox);
    } catch (Exception ex) {
      feedbackTextArea.appendText(FILE_ERROR);
    }
  }

  public void changeMaxCoords(TextArea feedbackTextArea) {
    try {
      List<TextField> textFields = parameterChangeHandler.createMaxCoordsTextFields();
      TextField fileNameField = parameterElements.getTextField();
      changeParameter("Edit Max Coordinates", textFields, feedbackTextArea,
              (fields, feedbackArea) -> {
                try {
                  parameterChangeHandler.updateMaxCoordsAndWriteToFile(fields, feedbackArea, fileOperations, originalFilePath, fileComboBox);
                } catch (IllegalArgumentException e) {
                  feedbackArea.appendText("Invalid input: " + e.getMessage() + "\n");
                }
              },
              new HBox(), fileNameField, fileComboBox);
    } catch (Exception ex) {
      feedbackTextArea.appendText(FILE_ERROR);
    }
  }

  public void changeVector(TextArea feedbackTextArea) {
    executeTransformationChange(feedbackTextArea, "Edit Vector Values",
            index -> description.getVector(index),
            this::updateVectorAndWriteToFile,
            VECTOR_FIELD_COUNT);
  }

  /**
   * Had to keep this method to avoid a bug.
   * @param index
   * @param fields
   */
  private void updateVectorAndWriteToFile(int index, List<TextField> fields) {
    List<String> errors = InputValidator.validateCoordsFields(fields);
    if (errors.isEmpty()) {
      description.updateVector(index, Double.parseDouble(fields.get(0).getText()), Double.parseDouble(fields.get(1).getText()));
    } else {
      throw new IllegalArgumentException(String.join("\n", errors));
    }
  }

  public void changeMatrix(TextArea feedbackTextArea) {
    executeTransformationChange(feedbackTextArea, "Edit Matrix Values",
            index -> description.getMatrix().get(index),
            this::updateMatrixAndWriteToFile,
            MATRIX_FIELD_COUNT);
  }

  /**
   * Had to keep this method to avoid a bug.
   */

  private void updateMatrixAndWriteToFile(int index, List<TextField> fields) {
    List<String> errors = InputValidator.validateMatrixFields(fields);
    if (errors.isEmpty()) {
      description.updateMatrix(index,
              Double.parseDouble(fields.get(0).getText()),
              Double.parseDouble(fields.get(1).getText()),
              Double.parseDouble(fields.get(2).getText()),
              Double.parseDouble(fields.get(3).getText()));
    } else {
      throw new IllegalArgumentException(String.join("\n", errors));
    }
  }

  private <T> void executeTransformationChange(TextArea feedbackTextArea, String title,
                                               Function<Integer, T> getTransform,
                                               BiConsumer<Integer, List<TextField>> updateTransform,
                                               int textFieldCount) {
    try {
      int[] transformIndex = {0};
      T transform = getTransform.apply(transformIndex[0]);
      List<TextField> textFields = parameterElements.createTextFields(transform, textFieldCount);
      TextField fileNameField = parameterElements.getTextField();
      HBox buttonBox = createButtonBox(transformIndex, getTransform, textFields);
      changeParameter(title, textFields, feedbackTextArea, createUpdateAndWriteToFileFunction(updateTransform, transformIndex, fileNameField), buttonBox, fileNameField, fileComboBox);
    } catch (Exception ex) {
      feedbackTextArea.appendText(REQUIRED_VALUES_ERROR);
    }
  }

  private BiConsumer<List<TextField>, TextArea> createUpdateAndWriteToFileFunction(BiConsumer<Integer, List<TextField>> updateTransform, int[] transformIndex, TextField fileNameField) {
    return (fields, feedbackArea) -> {
      try {
        updateTransform.accept(transformIndex[0], fields);
        fileOperations.writeChangesToFile(description, originalFilePath, feedbackArea, fileNameField.getText().trim(), fileComboBox);
      } catch (IllegalArgumentException e) {
        feedbackArea.appendText("Invalid input: " + e.getMessage() + "\n");
      }
    };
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

    return ParameterElements.getNextPrevTransformationButtonBox(nextButton, prevButton);
  }

  private <T> void transformationIterator(int[] counter, Function<Integer, T> getTransform, List<TextField> textFields) {
    Platform.runLater(() -> {
      T transform = getTransform.apply(counter[0]);
      parameterChangeHandler.updateTextFields(textFields, transform);
    });
  }


}
