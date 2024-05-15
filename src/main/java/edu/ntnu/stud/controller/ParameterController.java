package edu.ntnu.stud.controller;

import edu.ntnu.stud.model.FileOperationException;
import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
import edu.ntnu.stud.model.chaosGame.ChaosGameFileHandler;
import edu.ntnu.stud.model.math.Matrix2x2;
import edu.ntnu.stud.model.math.Vector2D;
import edu.ntnu.stud.view.ParameterElements;
import javafx.application.Platform;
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

public class ParameterController {

  private static final String ENTER_FILE_NAME = "Enter file name";
  private static final String JULIA_ERROR = "Julia txt does not include the required values\n";
  private static final String AFFINE_ERROR = "Affine txt does not include the required values\n";
  private static final String FILE_ERROR = "An error occurred while writing to the file";
  private final ChaosGameFileHandler chaosGameFileHandler = new ChaosGameFileHandler();
  private ParameterElements parameterElements;
  private ChaosGameDescription description;
  private final Stage editorStage = new Stage();
  private String originalFilePath;

  // Constructor
  public ParameterController(ParameterElements parameterElements) {
    this.parameterElements = parameterElements;
  }

  public void setDescription(ChaosGameDescription description, String originalFilePath) {
    this.description = description;
    this.originalFilePath = originalFilePath;
  }

  public void changeParameter(
          String title,
          List<TextField> textFields,
          TextArea feedbackTextArea,
          BiConsumer<List<TextField>, TextArea> action,
          HBox buttonBox,
          TextField fileNameField) {
    editorStage.setTitle(title);
    editorStage.setAlwaysOnTop(true);

    GridPane grid = parameterElements.getGridPane(textFields);

    Label instructions = parameterElements.getLabel();

    Button submitButton = parameterElements.getSubmitButton(textFields, feedbackTextArea, action, fileNameField);

    HBox fileBox = parameterElements.gethBox(new HBox(10, fileNameField, submitButton));

    VBox vbox = parameterElements.getvBox(buttonBox, instructions, grid, fileBox);

    editorStage.setScene(new Scene(vbox));

    editorStage.show();
  }

  private void writeChangesToFile(TextArea feedbackTextArea, String fileName) {
    if (!fileName.isEmpty()) {
      try {
        chaosGameFileHandler.writeToFile(description, "src/main/resources/textFiles/" + fileName + ".txt");
        feedbackTextArea.appendText("Changes saved to new file: " + fileName + ".txt\n");
      } catch (FileOperationException e) {
        feedbackTextArea.appendText("An error occurred while writing to the file: " + fileName + ".txt\n");
      }
    } else {
      try {
        chaosGameFileHandler.writeToExistingFile(description, originalFilePath);
        feedbackTextArea.appendText("Changes saved to existing file.\n");
      } catch (FileOperationException e) {
        feedbackTextArea.appendText("An error occurred while writing to the file.\n");
      }
    }
  }

  public void changeConstantC(TextArea feedbackTextArea) {
    try {
      if (description == null || description.getJuliaConstant() == null) {
        throw new IllegalArgumentException("Description or Julia constant is not initialized.");
      }

      List<TextField> textFields =
              List.of(
                      new TextField(String.valueOf(description.getJuliaConstant().getX0())),
                      new TextField(String.valueOf(description.getJuliaConstant().getX1())));
      TextField fileNameField = parameterElements.getTextField(); // create fileNameField here
      changeParameter(
              "Edit Constant C Value",
              textFields,
              feedbackTextArea,
              (fields, feedbackArea) -> {
                description.updateJuliaConstant(
                        Double.parseDouble(fields.get(0).getText()),
                        Double.parseDouble(fields.get(1).getText()));
                String fileName = fileNameField.getText().trim(); // Retrieve file name from the TextField
                writeChangesToFile(feedbackTextArea, fileName);
              },
              new HBox(), fileNameField);
    } catch (Exception ex) {
      feedbackTextArea.appendText(AFFINE_ERROR);
      ex.printStackTrace();
    }
  }

