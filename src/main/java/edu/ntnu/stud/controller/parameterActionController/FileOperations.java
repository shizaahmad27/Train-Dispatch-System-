package edu.ntnu.stud.controller.parameterActionController;

import edu.ntnu.stud.controller.MediatorController;
import edu.ntnu.stud.model.chaosGame.ChaosGameDescription;
import edu.ntnu.stud.model.chaosGame.ChaosGameFileHandler;
import edu.ntnu.stud.model.exception.FileOperationException;
import edu.ntnu.stud.model.validators.FileExceptionValidator;
import javafx.application.Platform;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class FileOperations {
  private final ChaosGameFileHandler chaosGameFileHandler;
  private final MediatorController mediatorController;

  @Autowired
  public FileOperations(ChaosGameFileHandler chaosGameFileHandler, MediatorController mediatorController) {
    this.chaosGameFileHandler = chaosGameFileHandler;
    this.mediatorController = mediatorController;
  }

  public void writeChangesToFile(ChaosGameDescription description, String originalFilePath, TextArea feedbackTextArea, String fileName, ComboBox<String> fileComboBox) {
    try {
      String path = fileName.isEmpty() ? originalFilePath : "src/main/resources/textFiles/" + fileName + ".txt";
      chaosGameFileHandler.writeToFile(description, path);
      feedbackTextArea.appendText(
              "Changes saved to "
                      + (fileName.isEmpty() ? "existing file.\n" : "new file: " + fileName + ".txt\n"));
      Platform.runLater(() -> mediatorController.updateFileComboBox(fileComboBox)); // update the fileComboBox immediately after file creation
    } catch (FileOperationException e) {
      feedbackTextArea.appendText("An error occurred while writing to the file" + (fileName.isEmpty() ? "" : ": " + fileName + ".txt\n"));
      FileExceptionValidator.logException(e, "Failed to write changes to file: " + fileName);
    }
  }
}
