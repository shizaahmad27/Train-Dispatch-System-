package edu.ntnu.stud.model.validators;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.logging.Level;
import java.util.logging.Logger;


public class FileExceptionValidator {
  private static final Logger LOGGER = Logger.getLogger(FileExceptionValidator.class.getName());

  public static void validateFileExists(File file) throws FileNotFoundException {
    if (!file.exists() || file.isDirectory()) {
      LOGGER.log(Level.SEVERE, "File does not exist: " + file.getName());
      throw new FileNotFoundException("File does not exist: " + file.getName());
    }
  }

  public static void logException(Exception ex, String message) {
    LOGGER.log(Level.SEVERE, message, ex);
  }
}