  public void changeMinCoords(TextArea feedbackTextArea) {
    try {
      if (description == null || description.getMinCoords() == null) {
        throw new IllegalArgumentException("Description or min coordinates are not initialized.");
      }

      List<TextField> textFields =
              List.of(
                      new TextField(String.valueOf(description.getMinCoords().getX0())),
                      new TextField(String.valueOf(description.getMinCoords().getX1())));
      TextField fileNameField = parameterElements.getTextField(); // create fileNameField here
      changeParameter(
              "Edit Min Coordinates",
              textFields,
              feedbackTextArea,
              (fields, feedbackArea) -> {
                description.setMinCoords(
                        new Vector2D(
                                Double.parseDouble(fields.get(0).getText()),
                                Double.parseDouble(fields.get(1).getText())));
                String fileName = fileNameField.getText().trim(); // Retrieve file name from the TextField
                writeChangesToFile(feedbackTextArea, fileName);
              },
              new HBox(), fileNameField);
    } catch (Exception ex) {
      feedbackTextArea.appendText(FILE_ERROR);
      ex.printStackTrace();
    }
  }

  public void changeMaxCoords(TextArea feedbackTextArea) {
    try {
      if (description == null || description.getMaxCoords() == null) {
        throw new IllegalArgumentException("Description or max coordinates are not initialized.");
      }

      List<TextField> textFields =
              List.of(
                      new TextField(String.valueOf(description.getMaxCoords().getX0())),
                      new TextField(String.valueOf(description.getMaxCoords().getX1())));
      TextField fileNameField = parameterElements.getTextField(); // create fileNameField here
      changeParameter(
              "Edit Max Coordinates",
              textFields,
              feedbackTextArea,
              (fields, feedbackArea) -> {
                description.setMaxCoords(
                        new Vector2D(
                                Double.parseDouble(fields.get(0).getText()),
                                Double.parseDouble(fields.get(1).getText())));
                String fileName = fileNameField.getText().trim(); // Retrieve file name from the TextField
                writeChangesToFile(feedbackTextArea, fileName);
              },
              new HBox(), fileNameField);
    } catch (Exception ex) {
      feedbackTextArea.appendText(FILE_ERROR);
      ex.printStackTrace();
    }
  }

  public void changeVector(TextArea feedbackTextArea) {
    try {
      if (description == null || description.getVector(0) == null) {
        throw new IllegalArgumentException("Description or vector is not initialized.");
      }

      int[] counter = {0};
      Vector2D[] vector = {description.getVector(counter[0])};

      List<TextField> textFields =
              List.of(
                      new TextField(String.valueOf(vector[0].getX0())),
                      new TextField(String.valueOf(vector[0].getX1())));

      TextField fileNameField = parameterElements.getTextField(); // create fileNameField here

      Button nextButton = nextTransformation(counter, vector, textFields);

      Button prevButton = prevTransformation(counter, vector, textFields);

      HBox buttonBox = parameterElements.gethBox(new HBox(10, nextButton, prevButton));

      changeParameter(
              "Edit Vector Values",
              textFields,
              feedbackTextArea,
              (fields, feedbackArea) -> {
                description.updateVector(
                        counter[0],
                        Double.parseDouble(fields.get(0).getText()),
                        Double.parseDouble(fields.get(1).getText()));
                String fileName = fileNameField.getText().trim(); // Retrieve file name from the TextField
                writeChangesToFile(feedbackTextArea, fileName);
              },
              buttonBox, fileNameField);

    } catch (Exception ex) {
      feedbackTextArea.appendText(JULIA_ERROR);
      ex.printStackTrace();
    }
  }

