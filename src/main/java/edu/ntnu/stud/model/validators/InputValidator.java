package edu.ntnu.stud.model.validators;

import edu.ntnu.stud.model.exception.InvalidFormatException;
import javafx.scene.control.TextField;


import java.util.ArrayList;
import java.util.List;

public class InputValidator {

  public static void validateTextFieldInput(String input, String errorMessage) {
    if (input == null || input.trim().isEmpty()) {
      throw new InvalidFormatException(errorMessage);
    }
  }

  public static void validateNumberInput(String input, String errorMessage) {
    try {
      Double.parseDouble(input);
    } catch (NumberFormatException e) {
      throw new InvalidFormatException(errorMessage);
    }
  }

  public static List<String> validateConstantCFields(List<TextField> fields) {
    List<String> errors = new ArrayList<>();
    try {
      validateNumberInput(fields.get(0).getText(), "Invalid real part value");
    } catch (InvalidFormatException e) {
      errors.add(e.getMessage());
    }
    try {
      validateNumberInput(fields.get(1).getText(), "Invalid imaginary part value");
    } catch (InvalidFormatException e) {
      errors.add(e.getMessage());
    }
    return errors;
  }

  public static List<String> validateCoordsFields(List<TextField> fields) {
    List<String> errors = new ArrayList<>();
    try {
      validateNumberInput(fields.get(0).getText(), "Invalid X0 value");
    } catch (InvalidFormatException e) {
      errors.add(e.getMessage());
    }
    try {
      validateNumberInput(fields.get(1).getText(), "Invalid X1 value");
    } catch (InvalidFormatException e) {
      errors.add(e.getMessage());
    }
    return errors;
  }

  public static List<String> validateMatrixFields(List<TextField> fields) {
    List<String> errors = new ArrayList<>();
    try {
      validateNumberInput(fields.get(0).getText(), "Invalid A00 value");
    } catch (InvalidFormatException e) {
      errors.add(e.getMessage());
    }
    try {
      validateNumberInput(fields.get(1).getText(), "Invalid A01 value");
    } catch (InvalidFormatException e) {
      errors.add(e.getMessage());
    }
    try {
      validateNumberInput(fields.get(2).getText(), "Invalid A10 value");
    } catch (InvalidFormatException e) {
      errors.add(e.getMessage());
    }
    try {
      validateNumberInput(fields.get(3).getText(), "Invalid A11 value");
    } catch (InvalidFormatException e) {
      errors.add(e.getMessage());
    }
    return errors;
  }

  public static void validateFractalInputs(String selectedFractalType, String newFileName, TextField numTransformationsField) throws InvalidFormatException {
    InputValidator.validateTextFieldInput(selectedFractalType, "No fractal type selected.");
    InputValidator.validateTextFieldInput(newFileName, "No file name entered.");
    if ("Affine".equalsIgnoreCase(selectedFractalType)) {
      InputValidator.validateTextFieldInput(numTransformationsField.getText(), "Number of transformations is required for Affine type.");
    }
  }
}
