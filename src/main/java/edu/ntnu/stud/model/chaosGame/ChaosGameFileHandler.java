package edu.ntnu.stud.model.chaosGame;

import edu.ntnu.stud.model.exception.FileOperationException;
import edu.ntnu.stud.model.interfaces.FileHandler;
import edu.ntnu.stud.model.interfaces.FileFormat;
import edu.ntnu.stud.model.format.TextFileFormat;
import edu.ntnu.stud.model.validators.FileExceptionValidator;
import javafx.scene.control.TextArea;

import java.io.File;
import java.io.FileNotFoundException;

public class ChaosGameFileHandler implements FileHandler {

  private FileFormat fileFormat;

  public ChaosGameFileHandler() {
    // Default to TextFileFormat
    this.fileFormat = new TextFileFormat();
  }

  public ChaosGameFileHandler(FileFormat fileFormat) {
    this.fileFormat = fileFormat;
  }

  @Override
  public ChaosGameDescription readFromFile(String path) throws FileNotFoundException, FileOperationException {
    return fileFormat.readFromFile(path);
  }

  @Override
  public void writeToFile(ChaosGameDescription description, String path) throws FileOperationException {
    fileFormat.writeToFile(description, path);
  }

  @Override
  public ChaosGameDescription validateAndLoadFile(File file, TextArea feedbackTextArea) throws FileNotFoundException, FileOperationException {
    if (file.exists() && !file.isDirectory()) {
      if (!file.canRead()) {
        throw new FileNotFoundException("File not found: " + file.getName());
      }
      FileExceptionValidator.validateFileExists(file);
      return readFromFile(file.getAbsolutePath());
    } else {
      throw new FileNotFoundException("File does not exist: " + file.getName());
    }
  }
}