  public void changeMatrix(TextArea feedbackTextArea) {
    try {
      if (description == null || description.getMatrix() == null || description.getMatrix().isEmpty()) {
        throw new IllegalArgumentException("Description or matrix is not initialized.");
      }

      int[] counter = {0};
      Matrix2x2[] matrix = {description.getMatrix().get(counter[0])};

      List<TextField> textFields =
              List.of(
                      new TextField(String.valueOf(matrix[0].getA00())),
                      new TextField(String.valueOf(matrix[0].getA01())),
                      new TextField(String.valueOf(matrix[0].getA10())),
                      new TextField(String.valueOf(matrix[0].getA11())));

      TextField fileNameField = parameterElements.getTextField(); // create fileNameField here

      Button nextButton = nextTransformation(counter, matrix, textFields);

      Button prevButton = prevTransformation(counter, matrix, textFields);

      HBox buttonBox = parameterElements.gethBox(new HBox(10, nextButton, prevButton));

      changeParameter(
              "Edit Matrix Values",
              textFields,
              feedbackTextArea,
              (fields, feedbackArea) -> {
                description.updateMatrix(
                        counter[0],
                        Double.parseDouble(fields.get(0).getText()),
                        Double.parseDouble(fields.get(1).getText()),
                        Double.parseDouble(fields.get(2).getText()),
                        Double.parseDouble(fields.get(3).getText()));
                String fileName = fileNameField.getText().trim(); // Retrieve file name from the TextField
                writeChangesToFile(feedbackTextArea, fileName);
              },
              buttonBox, fileNameField);

    } catch (Exception ex) {
      feedbackTextArea.appendText(JULIA_ERROR);
      ex.printStackTrace();
    }
  }

  private Button prevTransformation(int[] counter, Object[] obj, List<TextField> textFields) {
    Button prevButton = new Button("Previous Transformation");
    prevButton.setOnAction(e -> {
      counter[0]--;
      if (counter[0] < 0) {
        counter[0] = description.getTransforms().size() - 1;
      }
      if (obj[0] instanceof Matrix2x2) {
        obj[0] = description.getMatrix().get(counter[0]);
        Platform.runLater(() -> updateTextFields(textFields, (Matrix2x2) obj[0]));
      } else if (obj[0] instanceof Vector2D) {
        obj[0] = description.getVector(counter[0]);
        Platform.runLater(() -> updateTextFields(textFields, (Vector2D) obj[0]));
      }
    });
    return prevButton;
  }

  private Button nextTransformation(int[] counter, Object[] obj, List<TextField> textFields) {
    Button nextButton = new Button("Next Transformation");
    nextButton.setOnAction(e -> {
      counter[0]++;
      if (counter[0] >= description.getTransforms().size()) {
        counter[0] = 0;
      }
      if (obj[0] instanceof Matrix2x2) {
        obj[0] = description.getMatrix().get(counter[0]);
        Platform.runLater(() -> updateTextFields(textFields, (Matrix2x2) obj[0]));
      } else if (obj[0] instanceof Vector2D) {
        obj[0] = description.getVector(counter[0]);
        Platform.runLater(() -> updateTextFields(textFields, (Vector2D) obj[0]));
      }
    });
    return nextButton;
  }

  private void updateTextFields(List<TextField> textFields, Matrix2x2 matrix) {
    System.out.println("Updating TextFields with matrix: " + matrix); // Debug statement
    Platform.runLater(() -> {
      textFields.get(0).setText(String.valueOf(matrix.getA00()));
      textFields.get(1).setText(String.valueOf(matrix.getA01()));
      textFields.get(2).setText(String.valueOf(matrix.getA10()));
      textFields.get(3).setText(String.valueOf(matrix.getA11()));
    });
  }

  private void updateTextFields(List<TextField> textFields, Vector2D vector) {
    System.out.println("Updating TextFields with vector: " + vector); // Debug statement
    Platform.runLater(() -> {
      textFields.get(0).setText(String.valueOf(vector.getX0()));
      textFields.get(1).setText(String.valueOf(vector.getX1()));
    });
  }
}
