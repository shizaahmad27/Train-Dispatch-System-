package edu.ntnu.stud.controller.parameterActionController;

import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
import edu.ntnu.stud.model.chaosGame.ChaosGameFileHandler;
import edu.ntnu.stud.model.exception.FileOperationException;
import edu.ntnu.stud.model.validators.FileExceptionValidator;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;


public class FileOperations {
  private final ChaosGameFileHandler chaosGameFileHandler;


  public FileOperations(ChaosGameFileHandler chaosGameFileHandler) {
    this.chaosGameFileHandler = chaosGameFileHandler;
  }

  public void writeChangesToFile(ChaosGameDescription description, String originalFilePath, TextArea feedbackTextArea, String fileName, ComboBox<String> fileComboBox) {
    try {
      String path = fileName.isEmpty() ? originalFilePath : "src/main/resources/textFiles/" + fileName + ".txt";
      chaosGameFileHandler.writeToFile(description, path);
      feedbackTextArea.appendText(
              "Changes saved to "
                      + (fileName.isEmpty() ? "existing file.\n" : "new file: " + fileName + ".txt\n"));
    } catch (FileOperationException e) {
      feedbackTextArea.appendText("An error occurred while writing to the file" + (fileName.isEmpty() ? "" : ": " + fileName + ".txt\n"));
      FileExceptionValidator.logException(e, "Failed to write changes to file: " + fileName);
    }
  }
}
