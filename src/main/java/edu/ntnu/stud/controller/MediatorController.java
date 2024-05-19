package edu.ntnu.stud.controller;
import javafx.scene.control.ComboBox;

import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import edu.ntnu.stud.model.validators.ArgumentValidator;


public class MediatorController {

  private final String textFilesDir;

  public MediatorController(String textFilesDir) {
    ArgumentValidator.validateDirectoryPathMediator(textFilesDir);
    this.textFilesDir = textFilesDir;
  }


  public void updateFileComboBox(ComboBox<String> fileComboBox) {
    List<String> files = listFilesInDirectory(name -> name.endsWith(".txt"));
    files.forEach(name -> {
      if (!fileComboBox.getItems().contains(name)) {
        fileComboBox.getItems().add(name);
      }
    });
  }

  public List<String> listFilesInDirectory(Predicate<String> filter) {
    File folder = createFolder();
    return Arrays.stream(Optional.ofNullable(folder.listFiles()).orElse(new File[0]))
            .filter(File::isFile)
            .map(File::getName)
            .filter(filter)
            .collect(Collectors.toList());
  }

  // Method to create a folder, which can be overridden in tests
  public File createFolder() {
    return new File(this.textFilesDir);
  }
}
