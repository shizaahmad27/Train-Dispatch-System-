package edu.ntnu.stud.controller.parameterActionController;

import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
import edu.ntnu.stud.model.exception.InvalidFormatException;
import edu.ntnu.stud.model.math.Matrix2x2;
import edu.ntnu.stud.model.math.Vector2D;
import edu.ntnu.stud.model.validators.InputValidator;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import java.util.List;


public class ParameterChangeHandler {

  private final ChaosGameDescription description;
  private final FileOperations fileOperations;


  public ParameterChangeHandler(ChaosGameDescription description, FileOperations fileOperations) {
    this.description = description;
    this.fileOperations = fileOperations;
  }

  public List<TextField> createConstantCTextFields() {
    return List.of(
            new TextField(String.valueOf(description.getJuliaConstant().getRealPart())),
            new TextField(String.valueOf(description.getJuliaConstant().getImaginaryPart()))
    );
  }

  public void updateConstantCAndWriteToFile(List<TextField> fields, TextArea feedbackArea, String originalFilePath, ComboBox<String> fileComboBox) throws InvalidFormatException {
    List<String> errors = InputValidator.validateConstantCFields(fields);
    if (!errors.isEmpty()) {
      throw new InvalidFormatException(String.join("\n", errors));
    }
    description.updateJuliaConstant(Double.parseDouble(fields.get(0).getText()), Double.parseDouble(fields.get(1).getText()));
    fileOperations.writeChangesToFile(description, originalFilePath, feedbackArea, fields.get(0).getText().trim(), fileComboBox);
  }

  public List<TextField> createMinCoordsTextFields() {
    return List.of(
            new TextField(String.valueOf(description.getMinCoords().getX0())),
            new TextField(String.valueOf(description.getMinCoords().getX1()))
    );
  }

  public void updateMinCoordsAndWriteToFile(List<TextField> fields, TextArea feedbackArea, String originalFilePath, ComboBox<String> fileComboBox) throws InvalidFormatException {
    List<String> errors = InputValidator.validateCoordsFields(fields);
    if (!errors.isEmpty()) {
      throw new InvalidFormatException(String.join("\n", errors));
    }
    description.setMinCoords(new Vector2D(Double.parseDouble(fields.get(0).getText()), Double.parseDouble(fields.get(1).getText())));
    fileOperations.writeChangesToFile(description, originalFilePath, feedbackArea, fields.get(0).getText().trim(), fileComboBox);
  }

  public List<TextField> createMaxCoordsTextFields() {
    return List.of(
            new TextField(String.valueOf(description.getMaxCoords().getX0())),
            new TextField(String.valueOf(description.getMaxCoords().getX1()))
    );
  }

  public void updateMaxCoordsAndWriteToFile(List<TextField> fields, TextArea feedbackArea, String originalFilePath, ComboBox<String> fileComboBox) throws InvalidFormatException {
    List<String> errors = InputValidator.validateCoordsFields(fields);
    if (!errors.isEmpty()) {
      throw new InvalidFormatException(String.join("\n", errors));
    }
    description.setMaxCoords(new Vector2D(Double.parseDouble(fields.get(0).getText()), Double.parseDouble(fields.get(1).getText())));
    fileOperations.writeChangesToFile(description, originalFilePath, feedbackArea, fields.get(0).getText().trim(), fileComboBox);
  }

  public void updateTextFields(List<TextField> textFields, Object transform) {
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
