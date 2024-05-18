package edu.ntnu.stud.model.validators;
import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
import edu.ntnu.stud.model.exception.FileOperationException;
import edu.ntnu.stud.model.exception.InvalidFormatException;
import javafx.scene.control.TextArea;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;


public class FileExceptionValidator {
  private static final Logger LOGGER = Logger.getLogger(FileExceptionValidator.class.getName());
  private static final String FILE_NOT_FOUND = "File not found: ";

  public static void validateFileExists(File file) throws FileNotFoundException {
    if (!file.exists() || file.isDirectory()) {
      LOGGER.log(Level.SEVERE, "File does not exist: " + file.getName());
      throw new FileNotFoundException("File does not exist: " + file.getName());
    }
  }

  public static void logException(Exception ex, String message) {
    LOGGER.log(Level.SEVERE, message, ex);
  }

  public static void throwException(IOException e, String x, String path) throws FileOperationException {
    FileExceptionValidator.logException(e, x + path);
    throw new FileOperationException(x + path, e);
  }

  public static void validateFilePath(String path) {
    if (path == null || path.trim().isEmpty()) {
      throw new IllegalArgumentException("File path cannot be null or empty");
    }
  }

  public static void validateDescription(ChaosGameDescription description) {
    if (description == null) {
      throw new IllegalArgumentException("Description cannot be null");
    }
    if (description.getMinCoords() == null || description.getMaxCoords() == null) {
      throw new IllegalArgumentException("Min and max coordinates cannot be null");
    }
    if (description.getTransforms() == null || description.getTransforms().isEmpty()) {
      throw new IllegalArgumentException("Transforms cannot be null or empty");
    }
  }


  public static void ensureFileExistValidator(String path, File file) throws IOException {
    if (!file.exists() && !file.createNewFile()) {
      throw new FileOperationException("Failed to create file: " + path);
    }
  }

  public static void validateArrayLength(String[] array, int expectedLength, String errorMessage) {
    if (array.length < expectedLength) {
      throw new IllegalArgumentException(errorMessage);
    }
  }

  public static void validateHasNextLine(Scanner scanner) {
    if (!scanner.hasNextLine()) {
      throw new IllegalArgumentException("Missing coordinate data");
    }
  }
  public static void handleFileNotFoundException(FileNotFoundException ex, TextArea feedbackTextArea, File file) {
    FileExceptionValidator.logException(ex, FILE_NOT_FOUND + file.getName());
    feedbackTextArea.appendText(FILE_NOT_FOUND + file.getName() + "\n");
  }
}
